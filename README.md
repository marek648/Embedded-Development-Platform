# Robotics Development Platform  
*A Bachelor’s Thesis project — custom robot platform with PCB design, embedded firmware, and Android control app*  

<img src="https://github.com/marek648/Robotics-Development-Platform/blob/main/Images/Robot.jpg" width="20%"> <img src="https://github.com/marek648/Robotics-Development-Platform/blob/main/Images/RobotInside.jpg" width="50%">

---

## 📖 Overview  
This project documents the design and implementation of a **robotics development platform** created as part of my Bachelor’s Thesis at Brno University of Technology.  
The work covered **PCB design, microcontroller programming, hardware integration, and Android application development**, resulting in a fully functional robot capable of autonomous behaviors and remote control.  

---

## 🛠 Tools & Techniques  
- **Hardware:** Custom PCB, AVR ATmega32 microcontroller, H-bridge motor drivers, ultrasonic & infrared sensors, line-following sensors, encoders, IMU.  
- **Firmware:** Low-level C programming, peripheral drivers (PWM, timers, UART, SPI, I2C), motor control, sensor integration.  
- **Software:** Android application (Kotlin/Android Studio) for Bluetooth-based remote control.  
- **Integration:** End-to-end embedded hardware–software system tested in real-world scenarios.  

---

## ✨ Features  
- Remote robot control via custom Android Bluetooth app.  
- Real-time encoder feedback for distance measurement.  
- Ultrasonic and infrared sensors for obstacle detection (front/back).  
- Battery voltage monitoring.  
- Line-following algorithms with obstacle detection and stop behavior.  

---

## 🎥 Videos  

- **App** — Configuration of the control application.  
- **Encoder** — Encoder test; display shows *"Vzdialenost"* (distance).  
- **IR_sensor** — Infrared sensor test; display shows *"Predmet pred"* (object in front).  
- **Ultrasonic_sensor** — Ultrasonic sensor test; display shows *"Predmet za"* (object behind).  
- **Voltage_battery** — Battery voltage test; display shows *"Napatie"* (voltage).  
- **Remote_robot** — Remote control demonstration using the Android app.  
- **Linefollow1** — Robot follows a black line.  
- **Linefollow2** — Robot follows a black line and stops when an obstacle is detected.  

---

## 📂 Repository Structure  
- `/Firmware` — C code for AVR ATmega32 firmware (motor drivers, sensors, communication).  
- `/Android_App` — Source code of the Android Bluetooth control application.  
- `/PCB_Design` — Schematics and board design files for the custom controller PCB.  
- `/Images` — Photos of the robot and hardware.  
- `/Docs` — Thesis document and supporting materials.  

---

## 📜 References  
- Bachelor’s Thesis: *Robotics Development Platform* (Brno University of Technology, 2020)  
