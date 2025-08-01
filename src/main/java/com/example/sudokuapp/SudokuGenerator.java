import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class SudokuGenerator {

    private final ISudokuGrid grid;
    private final Random random;

    public SudokuGenerator(ISudokuGrid grid) {
        this.grid = grid;
        this.random = new Random();
    }

    public void generatePuzzle(int difficulty) {
        grid.clearGrid();
        generateFullGrid(1, 1);
        removeNumbers(difficulty);
        grid.markStartingCell();
    }

    private boolean generateFullGrid(int row, int col) {
        if (row > 9) {
            return true;
        }
        int nextRow = col == 9 ? row + 1 : row;
        int nextCol = col == 9 ? 1 : col + 1;

        ArrayList<Integer> values = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            values.add(i);
        }
        Collections.shuffle(values, random);

        for (int numbers : values) {
            if (grid.setValue(row, col, numbers) && grid.isValid()) {
                if (generateFullGrid(nextRow, nextCol)) {
                    return true;
                }
            }
            grid.setValue(row, col, 0);
        }
        return false;
    }

    private void removeNumbers(int difficulty) {
        int cellsToRemove;
        switch (difficulty) {
            case 1: // Easy
                cellsToRemove = 19;
                break;
            case 2: // Medium
                cellsToRemove = 28;
                break;
            case 3: // Hard
                cellsToRemove = 40;
                break;
            case 4: // Very Hard
                cellsToRemove = 50;
                break;
            case 5: // Extreme
                cellsToRemove = 63;
                break;
            default: // Default is set to Easy
                cellsToRemove = 19;
                break;
        }

        ArrayList<int[]> cells = new ArrayList<>();
        for (int row = 1; row <= 9; row++) {
            for (int col = 1; col <= 9; col++) {
                cells.add(new int[]{row, col});
            }
        }
        Collections.shuffle(cells, random);

        int numberOfRemoved = 0;
        for (int[] cell : cells) {
            if (numberOfRemoved >= cellsToRemove) break;
            int row = cell[0];
            int col = cell[1];
            int backupValue = grid.getValue(row, col);
            grid.setValue(row, col, 0);
            SudokuSolver solver = new SudokuSolver(grid);
            if (solver.hasUniqueSolution()) {
                numberOfRemoved++;
            } else {
                grid.setValue(row, col, backupValue); // Restore if there is no unique solution
            }
        }
    }
}
