import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Abstract base class encapsulating common state and behavior for Ant and Doodlebug.
 */
public abstract class Organism {
    protected int row;
    protected int col;
    protected int age;
    protected int breedSteps;
    protected boolean moved;

    public Organism(int row, int col) {
        this.row = row;
        this.col = col;
        this.age = 0;
        this.breedSteps = 0;
        this.moved = false;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public void setPosition(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public boolean hasMoved() {
        return moved;
    }

    public void setMoved(boolean moved) {
        this.moved = moved;
    }

    public void incrementAge() {
        age++;
        breedSteps++;
    }

    public abstract void move(World world);

    public abstract void breed(World world);

    public abstract boolean isStarving();

    public abstract String getSymbol();

    public abstract Color getDisplayColor();

    protected List<int[]> getEmptyAdjacentCells(World world) {
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        List<int[]> emptyCells = new ArrayList<>();

        for (int[] direction : directions) {
            int nextRow = row + direction[0];
            int nextCol = col + direction[1];
            if (world.isInBounds(nextRow, nextCol) && world.getAt(nextRow, nextCol) == null) {
                emptyCells.add(new int[]{nextRow, nextCol});
            }
        }
        return emptyCells;
    }

    protected int[] pickEmptyAdjacent(World world, Random random) {
        List<int[]> emptyCells = getEmptyAdjacentCells(world);
        if (emptyCells.isEmpty()) {
            return null;
        }
        return emptyCells.get(random.nextInt(emptyCells.size()));
    }
}
