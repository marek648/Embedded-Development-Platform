#ifndef PWM
#define PWM

#include <avr/io.h>


void PWMInit();
void ServosInit();
void SpeedMotorA(int speed);
void SpeedMotorB(int speed);
void GenerateServosPWM(int steer_servo,int servos_arm[6]);
#endif