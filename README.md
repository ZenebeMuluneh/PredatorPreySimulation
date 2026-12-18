# 2D Predator–Prey Simulation

[https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white]
[https://img.shields.io/badge/UI-Java%20Swing-007396?style=for-the-badge]
[https://img.shields.io/badge/Course-ECEg3101%20OOP-1f6feb?style=for-the-badge]
[https://img.shields.io/badge/Status-Completed-2ea043?style=for-the-badge]

> **Debre Birhan University** · College of Engineering · Department of Electrical and Computer Engineering  
> **Course Title:** Object Oriented Programming (`ECEg3101`)  
> **Project Title:** 2D Predator–Prey Simulation (`PredatorPreySimulation`)

---

## Overview

An interactive **20 × 20** grid simulation written in Java Swing that models a dynamic predator–prey ecosystem between **Doodlebugs (`X`)** and **Ants (`o`)**. The project demonstrates core **Object-Oriented Programming** concepts—inheritance, polymorphism, encapsulation, and method overriding—through a real-time graphical interface.

## Simulation Rules

| Organism | Symbol | Initial Count | Move Rule | Breed Rule | Starve Rule |
| :--- | :---: | :---: | :--- | :--- | :--- |
| **Doodlebug** (Predator) | `X` (Red) | `5` | Moves first. Eats an adjacent Ant (`o`) if available; otherwise moves randomly to an empty adjacent cell. | Every **8** time steps (if adjacent cell is empty). | Dies if it does not eat an Ant within **3** time steps. |
| **Ant** (Prey) | `o` (Blue) | `100` | Moves randomly to an empty adjacent cell after all Doodlebugs move. | Every **3** time steps (if adjacent cell is empty). | — |

- Enclosed **20 × 20** grid (no wrapping or moving off edges).
- Only one organism may occupy a cell at a time.

## OOP Architecture

```text
Organism (Superclass)
 ├── Ant (Subclass — extends Organism)
 └── Doodlebug (Subclass — extends Organism)

World (Simulation Controller)
PredatorPreyGUI (Swing JFrame View)
PredatorPreySimulation (Main Entry Point)
