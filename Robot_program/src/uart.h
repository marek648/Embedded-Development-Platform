/*
 * Header file of UART library
 
 * Created: 21.1 2020
 * Author: Marek Lörinc <xlorin00@stud.fit.vutbr.cz>
 *
 */ 

void uart_init(unsigned int baudrate);			// initialize serial port.
unsigned char uartReceive();					// receive 1 character 
void uartTransmit(unsigned char data);			// send 1 character
