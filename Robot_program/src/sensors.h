#ifndef Sensors
#define Sensors

#include <avr/io.h>

void UltraSonarInit();
void adc_init();
uint16_t adc_read(uint8_t ch);
void encoderInit();

#endif