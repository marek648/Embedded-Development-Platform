/*
 * Sensors control - Ultrasonic, Encoder , IR-Line sensor,obstacle sensor (by ADC)
 *
 * Created: 29.2 2020
 * Author: Marek Lörinc <xlorin00@stud.fit.vutbr.cz>
 *
 */ 

#include "sensors.h"


void UltraSonarInit(){
	DDRB |= 1<<PINB6; // trigger pin set as output
	DDRD &= ~(1<<PIND2); // echo pin set as input
	GICR|=(1<<INT0);//enabling interrupt0
	MCUCR|=(1<<ISC00); // interrupt on any change on pin
	TCCR1A = 0;
}

// Analog to digital converter - Uses IR sensors and battery
void adc_init()
{
	// Reference voltage is output voltage on pin AREF (AREF = AVcc)
	ADMUX = (1<<REFS0);
	
	// For good accuracy of ADC frequency must be 50KHz - 200KHz
	// ADC Enable and prescaler of 128
	// 16000000/128 = 125000
	ADCSRA = (1<<ADEN)|(1<<ADPS2)|(1<<ADPS1)|(1<<ADPS0);
}
uint16_t adc_read(uint8_t ch)
{
	// select the corresponding channel 0~7
	// ANDing with ’7′ will always keep the value
	// of ‘ch’ between 0 and 7
	ch &= 0b00000111;  // AND operation with 7
	ADMUX = (ADMUX & 0xF8)|ch; // clears the bottom 3 bits before ORing
	
	// start single convertion
	ADCSRA |= (1<<ADSC);
	
	// wait for conversion to complete until ADSC becomes "0" again
	while(ADCSRA & (1<<ADSC));
	// return result as 10bit number - 0 - 0V 1023-5V
	return (ADC);
}

void encoderInit(){
	DDRB &= ~(1<<PINB2);	//Set pin of encoder as input
	GICR |= 1<<INT2;		//Enable interrupt on pin INT2
	MCUCSR = 1<< ISC2;		//Interrupt on rising edge
}

