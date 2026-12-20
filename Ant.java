import java.awt.Color;
import java.util.Random;

/**
 * Prey organism represented by a blue "o" on the 20x20 grid.
 */
public class Ant extends Organism {
    private static final int ANT_BREED_INTERVAL = 3;

    public Ant(int row, int col) {
        super(row, col);
    }

    @Override
    public void move(World world) {
        Random random = world.getRandom();
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        int[] direction = directions[random.nextInt(directions.length)];
        int nextRow = row + direction[0];
        int nextCol = col + direction[1];

        if (world.isInBounds(nextRow, nextCol) && world.getAt(nextRow, nextCol) == null) {
            world.moveOrganism(this, nextRow, nextCol);
        }
        moved = true;
    }

    @Override
    public void breed(World world) {
        if (breedSteps >= ANT_BREED_INTERVAL) {
            int[] destination = pickEmptyAdjacent(world, world.getRandom());
            if (destination != null) {
                world.setAt(destination[0], destination[1],
                        new Ant(destination[0], destination[1]));
                breedSteps = 0;
            }
        }
    }

    @Override
    public boolean isStarving() {
        return false;
    }

    @Override
    public String getSymbol() {
        return "o";
    }

    @Override
    public Color getDisplayColor() {
        return new Color(25, 118, 210);
    }
}
