/*=============================================================
Libray fuctions to access the popular DS1307 RTC IC with AVR
Microcontroller.

(c) 13 September 2013 by Vassilis Serasidis
Home: http://www.serasidis.gr
e-mail: avrsite@yahoo.gr , info@serasidis.gr
	
This library is distributed under GPL v3 licence.

edited by: Marek Lörinc
====================================================================================*/

#include <avr/io.h>
#include <util/delay.h>
#include "i2cmaster.h"
#include "DS1307.h"

//======================================================================
//
//
//======================================================================
//Read data from RTC
void DS1307Read(unsigned char address,unsigned char *data)
{
	
	i2c_start(DS1307_ADDR + I2C_WRITE);
	i2c_write(address);
	i2c_start(DS1307_ADDR + I2C_READ);
	*data=i2c_readNak();
	i2c_stop();
	_delay_ms(5);
}

//======================================================================
//
//
//======================================================================
//Read RTC data as second,minutes...  and store it to array
void DS1307ReadASCII(char dateTime[21])
{
	unsigned char axe_value, clockData;
	DS1307Read(0x00,&clockData); //seconds.
	dateTime[19]='\0';
	dateTime[18]=48+(clockData & 0b00001111);
	dateTime[17]=48+((clockData & 0b01110000)>>4);
	dateTime[16]=':';
	
	DS1307Read(0x01,&clockData);	//minutes
	dateTime[15]=48+(clockData & 0b00001111);
	dateTime[14]=48+((clockData & 0b01110000)>>4);
	dateTime[13]=':';
	
	DS1307Read(0x02,&clockData);	//hours
	dateTime[12]=48+(clockData & 0b00001111);
	dateTime[11]=48+((clockData & 0b01110000)>>4);
	dateTime[10]=' ';
		
	DS1307Read(0x06,&clockData);	//year
	dateTime[9]=48+(clockData & 0b00001111);
	dateTime[8]=48+((clockData & 0b11110000)>>4);
	dateTime[7]='0';
	dateTime[6]='2';
	dateTime[5]='.';
		
	DS1307Read(0x05,&clockData);	//month
	dateTime[4]=48+(clockData & 0b00001111);
	dateTime[3]=48+((clockData & 0b00010000)>>4);
	dateTime[2]='.';
		
	DS1307Read(0x04,&clockData);	//day
	dateTime[1]=48+(clockData & 0b00000111);
	dateTime[0]=48+((clockData & 0b00110000)>>4);
}		
//======================================================================
//
//
//======================================================================
//Write data to RTC
void DS1307Write(unsigned char address,unsigned char data)
{
	i2c_start(DS1307_ADDR + I2C_WRITE);
	i2c_write(address);
	i2c_write(data);
	i2c_stop();
	_delay_ms(5);
}
	
	

