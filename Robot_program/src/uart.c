/*
 * UART library - initialize uart, receive and transmit data
 
 * Created: 21.1 2020
 * Author: Marek Lörinc <xlorin00@stud.fit.vutbr.cz>
 *
 */ 

#include <avr/io.h>
#include <avr/interrupt.h>
#include <stdio.h>
#include <avr/pgmspace.h>
#include <util/delay.h>

#include "uart.h"

void uart_init(unsigned int baudrate)
{
	#define BAUD_PRESCALE (((16000000/(baudrate*16UL)))-1)
	/* First init for the uart */
	unsigned int calcBaudrate;
	DDRD |= (1<<PD1);
	DDRD &= ~(1<<PD0);
	PORTB |= (1<<PD1) |(1<<PD0);
	
	UCSRB |= (1<<RXEN) | (1<<TXEN) | (1<<RXCIE);
	UCSRC = (1 << UCSZ1) | (1 << UCSZ0);
	
	UBRRH  = (BAUD_PRESCALE >> 8);
	UBRRL  = BAUD_PRESCALE;
	
}

/**
 * Data receiving
 */
unsigned char uartReceive() {
	// wait for data to be received
	while ( !(UCSRA & (1<<RXC)) ) 	
		;
  	// get and return received data from buffer */
  	return UDR;
}

/**
 * Data transmiting
 */
void uartTransmit(unsigned char data) {
	/* Wait for empty transmit buffer */
	while ( !( UCSRA & (1<<UDRE))) 
		;
	/* Put data into buffer, sends the data */
	UDR = data;
}

