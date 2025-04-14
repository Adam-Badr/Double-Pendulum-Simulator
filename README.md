# Lyapunov Exponent Calculator + Double Pendulum Simulator

## About
This is a double pendulum simulator that accepts starting values and system conditions (e.g. masses of the pendulums), and numerically integrates both angles and angular velocities for a given duration. The program also can calculate lyapunov exponents, to quantify the chaos of the system. 

## Contents
- `Main.java`: Contains the main method. Edit the paramater variables of the DOUBLEPENDULUMSIM constructor to create a custom double pendulum simulator. Can customise both     lengths, both masses, the timestep, both starting angles, both starting angular velocities. 

- `DOUBLEPENDULUMSIM.java`: The class for the double pendulum simulator. Contains an implementation of the Runge-Kutta 4th order numerical integrator for 4 variables.

- `LyapunovExponent.java`: The class that calculates the lyapunov exponents and prints them. There are two implementations: a theoretical method and a linear algebra method; comment out the method you DON'T want to use, and uncomment the method you WANT to use. 

## Dependencies
- [Apache Commons Math 3.6.1](https://commons.apache.org/proper/commons-math/)

## License
This project uses Apache Commons Math, licensed under the Apache License, Version 2.0. See the LICENSE file for details.

🚫 This code is proprietary and confidential. Do not distribute or publish without explicit permission. This is currently being used as official IBO coursework for MAY 2025, so it is ESSENTIAL that this is not shared anywhere else.

## Derivation of the mathematics

This project simulates a double pendulum using equations derived via **Lagrangian mechanics**. The system consists of two point masses connected by massless rods under the influence of gravity. The kinetic and potential energy expressions are used to construct the Lagrangian:

\[
L = T - V
\]

Using the **Euler-Lagrange equations**, the system is reduced to a set of nonlinear, second-order ODEs. 

Let:
- θ₁, θ₂ = angular positions
- ω₁, ω₂ = angular velocities
- l₁, l₂ = rod lengths
- m₁, m₂ = masses
- Δ = θ₁ − θ₂
- g = gravitational acceleration

Then the system is governed by:

θ₁′ = ω₁

ω₁′ = [ m₂·l₁·ω₁²·sin(Δ)·cos(Δ)
+ m₂·g·sin(θ₂)·cos(Δ)
+ m₂·l₂·ω₂²·sin(Δ)
− (m₁ + m₂)·g·sin(θ₁) ]
/
[ (m₁ + m₂)·l₁ − m₂·l₁·cos²(Δ) ]

θ₂′ = ω₂

ω₂′ = [ −m₂·l₂·ω₂²·sin(Δ)·cos(Δ)
+ (m₁ + m₂)(g·sin(θ₁)·cos(Δ) − l₁·ω₁²·sin(Δ))
− g·sin(θ₂) ]
/
[ (m₁ + m₂)·l₂ − m₂·l₂·cos²(Δ) ]

These are numerically integrated using the **Runge-Kutta 4th order (RK4)** method, modified to fit 4 variables using 4 sets of 4 k variables.

Matrix systems that arise in the process are solved using **QR decomposition**, as provided by **Apache Commons Math 3.6.1** (only for method 2).

## 🧮 Mathematical Derivation

This project simulates a double pendulum using equations derived from **Lagrangian mechanics**. The system consists of two point masses connected by massless rods under the influence of gravity.

The **Lagrangian** is defined as:

L = T - V

where `T` is kinetic energy and `V` is potential energy. Applying the **Euler-Lagrange equations** results in a system of nonlinear second-order differential equations.

### Variables

- θ₁, θ₂: Angular positions  
- ω₁, ω₂: Angular velocities  
- l₁, l₂: Rod lengths  
- m₁, m₂: Masses  
- Δ = θ₁ − θ₂: Angular difference  
- g: Acceleration due to gravity  

### System of Equations

θ₁′  = ω₁

ω₁′  = [ m₂·l₁·ω₁²·sin(Δ)·cos(Δ)  
         + m₂·g·sin(θ₂)·cos(Δ)  
         + m₂·l₂·ω₂²·sin(Δ)  
         − (m₁ + m₂)·g·sin(θ₁) ]  
         /  
         [ (m₁ + m₂)·l₁ − m₂·l₁·cos²(Δ) ]

θ₂′  = ω₂

ω₂′  = [ −m₂·l₂·ω₂²·sin(Δ)·cos(Δ)  
         + (m₁ + m₂)(g·sin(θ₁)·cos(Δ) − l₁·ω₁²·sin(Δ))  
         − g·sin(θ₂) ]  
         /  
         [ (m₁ + m₂)·l₂ − m₂·l₂·cos²(Δ) ]

These equations are numerically integrated using the **Runge-Kutta 4th Order (RK4)** method, adapted for four variables using four sets of four `k` variables.

In **Method 2**, systems of equations arising during Lyapunov exponent computation are solved using **QR decomposition** via **Apache Commons Math 3.6.1**.

## 📈 Lyapunov Exponent: Mathematical Definition

Mathematically, the Lyapunov exponent describes how quickly nearby trajectories diverge over time ("Lyapunov Exponent", 2024):

δ(x₀ + ε)(t) − δ(x₀)(t) ≈ ε · e^(λt)

Where:

- δ(t): State vector function at time `t`  
- x₀: Initial state vector  
- ε: Small perturbation vector  
- λ: Lyapunov exponent (s⁻¹)  
- t: Time (s)

---

### Step 1: Divide both sides by ε

[δ(x₀ + ε)(t) − δ(x₀)(t)] / ε ≈ e^(λt)

---

### Step 2: Take the natural logarithm and divide by t

(1 / t) · ln( [δ(x₀ + ε)(t) − δ(x₀)(t)] / ε ) ≈ λ

---

### Step 3: Take limits as ε → 0 and t → ∞

λ = lim(t→∞) lim(ε→0) (1 / t) · ln( [δ(x₀ + ε)(t) − δ(x₀)(t)] / ε )

The expression inside the logarithm becomes the derivative of the state vector at time `t`:

λ = lim(t→∞) (1 / t) · ln( δ̇(x(t)) )

Because `x(t)` depends on its prior state, the total derivative chain is:

λ = lim(t→∞) (1 / t) · ln( δ̇(x(t)) × δ̇(x(t−1)) × … )

Using log properties:

λ = lim(t→∞) (1 / t) · Σ ln( δ̇(x(i)) )  for i = 1 to t

This λ value represents the **average exponential rate of divergence** of nearby trajectories. A **positive λ** indicates chaos.

> ℹ️ In Method 1, the system is approximated using four 1D maps.  
> In Method 2, QR decomposition is used to compute accurate Lyapunov exponents.




