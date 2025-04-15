# Lyapunov Exponent Calculator + Double Pendulum Simulator

> ⚠️ **CONFIDENTIAL:** This project is currently being used as official IBO coursework for MAY 2025. **Do not distribute or publish** without explicit permission.  
> Developed by **Adam Badr**.

---

## Overview

This Java-based simulator numerically evolves a **double pendulum system** using equations derived from **Lagrangian mechanics**, and calculates the system’s **Lyapunov exponents**—a measure of chaos—using two distinct methods. It quantifies how sensitive the system is to small changes in initial conditions.

The project showcases how **applied mathematics**, **numerical analysis**, and **linear algebra** intersect in a computational physics context.

---

## Contents

- `Main.java`: Sets parameters (masses, lengths, initial angles and velocities, timestep) and runs the simulation.
- `DOUBLEPENDULUMSIM.java`: Simulates the double pendulum using the **Runge-Kutta 4th Order** method (RK4) across four variables.
- `LyapunovExponent.java`: Calculates the largest Lyapunov exponent using:
  - Method 1: one-dimensional map simplification (approximate)
  - Method 2: **QR decomposition** (accurate)

---

## Mathematical Derivation

### System Description

This project simulates a double pendulum system—two point masses suspended on massless rods, under gravity. The Lagrangian is given by:

**L = T - V**

Where:
- *T* is the kinetic energy  
- *V* is the potential energy

Applying the **Euler-Lagrange equations** results in a system of **nonlinear second-order differential equations**. The key variables are:

- θ₁, θ₂: Angular positions  
- ω₁ = dθ₁/dt, ω₂ = dθ₂/dt: Angular velocities  
- m₁, m₂: Masses  
- l₁, l₂: Rod lengths  
- g: Gravitational acceleration  
- Δ = θ₁ − θ₂

### System of Equations

![Double Pendulum Simulation](images/equations.png)

These equations are integrated using the **RK4** method, adapted to handle four coupled first-order equations through four sets of intermediate \( k \)-values per time step.

---

## Lyapunov Exponent: Mathematical Foundation

The **Lyapunov exponent** (λ) quantifies the **average exponential rate of divergence** between two nearly identical trajectories:

δ(x₀ + ε)(t) − δ(x₀)(t) ≈ ε · e^(λt)

### Step 1: Divide by ε

[δ(x₀ + ε)(t) − δ(x₀)(t)] / ε ≈ e^(λt)

### Step 2: Take logarithms and divide by t. Then take the limit as ε (the size of the perturbation) approaches 0

lim (ε → 0) (1 / t) · ln( [δ(x₀ + ε)(t) − δ(x₀)(t)] / ε ) ≈ λ

### Step 3: Recognize the expression inside the logarithm as the derivative of the state function. Then take the limit as t → ∞

λ = lim (t → ∞) (1 / t) · ln( δ̇(t) )

Alternatively, by applying the chain rule across time:

λ = lim (t → ∞) (1 / t) · Σ ln(‖δ̇(x(i))‖) for i = 1 to t

Here:
- A **positive λ** indicates chaos
- A **zero λ** indicates neutral stability
- A **negative λ** indicates contraction

Most stable systems are expected to have a largest Lyapunov exponent of **zero**.  
For chaotic attractors, one exponent is **positive**, one is **zero** (due to time invariance), and the rest are **negative**. This full structure is only observed using **Method 2**.

---

## Lyapunov Methodologies

- **Method 1**: Converts the multivariable state function into four one-dimensional maps to simplify the calculation. This method provides an approximation of the Lyapunov exponent and is easier to compute but less accurate.

- **Method 2**: Solves the full multivariable system using **QR decomposition** via Apache Commons Math 3.6.1, offering more accurate values for the lyapunov exponent spectrum.

---

## Dependencies

- Java 8+  
- [Apache Commons Math 3.6.1](https://commons.apache.org/proper/commons-math/)

---

## License

This project includes Apache Commons Math under the **Apache License 2.0**. See `LICENSE` for full terms.

---

## Relevance

This project was developed as part of an independent research project, and was also submitted as coursework for the **International Baccalaureate Diploma Programme (IBDP)**. It reflects both theoretical and computational exploration into deterministic chaos and nonlinear dynamical systems.

---


