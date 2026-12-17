import java.util.Scanner;
import javax.swing.SwingUtilities;

public class PredatorPreySimulation {

    public static void main(String[] args) {
        boolean consoleMode = false;
        for (String argument : args) {
            if ("--console".equalsIgnoreCase(argument)) {
                consoleMode = true;
                break;
            }
        }

        if (consoleMode) {
            runConsoleMode();
        } else {
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    World world = new World();
                    PredatorPreyGUI gui = new PredatorPreyGUI(world);
                    gui.setVisible(true);
                }
            });
        }
    }

    private static void runConsoleMode() {
        World world = new World();
        Scanner scanner = new Scanner(System.in);

        System.out.println("PREDATOR-PREY SIMULATION - CONSOLE MODE");
        System.out.println("Initial population: "
                + world.countDoodlebugs() + " doodlebugs, "
                + world.countAnts() + " ants.");

        while (true) {
            System.out.print("Press Enter for the next step, or type q to quit: ");
            String input = scanner.nextLine();

            if (input.trim().equalsIgnoreCase("q")) {
                break;
            }

            world.step();
            System.out.println("Time Step: " + world.getTimeStep()
                    + " | Doodlebugs: " + world.countDoodlebugs()
                    + " | Ants: " + world.countAnts());

            if (world.countDoodlebugs() == 0 && world.countAnts() == 0) {
                System.out.println("No organisms remain. Simulation finished.");
                break;
            }
        }

        scanner.close();
        System.out.println("Simulation ended.");
    }
}
