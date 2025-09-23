/*
 * Main file of robot program.
 *
 * Created: 21.1 2020
 * Author: Marek Lörinc <xlorin00@stud.fit.vutbr.cz>
 *
 */ 

#define numberOfButtons 4
#include <avr/io.h>
#include <util/delay.h>
#include <avr/interrupt.h>
#include <stdlib.h>
#include <stdbool.h>
#include "i2cmaster.h"
#include "uart.h"
#include "DS1307.h"
#include "i2c_lcd.h"
#include "24cXX.h"
#include "sensors.h"
#include "buttonpress.h"
#include "MPU6050.h"
#include "PWM.h"
#include "Motors.h"
#include "Programs.h"


#define F_CPU 16000000UL

// Global variables
volatile unsigned char UART_CMD[5] = "QQQQQ"; // Uart command (max length of command is 5 characters)
volatile int num_cmd = 0; // actual command  

volatile int use_servos = 0; // servo using or not

int servos_arm[6] = {3300,3300,3300,3300,3300,3300}; // angle of servos on arm
int speed_motorA = 8000; // speed of motorA
int speed_motorB = 8000; // speed of motorB

static volatile int rising_edge = 0; //rising edge detected = 1, falling edge = 0 



//initialize all components
void init_all(){
	i2c_init();
	MPU6050_Init();
	uart_init(9600);
	encoderInit();
	PWMInit();
	motorsInit();
	adc_init();
	buttonsInit();
	lcd_init(LCD_BACKLIGHT_ON);
	ServosInit();
}
//Shows main info on LCD display


int main(void)
{	
	// Initializations
	init_all();
	// Enable interrupts.
	sei();								
	//Shows info on display 
	main_menu_lcd();
	
	
    while(1)
    {	
		//Generate PWM for speed
		SpeedMotorA(speed_motorA);
		SpeedMotorB(speed_motorB);
		
		//Generate PWM for servos only if they are controlled through Bluetooth (for saving power comsuption)
		if (use_servos == 1)
		{		
			GenerateServosPWM(steer_servo,servos_arm);
		}
		//After press button 1, show info about actual time, voltage of battery and distance from IR and Ultrasonic sensor			
		if (ButtonPressed(0, PINB, 0))
		{
			show_time_voltage_obsdistance();
		}
		//After press button 2, robot starts to follow line 
		if (ButtonPressed(1, PINB, 1))
		{	
			follow_line();		
		}
		//After press button 3, robot shows info from IMU sensor (Temperature, Accelerometer, Gyroscope)
		if (ButtonPressed(2, PINB, 3))
		{
			show_IMU_info();			
		}
    }
}

//Timer compare interrupt
ISR (TIMER1_COMPA_vect){
	PORTB |= 1<<PINB5;
	PORTB |= 1<<PINB7;
	PORTC |= 1<<PINC4;
	PORTC |= 1<<PINC5;
	PORTC |= 1<<PINC6;
	PORTC |= 1<<PINC7;
	PORTC |= 1<<PINC2;
	PORTD |= 1<<PIND4;
	PORTD |= 1<<PIND5;
}
// interrup for Ultrasonic sensor - detect rising and falling end
ISR(INT0_vect)
{
	//rising edge comming
	if (rising_edge ==1)
	{
		TCCR1B=0;
		pulse=TCNT1;
		TCNT1=0;
		rising_edge =0;
	}
	//falling edge comming
	if (rising_edge==0)
	{
		TCCR1B|=(1<<CS11) | (1<<CS10);
		rising_edge=1;
	}
}

//interrupt to detect change on encoder
ISR(INT2_vect)
{
	enc++;	
}

//Interrupt for character comming from USART (Bluetooth)
ISR(USART_RXC_vect) {
	UART_CMD[num_cmd++] = uartReceive(); //Icoming character
	
	// \n is last character of command, then parse could start
	if (UART_CMD[num_cmd-1] == '\n')
	{
		num_cmd = 0;
	}
	else{
		return;
	}
	// Servo movement from ASCII character to number (0-999)
	int calc_servo1 =((int)UART_CMD[2]) - '0';
	int calc_servo2 =((int)UART_CMD[3]) - '0';
	int calc_servo3 =((int)UART_CMD[4]) - '0';
	int servo_move =calc_servo1*100+calc_servo2*10+calc_servo3;
	servo_move *= 5;
	
	//Check which command comes	
	switch (UART_CMD[0]) {
		// For command F, robot moves forward
		case 'F': 
			motorAUp();
			motorBUp(); 
			break;
		// For command S, robot  stops
		case 'S':
			motorAStop();
			motorBStop();
			lcd_goto_xy(12,3);
			itoa(enc/20,data,10);
			lcd_puts(data);
			lcd_puts("cm");
			break;
		// For command B, robot moves backward
		case 'B': 
			motorADown();
			motorBDown();
			break;
		// For command O, steer servo moves to calculate position
		case 'O':
			use_servos = 1; 
			steer_servo = servo_move;	
			break;
		// For command P arm servo moves to calculate position
		case 'P':
			use_servos = 1; 
			servos_arm[0] = servo_move;
			break;
		// For command M arm servo moves to calculate position
		case 'M':
			use_servos = 1; 
			servos_arm[1] = servo_move;							
			break;
		// For command U arm servo moves to calculate position
		case 'U':
			use_servos = 1; 
			servos_arm[2] = servo_move;
			break;
		// For command V arm servo moves to calculate position
		case 'V':
			use_servos = 1; 
			servos_arm[3] = servo_move;
			break;
		// For command W arm servo moves to calculate position
		case 'W':
			use_servos = 1; 
			servos_arm[4] = servo_move;
			break;
		// For command X arm servo moves to calculate position
		case 'X':
			use_servos = 1; 
			servos_arm[5] = servo_move;
			//ICR1 = servo_move*6;
			break;
		// For command Y speed of motors will be set
		case 'Y':
			speed_motorB = servo_move*39; //Speed 0 - 999 
			speed_motorA = speed_motorB;
			break;											
								
	}
							
							
							
								
}
