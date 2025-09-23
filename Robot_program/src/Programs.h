#ifndef Progr
#define Progr

#include <avr/io.h>
#include <util/delay.h>
#include <avr/interrupt.h>
#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>
#include "i2cmaster.h"
#include "uart.h"
#include "DS1307.h"
#include "i2c_lcd.h"
#include "24cXX.h"
#include "sensors.h"
#include "MPU6050.h"
#include "PWM.h"
#include "Motors.h"

void main_menu_lcd();
void show_time_voltage_obsdistance();
void follow_line();
void show_IMU_info();

char data[20],time[21]; // data to write string to display, time for RTC
static volatile int pulse = 0; //pulse length of ultrasonic sensor
static volatile int steer_servo = 3300; // angle of steer servo
static volatile unsigned long enc = 0; // encoder number of incoming pulses

#endif