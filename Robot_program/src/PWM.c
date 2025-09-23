/*
 * Generate PWM signals 
 *
 * Created: 21.1 2020
 * Author: Marek Lörinc <xlorin00@stud.fit.vutbr.cz>
 *
 */ 

#include "PWM.h"


void PWMInit(){
	//Select fast PWM mode and prescaler 8
	TCCR1A |= 1<<WGM11;
	TCCR1B |= 1<<WGM12 | 1 << WGM13 | 1 << CS11 | 0<<CS10;
	//Enable interrupts
	TIMSK |= 1<<OCIE1A;
	//Set interval of PWM signal - for servomotors must be 20ms
	//ICR1 = (F_cpu/prescaler)*period - 1
	ICR1 = 39999;
}

void ServosInit(){
	DDRC |= 1<<PINC4; // Steer servo - set as output
	//Arm - all pins set as output
	DDRC |= 1<<PINC5 | 1<<PINC6 |1<<PINC7 | 1<<PINC2 ;
	DDRB |= 1<<PINB5 | 1<<PINB7;
}
//Generate PWM for speed of motor A
void SpeedMotorA(int speed){
	if (TCNT1 >= speed && bit_is_set(PORTD,PIND4)){
		PORTD &= ~(1<<PIND4);
	}
}
//Generate PWM for speed of motor B
void SpeedMotorB(int speed){
	if (TCNT1 >= speed && bit_is_set(PORTD,PIND5)){
		PORTD &= ~(1<<PIND5);
	}
}
void GenerateServosPWM(int steer_servo,int servos_arm[6]){
	//Generate 1 PWM signal for Steer servo
	if (TCNT1 >= steer_servo && bit_is_set(PORTC,PINC4)){
		PORTC &= ~(1<<PINC4);
	}
	//Generate 1 PWM signal for each servo of arm
	if (TCNT1 >= servos_arm[0] && bit_is_set(PORTC,PINC5)){
		PORTC &= ~(1<<PINC5);
	}
	if (TCNT1 >= servos_arm[1] && bit_is_set(PORTC,PINC6)){
		PORTC &= ~(1<<PINC6);
	}
	if (TCNT1 >= servos_arm[2] && bit_is_set(PORTC,PINC7)){
		PORTC &= ~(1<<PINC7);
	}
	if (TCNT1 >= servos_arm[3] && bit_is_set(PORTC,PINC2)){
		PORTC &= ~(1<<PINC2);
	}
	if (TCNT1 >= servos_arm[4] && bit_is_set(PORTB,PINB5)){
		PORTB &= ~(1<<PINB5);
	}
	if (TCNT1 >= servos_arm[5] && bit_is_set(PORTB,PINB7)){
		PORTB &= ~(1<<PINB7);
	}
}
