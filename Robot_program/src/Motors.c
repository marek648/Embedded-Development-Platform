/*
 * Motors logic - sent commands to H-bridge
 *
 * Created: 29.1 2020
 * Author: Marek Lörinc <xlorin00@stud.fit.vutbr.cz>
 *
 */ 

#include "Motors.h"

void motorsInit(){
	// Set pins for motors as output (PD4 and PD5 is PWM - speed of motors)
	DDRD |= (1<<PIND4) | (1<<PIND5) | (1<<PIND7) | (1<<PIND6)  | (1<<PIND3);
	DDRC |= 1<<PINC3;
}
void motorAUp(){
	//PIND7 = 5V PIND6 = 0V => motor A up
	PORTD |= (1<<PIND7);
	PORTD &= ~(1<<PIND6);
}
void motorADown(){
	//PIND7 = 0V PIND6 = 5V => motor A down
	PORTD |= (1<<PIND6);
	PORTD &= ~(1<<PIND7);
}
void motorAStop(){
	//PIND7 = 5V PIND6 = 5V => motor A stop
	PORTD |= (1<<PIND7);
	PORTD |= (1<<PIND6);
}
void motorBDown(){
	//PINC = 5V PIND2 = 0V => motor B up
	PORTC |= (1<<PINC3);
	PORTD &= ~(1<<PIND3);
	//OCR1B = ICR1 - speed;
}
void motorBUp(){
	//PINC3 = 0V PIND2 = 5V => motor B down
	PORTC &= ~(1<<PINC3);
	PORTD |= (1<<PIND3);
	//OCR1B = ICR1 - speed;
}
void motorBStop(){
	//PINC3 = 5V PIND2 = 5V => motor B stop
	PORTC |= (1<<PINC3);
	PORTD |= (1<<PIND3);
}
