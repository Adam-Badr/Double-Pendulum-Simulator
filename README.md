# Lyapunov Exponent Calculator + Double Pendulum Simulator

> ⚠️ **CONFIDENTIAL:** This project is currently being used as official IBO coursework for MAY 2025. **Do not distribute or publish** without explicit permission.  
> Developed by **Adam Badr**.

---

##  Overview

This Java-based simulator numerically evolves a **double pendulum system** using equations derived from **Lagrangian mechanics**, and calculates the system’s **Lyapunov exponents**—a measure of chaos—using two distinct methods. It quantifies how sensitive the system is to small changes in initial conditions.

The project showcases how **applied mathematics**, **numerical analysis**, and **linear algebra** intersect in a computational physics context.

---

##  Contents

- `Main.java`: Sets parameters (masses, lengths, initial angles and velocities, timestep) and runs the simulation.
- `DOUBLEPENDULUMSIM.java`: Simulates the double pendulum using the **Runge-Kutta 4th Order** method (RK4) across four variables.
- `LyapunovExponent.java`: Calculates the largest Lyapunov exponent using:
  - Method 1: Finite-difference evolution (approximated)
  - Method 2: **QR decomposition** (accurate)

---

##  Mathematical Derivation

###  System Description

This project simulates a double pendulum system—two point masses suspended on massless rods, under gravity. The Lagrangian is given by:

**L = T - V**

Where:
- *T* is the kinetic energy
- *V* is the potential energy

Applying the **Euler-Lagrange equations** results in a system of **nonlinear second-order differential equations**. The key variables are:

- θ₁, θ₂: angular positions  
- ω₁ = dθ₁/dt, ω₂ = dθ₂/dt: angular velocities  
- m₁, m₂: masses  
- l₁, l₂: rod lengths  
- g: gravitational acceleration  
- Δ = θ₁ − θ₂

###  System of Equations

![Double Pendulum Simulation](images/equations.png)

These equations are integrated using the **RK4** method adapted to work with four sets of four intermediate \( k \)-values.

---

##  Lyapunov Exponent: Mathematical Foundation

The **Lyapunov exponent** (λ) quantifies the **average exponential rate of divergence** between two nearly identical trajectories:

δ(x₀ + ε)(t) − δ(x₀)(t) ≈ ε · e^(λt)

### Step 1: divide by epsilon (ε)

[δ(x₀ + ε)(t) − δ(x₀)(t)] / ε ≈ e^(λt)

### Step 2: Take logarithms on both sides and divide by t. Take the limit as epsilon(the amount of peturbation) approaches 0

lim (ε → 0)(1 / t) · ln( [[δ(x₀ + ε)(t) − δ(x₀)(t)] / ε] ) ≈ λ

### Step 3: Notice the argument of the logarithm is the derivative of the state function. Take the limit as t approaches ∞

λ = lim (t → ∞) (1 / t) · ln( δ̇(t))

Alternatively, by using the chain rule on the state vector function

λ = lim (t → ∞) (1 / t) · Σ ln(‖δ̇(x(i))‖)   for i = 1 to t

Where λ > 0 indicates chaos. Most stable systems are expected to have a lyapunov exponent of 0. If the system is on a chaotic attractor, at least one lyapunov exponent is 0 (this is only observed in method 2).

---

##  Lyapunov Methodologies

- **Method 1**: Converting the multivaribale state function vector into 4 one-dimensional maps for easier calculation, but is approximating the real Lyapunov exponents. 

- **Method 2**: Solve multivariable state function derivatives using **QR decomposition** via Apache Commons Math 3.6.1 for higher accuracy.

---

##  Dependencies

- Java 8+
- [Apache Commons Math 3.6.1](https://commons.apache.org/proper/commons-math/)

---

##  License

This project includes Apache Commons Math under the **Apache License 2.0**. See `LICENSE` for full terms.

---

##  Relevance

This project was designed as part of an independent research project, which was additionally utilized for the **International Baccalaureate Diploma Programme (IBDP)**. It reflects both theoretical and computational exploration into deterministic chaos and nonlinear dynamical systems.

---



