# Lyapunov exponent calculator + double pendulum simulator

...

## Contents
- `Main.java`: Contains the main method. Edit the paramater variables of the DOUBLEPENDULUMSIM constructor to create a custom double pendulum simulator. Can customise both     lengths, both masses, the timestep, both starting angles, both starting angular velocities. 

- `DOUBLEPENDULUMSIM.java`: The class for the double pendulum simulator. Contains an implementation of the Runge-Kutta 4th order numerical integrator for 4 variables.

- `LyapunovExponent.java`: The class that calculates the lyapunov exponents and prints them. There are two implementations: a theoretical method and a linear algebra method; comment out the method you DON'T want to use, and uncomment the method you WANT to use. 

## Dependencies
- [Apache Commons Math 3.6.1](https://commons.apache.org/proper/commons-math/)

## License
This project uses Apache Commons Math, licensed under the Apache License, Version 2.0. See the LICENSE file for details.

🚫 This code is proprietary and confidential. Do not distribute or publish without explicit permission. This is currently being used as official IBO coursework for MAY 2025, so it is ESSENTIAL that this is not shared anywhere else.