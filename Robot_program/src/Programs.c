/*
 * Subroutines of robot
 *
 * Created: 21.3 2020
 * Author: Marek Lörinc <xlorin00@stud.fit.vutbr.cz>
 *
 */ 
#include "Programs.h"

//Show basic info on LCD 
void main_menu_lcd(){
	lcd_goto_xy(0,0);
	lcd_puts_P(PSTR("PB1:Info"));
	lcd_goto_xy(0,1);
	lcd_puts_P(PSTR("PB2:Line Follow"));
	lcd_goto_xy(0,2);
	lcd_puts_P(PSTR("PB3:IMU Info"));
	lcd_goto_xy(0,3);
	itoa(enc/20,data,10);
	lcd_puts("Distance:");
	lcd_puts(data);
	lcd_puts("cm");
}
void show_time_voltage_obsdistance(){
	UltraSonarInit();
	lcd_clear();
	while(1){
		//Get time from RTC and show on LCD
		DS1307ReadASCII(time); //Read date and time from DS1307 I2C clock.
		lcd_goto_xy(0,0); // x = horizontal, y = vertical (line).
		lcd_puts(time);
		
		//Calculate distance from ultrasonic sensor and show on LCD
		PORTB|=(1<<PINB6);
		_delay_us(15);
		PORTB &=~(1<<PINB6);
		
		double u_distance =  pulse / 14.58;
		if (u_distance > 400 || u_distance < 0)
		{
			u_distance = 400;
		}
		lcd_goto_xy(0,1);
		lcd_puts("Ultrasonic:");
		dtostrf(u_distance,4,1,data);
		lcd_puts(data);
		lcd_puts("cm");
		
		//Calculate distance from infrared sensor and show on LCD
		lcd_goto_xy(0,2);
		lcd_puts("IR sensor:");
		float infraval = 2350.0/adc_read(5);
		if(infraval > 30.0){
			infraval = 30.0;
		}
		dtostrf(infraval,3,1,data); //Read a byte from I2C eeprom and convert the value in to a string (ASCII value).
		lcd_puts(data);	// Print the ASCII byte value on LCD.
		lcd_puts("cm");
		
		//Calculate voltage of battery and show on LCD
		lcd_goto_xy(0,3);
		lcd_puts("Voltage:");
		float voltage = adc_read(6)/60.80;
		dtostrf(voltage,3,1,data);
		lcd_goto_xy(8,3);
		lcd_puts(data);	// Print the ASCII byte value on LCD.
		lcd_puts("V");
		
		_delay_ms(500);
	}
}

void follow_line(){
	int b_state_servo = 3300;
	int var=0,var1=0;
	// Set front wheels to basic position
	while(var<30000){
		if (TCNT1 >= steer_servo && bit_is_set(PORTC,PINC4)){
			PORTC &= ~(1<<PINC4);
		}
		var1++;
		if (var1 == 25)
		{
			var++;
			var1=0;
		}
	}
	//Show on display which program is executed
	var = 0;
	lcd_clear();
	lcd_goto_xy(0,1);
	lcd_puts_P(PSTR("Line follow"));
	//Moves robot forward
	motorAUp();
	motorBUp();
	while (1)
	{
		// Check if obstacle isnt on track
		// Then stop the robot and wait until obstacle isnt removed
		float distance = 2350.0/adc_read(5);
		if (distance < 10)
		{
			motorAStop();
			motorBStop();
			_delay_ms(3000);
			motorAUp();
			motorBUp();
			continue;
		}
		
		//Data from sensor 1 - if black line is there, front wheels turn left
		if(adc_read(3) > 900){
			steer_servo = 4400;
		}
		//Data from sensor 2 - if black line is there, front wheels go to middle of their position
		else if(adc_read(0) > 900){
			steer_servo = 2200;
		}
		//Data from sensor 1 - if black line is there, front wheels turn right
		else if(adc_read(2) > 900){
			steer_servo = 3300;
		}
		
		// change of direction of wheels only if line is under other sensor than before
		if (b_state_servo != steer_servo)
		{
			//Stop motors
			motorAStop();
			motorBStop();
			//Change direction of wheels
			while(var<3000){
				if (TCNT1 >= steer_servo && bit_is_set(PORTC,PINC4)){
					PORTC &= ~(1<<PINC4);
				}
				var1++;
				if (var1 == 50)
				{
					var++;
					var1=0;
				}
			}
			//Turn on motors
			motorAUp();
			motorBUp();
			var = 0;
			b_state_servo = steer_servo;
		}
		//Speed of motors
		if (TCNT1 >= 12000 && bit_is_set(PORTD,PIND4)){
			PORTD &= ~(1<<PIND4);
		}
		if (TCNT1 >= 12000 && bit_is_set(PORTD,PIND5)){
			PORTD &= ~(1<<PIND5);
		}
	}
}
void show_IMU_info(){
	char buffer[20], float_[10];
	float Xa,Ya,Za,t;
	float Xg=0,Yg=0,Zg=0;
	
	lcd_clear();
	while(1){
		Read_RawValue();

		Xa = Acc_x/16384.0;								/* Divide raw value by sensitivity scale factor to get real values */
		Ya = Acc_y/16384.0;
		Za = Acc_z/16384.0;
		

		t = (Temperature/340.00)+31.53;					/* Convert temperature in °/c using formula */
		//Show on display Accelerometer Data
		lcd_goto_xy(0,0);
		lcd_puts("Acc(g):");
		dtostrf( Xa, 3, 2, float_ );					
		sprintf(buffer," Ax=%s",float_);
		lcd_puts(buffer);
		
		lcd_goto_xy(0,1);
		dtostrf( Ya, 3, 2, float_ );
		sprintf(buffer,"Ay=%s",float_);
		lcd_puts(buffer);

		dtostrf( Za, 3, 2, float_ );
		sprintf(buffer," Az=%s",float_);
		lcd_puts(buffer);
		
		//Show on display temperature data
		lcd_goto_xy(0,2);
		dtostrf( t, 3, 2, float_ );
		sprintf(buffer,"Temperature:%s*C",float_);
		lcd_puts(buffer);
		
		lcd_goto_xy(0,3);
		lcd_puts("PB3 - Gyroscope");
		//After click button 3 again, show on display data from gyroscope
		for (int i=0;i<3000;i++)
		{
			for (int j = 0;j<200;j++)
			{
				if (ButtonPressed(2, PINB, 3)){
					lcd_clear();
					while(1){
						Read_RawValue();
						Xg = Gyro_x/16.4;
						Yg = Gyro_y/16.4;
						Zg = Gyro_z/16.4;
						
						lcd_goto_xy(0,0);
						lcd_puts("Gyroscope(*/s):");
						dtostrf( Xg, 3, 2, float_ );
						lcd_goto_xy(0,1);
						sprintf(buffer,"Gx=%s",float_);
						lcd_puts(buffer);
						
						lcd_goto_xy(0,2);
						dtostrf( Yg, 3, 2, float_ );
						sprintf(buffer,"Gy=%s",float_);
						lcd_puts(buffer);
						
						lcd_goto_xy(0,3);
						dtostrf( Zg, 3, 2, float_ );
						sprintf(buffer,"Gz=%s",float_);
						lcd_puts(buffer);
						_delay_ms(500);
					}
				}
			}
		}
	}
}