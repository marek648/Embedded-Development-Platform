/*
 * MPU6050.c - Get data from MPU6050 sensor
 * 
 * Created: 5.5.2020
 * Author: Suraj
 * Edited by: Marek Lörinc
 * This file is inspired by tutorial: https://www.electronicwings.com/avr-atmega/mpu6050-gyroscope-accelerometer-temperature-interface-with-atmega16
 */ 
/*====================================================================================*/

#include <avr/io.h>
#include <util/delay.h>
#include "MPU6050.h"
#include "i2cmaster.h"


//--------------------------------------------------------------------
void MPU6050_Init()										/* Gyro initialization function */
{
	_delay_ms(150);										/* Power up time >100ms */
	i2c_start_wait(0xD2);								/* Start with device write address */
	i2c_write(SMPLRT_DIV);								/* Write to sample rate register */
	i2c_write(0x07);									/* 1KHz sample rate */
	i2c_stop();

	i2c_start_wait(0xD2);
	i2c_write(PWR_MGMT_1);								/* Write to power management register */
	i2c_write(0x01);									/* X axis gyroscope reference frequency */
	i2c_stop();
	
	i2c_start_wait(0xD2);
	i2c_write(CONFIG);									/* Write to Configuration register */
	i2c_write(0x00);									/* Fs = 8KHz */
	i2c_stop();

	i2c_start_wait(0xD2);
	i2c_write(GYRO_CONFIG);								/* Write to Gyro configuration register */
	i2c_write(0x18);									/* Full scale range +/- 2000 degree/C */
	i2c_stop();

	i2c_start_wait(0xD2);
	i2c_write(INT_ENABLE);								/* Write to interrupt enable register */
	i2c_write(0x01);
	i2c_stop();
}

void MPU_Start_Loc()
{
	i2c_start_wait(0xD2);								/* I2C start with device write address */
	i2c_write(ACCEL_XOUT_H);							/* Write start location address from where to read */
	i2c_rep_start(0xD3);							/* I2C start with device read address */
}

void Read_RawValue()
{
	MPU_Start_Loc();									
	/* Read Acc Temp and Gyro values */
	Acc_x = (((int)i2c_readAck()<<8) | (int)i2c_readAck());
	Acc_y = (((int)i2c_readAck()<<8) | (int)i2c_readAck());
	Acc_z = (((int)i2c_readAck()<<8) | (int)i2c_readAck());
	Temperature = (((int)i2c_readAck()<<8) | (int)i2c_readAck());
	Gyro_x = (((int)i2c_readAck()<<8) | (int)i2c_readAck());
	Gyro_y = (((int)i2c_readAck()<<8) | (int)i2c_readAck());
	Gyro_z = (((int)i2c_readAck()<<8) | (int)i2c_readNak());
	i2c_stop();
}