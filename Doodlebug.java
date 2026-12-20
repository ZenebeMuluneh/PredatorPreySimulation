import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Predator organism represented by a red "X" on the 20x20 grid.
 */
public class Doodlebug extends Organism {
    private static final int DOODLEBUG_BREED_INTERVAL = 8;
    private static final int DOODLEBUG_STARVE_LIMIT = 3;

    private int stepsSinceLastMeal;

    public Doodlebug(int row, int col) {
        super(row, col);
        stepsSinceLastMeal = 0;
    }

    @Override
    public void move(World world) {
        Random random = world.getRandom();
        List<int[]> adjacentAnts = new ArrayList<>();
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        for (int[] direction : directions) {
            int nextRow = row + direction[0];
            int nextCol = col + direction[1];

            if (world.isInBounds(nextRow, nextCol)
                    && world.getAt(nextRow, nextCol) instanceof Ant) {
                adjacentAnts.add(new int[]{nextRow, nextCol});
            }
        }

        if (!adjacentAnts.isEmpty()) {
            int[] prey = adjacentAnts.get(random.nextInt(adjacentAnts.size()));
            world.eatAndMove(this, prey[0], prey[1]);
            stepsSinceLastMeal = 0;
        } else {
            int[] direction = directions[random.nextInt(directions.length)];
            int nextRow = row + direction[0];
            int nextCol = col + direction[1];

            if (world.isInBounds(nextRow, nextCol) && world.getAt(nextRow, nextCol) == null) {
                world.moveOrganism(this, nextRow, nextCol);
            }
            stepsSinceLastMeal++;
        }

        moved = true;
    }

    @Override
    public void breed(World world) {
        if (breedSteps >= DOODLEBUG_BREED_INTERVAL) {
            int[] destination = pickEmptyAdjacent(world, world.getRandom());
            if (destination != null) {
                world.setAt(destination[0], destination[1],
                        new Doodlebug(destination[0], destination[1]));
                breedSteps = 0;
            }
        }
    }

    @Override
    public boolean isStarving() {
        return stepsSinceLastMeal >= DOODLEBUG_STARVE_LIMIT;
    }

    @Override
    public String getSymbol() {
        return "X";
    }

    @Override
    public Color getDisplayColor() {
        return new Color(211, 47, 47);
    }
}
