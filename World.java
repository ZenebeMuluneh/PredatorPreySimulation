import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class World {
    public static final int GRID_SIZE = 20;
    public static final int INITIAL_DOODLEBUGS = 5;
    public static final int INITIAL_ANTS = 100;

    private final Organism[][] grid;
    private final Random random;
    private int timeStep;

    public World() {
        grid = new Organism[GRID_SIZE][GRID_SIZE];
        random = new Random();
        populateInitialCritters();
    }

    public final void populateInitialCritters() {
        for (int row = 0; row < GRID_SIZE; row++) {
            for (int col = 0; col < GRID_SIZE; col++) {
                grid[row][col] = null;
            }
        }
        timeStep = 0;

        List<int[]> cells = new ArrayList<int[]>();
        for (int row = 0; row < GRID_SIZE; row++) {
            for (int col = 0; col < GRID_SIZE; col++) {
                cells.add(new int[]{row, col});
            }
        }
        Collections.shuffle(cells, random);

        int index = 0;
        for (int i = 0; i < INITIAL_DOODLEBUGS; i++) {
            int[] position = cells.get(index++);
            grid[position[0]][position[1]] =
                    new Doodlebug(position[0], position[1]);
        }
        for (int i = 0; i < INITIAL_ANTS; i++) {
            int[] position = cells.get(index++);
            grid[position[0]][position[1]] =
                    new Ant(position[0], position[1]);
        }
    }

    public boolean isInBounds(int row, int col) {
        return row >= 0 && row < GRID_SIZE && col >= 0 && col < GRID_SIZE;
    }

    public Organism getAt(int row, int col) {
        if (!isInBounds(row, col)) {
            return null;
        }
        return grid[row][col];
    }

    public void setAt(int row, int col, Organism organism) {
        if (!isInBounds(row, col)) {
            throw new IllegalArgumentException("Position is outside the grid.");
        }
        if (organism != null && grid[row][col] != null) {
            throw new IllegalStateException("The selected cell is already occupied.");
        }
        grid[row][col] = organism;
        if (organism != null) {
            organism.setPosition(row, col);
        }
    }

    public void moveOrganism(Organism organism, int newRow, int newCol) {
        if (organism == null || !isInBounds(newRow, newCol)) {
            return;
        }
        int oldRow = organism.getRow();
        int oldCol = organism.getCol();
        if (!isInBounds(oldRow, oldCol)
                || grid[oldRow][oldCol] != organism
                || grid[newRow][newCol] != null) {
            return;
        }
        grid[oldRow][oldCol] = null;
        grid[newRow][newCol] = organism;
        organism.setPosition(newRow, newCol);
    }

    public void eatAndMove(Doodlebug doodlebug, int preyRow, int preyCol) {
        if (doodlebug == null || !isInBounds(preyRow, preyCol)) {
            return;
        }
        int oldRow = doodlebug.getRow();
        int oldCol = doodlebug.getCol();
        if (!isInBounds(oldRow, oldCol)
                || grid[oldRow][oldCol] != doodlebug
                || !(grid[preyRow][preyCol] instanceof Ant)) {
            return;
        }
        grid[oldRow][oldCol] = null;
        grid[preyRow][preyCol] = doodlebug;
        doodlebug.setPosition(preyRow, preyCol);
    }

    public Random getRandom() {
        return random;
    }

    public int getTimeStep() {
        return timeStep;
    }

    public int countDoodlebugs() {
        int count = 0;
        for (int row = 0; row < GRID_SIZE; row++) {
            for (int col = 0; col < GRID_SIZE; col++) {
                if (grid[row][col] instanceof Doodlebug) {
                    count++;
                }
            }
        }
        return count;
    }

    public int countAnts() {
        int count = 0;
        for (int row = 0; row < GRID_SIZE; row++) {
            for (int col = 0; col < GRID_SIZE; col++) {
                if (grid[row][col] instanceof Ant) {
                    count++;
                }
            }
        }
        return count;
    }

    public void step() {
        timeStep++;

        List<Doodlebug> doodlebugs = new ArrayList<Doodlebug>();
        List<Ant> ants = new ArrayList<Ant>();

        for (int row = 0; row < GRID_SIZE; row++) {
            for (int col = 0; col < GRID_SIZE; col++) {
                Organism organism = grid[row][col];
                if (organism != null) {
                    organism.setMoved(false);
                    if (organism instanceof Doodlebug) {
                        doodlebugs.add((Doodlebug) organism);
                    } else if (organism instanceof Ant) {
                        ants.add((Ant) organism);
                    }
                }
            }
        }

        Collections.shuffle(doodlebugs, random);
        Collections.shuffle(ants, random);

        for (Doodlebug doodlebug : doodlebugs) {
            if (!doodlebug.hasMoved()
                    && grid[doodlebug.getRow()][doodlebug.getCol()] == doodlebug) {
                doodlebug.move(this);
            }
        }

        for (Ant ant : ants) {
            if (!ant.hasMoved() && grid[ant.getRow()][ant.getCol()] == ant) {
                ant.move(this);
            }
        }

        List<Organism> livingOrganisms = new ArrayList<Organism>();
        for (int row = 0; row < GRID_SIZE; row++) {
            for (int col = 0; col < GRID_SIZE; col++) {
                if (grid[row][col] != null) {
                    livingOrganisms.add(grid[row][col]);
                }
            }
        }

        for (Organism organism : livingOrganisms) {
            if (grid[organism.getRow()][organism.getCol()] == organism) {
                organism.incrementAge();
                if (organism instanceof Doodlebug && organism.isStarving()) {
                    grid[organism.getRow()][organism.getCol()] = null;
                } else {
                    organism.breed(this);
                }
            }
        }
    }
}
