# Debre Birhan University
## College of Engineering
### Department of Electrical and Computer Engineering

[https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white]
[https://img.shields.io/badge/UI-Java%20Swing-007396?style=flat-square]
[https://img.shields.io/badge/Course-ECEg3101-1f6feb?style=flat-square]

- **Course Title:** Object Oriented Programming
- **Course Code:** `ECEg3101`
- **Project Title:** 2D Predator–Prey Simulation (`PredatorPreySimulation`)

### Group Members

| No. | Name | Student ID |
| :-: | :--- | :--- |
| 1 | Alemseged Bogale | `DBU1701225` |
| 2 | Ephrem Gezahegn | `DBU1701261` |
| 3 | Tamirat G/meskel | `DBU1701071` |
| 4 | Yared Gatew | `DBU1701240` |
| 5 | Yonas Zebene | `DBU1701202` |
| 6 | Yonas Shitaw | `DBU1701203` |
| 7 | Zenebe Muluneh | `DBU1701217` |

- **Submitted To:** Daniel G.
- **Submission Date:** Dec 23, 2026

## Project Structure (`Source Packages > predatorpreysimulation`)

| File | Role | Description |
| :--- | :--- | :--- |
| **`Ant.java`** | Subclass | `extends Organism` — moves randomly to an adjacent empty cell and breeds after **3** time steps. |
| **`Doodlebug.java`** | Subclass | `extends Organism` — hunts adjacent ants first (otherwise moves like an ant), breeds after **8** time steps, and starves if it does not eat an ant within **3** time steps. |
| **`Organism.java`** | Superclass | Holds shared state (`row`, `col`, `age`, `moved`) and base behaviors. |
| **`PredatorPreyGUI.java`** | Swing UI (`JFrame`) | Renders the `20 × 20` grid (`X` for Doodlebugs, `o` for Ants, blank for empty), step counter, live counts, **Next Step**, and **Reset**. |
| **`PredatorPreySimulation.java`** | Entry Point | Contains the `main` method launching the application. |
| **`World.java`** | Simulation Manager | Manages the `20 × 20` grid, initializes **5** doodlebugs and **100** ants, and advances each time step (doodlebugs move before ants). |

## How to Open and Run in NetBeans

1. Open **NetBeans IDE**.
2. Click **File > New Project...**
3. Under **Categories**, select **Java**, and under **Projects**, select **Java Application**, then click **Next**.
4. Enter **Project Name** as `PredatorPreySimulation` and click **Finish**.
5. Under **Source Packages**, create/open the `predatorpreysimulation` package and add each **Class Name** (`Organism`, `Ant`, `Doodlebug`, `World`, `PredatorPreyGUI`, `PredatorPreySimulation`) with its corresponding code.
6. Press **F6** or click **Run Project** (green play icon) to open the **2D Predator-Prey Simulation - ECEg3101** window.
7. Click **Next Step** to advance one step at a time and observe updates in `X` and `o`, or click **Reset** to return to **Time Step: 0**.
