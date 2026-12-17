# 2D Predator–Prey Simulation (`ECEg3101`)

Object-Oriented Programming (OOP) group project implementing a **20 × 20** grid simulation of **Doodlebugs** (predators, shown as **`X`**) and **Ants** (prey, shown as **`o`**) in Java Swing.

## Project Structure

- **`Organism.java`** — Superclass holding shared state (`row`, `col`, `age`, `moved`) and base behaviors.
- **`Ant.java`** — Subclass (`extends Organism`) that moves randomly to an adjacent empty cell and breeds after **3** time steps.
- **`Doodlebug.java`** — Subclass (`extends Organism`) that hunts adjacent ants first (otherwise moves like an ant), breeds after **8** time steps, and starves if it does not eat an ant within **3** time steps.
- **`World.java`** — Manages the `20 × 20` grid, initializes **5** doodlebugs and **100** ants, and advances each time step (doodlebugs move before ants).
- **`PredatorPreyGUI.java`** — Swing UI (`JFrame`) rendering the grid, step counter, live counts, **Next Step**, and **Reset**.
- **`PredatorPreySimulation.java`** — Entry point (`main` method) launching the application.

## How to Run in NetBeans

1. Open **NetBeans IDE** and open or create the project (`PredatorPreySimulation`).
2. Place all six `.java` files inside the `predatorpreysimulation` package under **Source Packages**.
3. Click **Clean and Build**, then **Run** (`F6`).
4. Click **Next Step** to advance one time step at a time, or **Reset** to restart from **Time Step: 0**.
