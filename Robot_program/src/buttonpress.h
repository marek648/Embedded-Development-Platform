/*
 * Library for button usage  
 
 * Created: 21.1 2020
 * Author: Marek Lörinc <xlorin00@stud.fit.vutbr.cz>
 *
 */ 
#ifndef ButtonPress
#define ButtonPress

#include <avr/io.h>

char ButtonPressed(int idBtn, unsigned char pin, unsigned char portBit);

char Pressed[numberOfButtons];

void buttonsInit(){
	DDRB &= ~(1<<PINB4) & ~(1<<PINB3) & ~(1<<PINB1) & ~(1<<PINB0);	// Set pins for buttons as internals
	PORTB |= (1<<PINB4) | (1<<PINB3) | (1<<PINB1) | (1<<PINB0);		// Enable pullup rezistors on these pins
}


char ButtonPressed(int idBtn, unsigned char pin, unsigned char portBit)
{
	if (bit_is_clear(pin, portBit))
	{
		_delay_ms(100);
		if (Pressed[idBtn] == 0)
		{
			Pressed[idBtn] = 1;
			return 1;
		}
		
	}
	else
	{
		Pressed[idBtn] = 0;
	}
	return 0;
}

#endif