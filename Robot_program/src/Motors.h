#ifndef Motor
#define Motor

#include <avr/io.h>

void motorsInit();
void motorAUp();
void motorADown();
void motorAStop();
void motorBDown();
void motorBUp();
void motorBStop();

#endif