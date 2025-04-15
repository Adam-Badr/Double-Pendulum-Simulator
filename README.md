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

\[
L = T - V
\]

Where:
- \( T \) is the **kinetic energy**
- \( V \) is the **potential energy**

Applying the **Euler-Lagrange** equations yields a system of **nonlinear second-order differential equations**. The dynamic variables are:

- \( \theta_1, \theta_2 \): angular positions  
- \( \omega_1 = \dot{\theta}_1, \omega_2 = \dot{\theta}_2 \): angular velocities  
- \( m_1, m_2 \): masses  
- \( l_1, l_2 \): rod lengths  
- \( g \): gravitational acceleration  
- \( \Delta = \theta_1 - \theta_2 \)

###  System of Equations

\[
\theta_1' = \omega_1
\]

\[
\omega_1' = \frac{ m_2 l_1 \omega_1^2 \sin(\Delta) \cos(\Delta) + m_2 g \sin(\theta_2) \cos(\Delta) + m_2 l_2 \omega_2^2 \sin(\Delta) - (m_1 + m_2) g \sin(\theta_1) }{ (m_1 + m_2) l_1 - m_2 l_1 \cos^2(\Delta) }
\]

\[
\theta_2' = \omega_2
\]

\[
\omega_2' = \frac{ -m_2 l_2 \omega_2^2 \sin(\Delta) \cos(\Delta) + (m_1 + m_2)(g \sin(\theta_1) \cos(\Delta) - l_1 \omega_1^2 \sin(\Delta)) - g \sin(\theta_2) }{ (m_1 + m_2) l_2 - m_2 l_2 \cos^2(\Delta) }
\]

These equations are integrated using the **RK4** method with four sets of four intermediate \( k \)-values to maintain numerical stability.

---

##  Lyapunov Exponent: Mathematical Foundation

The **Lyapunov exponent** \( \lambda \) quantifies the **average exponential rate of divergence** between two nearly identical trajectories:

\[
\delta(x_0 + \varepsilon)(t) - \delta(x_0)(t) \approx \varepsilon \cdot e^{\lambda t}
\]

### Step 1: Normalize and Linearize

\[
\frac{ \delta(x_0 + \varepsilon)(t) - \delta(x_0)(t) }{ \varepsilon } \approx e^{\lambda t}
\]

### Step 2: Logarithmic Transformation

\[
\frac{1}{t} \ln\left( \frac{ \delta(t) }{ \varepsilon } \right) \approx \lambda
\]

### Step 3: Limit Definition

\[
\lambda = \lim_{t \to \infty} \lim_{\varepsilon \to 0} \frac{1}{t} \ln\left( \frac{ \delta(t) }{ \varepsilon } \right)
\]

Alternatively, by chaining together time-dependent derivatives:

\[
\lambda = \lim_{t \to \infty} \frac{1}{t} \sum_{i=1}^{t} \ln\left( \left\| \dot{\delta}(x(i)) \right\| \right)
\]

Where \( \delta(t) \) is the evolving perturbation between two trajectories. A **positive** \( \lambda \) indicates **chaos**.

---

##  Lyapunov Methodologies

- **Method 1**: Converting the multivaribale state function vector into 4 one-dimensional maps for easier calculation, but is approximating the real Lyapunov exponents. 

- **Method 2**: Solve multivariable state function derivatives using **QR decomposition** via Apache Commons Math 3.6.1 for higher accuracy.

---

## ⚙️ Dependencies

- Java 8+
- [Apache Commons Math 3.6.1](https://commons.apache.org/proper/commons-math/)

---

##  License

This project includes Apache Commons Math under the **Apache License 2.0**. See `LICENSE` for full terms.

---

##  Relevance

This project was designed as part of an independent research project, which was additionally utilized for the **International Baccalaureate Diploma Programme (IBDP)**. It reflects both theoretical and computational exploration into deterministic chaos and nonlinear dynamical systems.

---



