public class SudokuSolver {

    private final ISudokuGrid grid;

    public SudokuSolver(ISudokuGrid grid) {
        this.grid = grid;
    }

    public boolean isSolvable() {
        ISudokuGrid copy = deepCopy(grid);
        return solve(copy,1 ,1);
    }

    public boolean hasUniqueSolution() {
        ISudokuGrid copy = deepCopy(grid);
        return (numOfSolutions(copy, 1, 1, 0) == 1);
    }

    public boolean solve(ISudokuGrid grid, int row, int col) {
        if (row > 9) {
            return grid.isSolved();
        }
        int nextRow = col == 9 ? row + 1 : row;
        int nextCol = col == 9 ? 1 : col + 1;
        if (grid.getValue(row, col) != 0) {
            return solve(grid, nextRow, nextCol);
        }
        for (int val = 1; val <= 9; val++) {
            if (grid.setValue(row, col, val) && grid.isValid()) {
                if (solve(grid, nextRow, nextCol)) {
                    return true;
                }
            }
            grid.setValue(row, col, 0);
        }
        return false;
    }

    private ISudokuGrid deepCopy(ISudokuGrid grid) {
        ISudokuGrid copy = new SudokuGrid();
        for (int row = 1; row <= 9; row++) {
            for (int col = 1; col <= 9; col++) {
                int value = grid.getValue(row, col);
                copy.setValue(row, col, value);
            }
        }
        return copy;
    }

    private int numOfSolutions(ISudokuGrid grid, int row, int col, int count) {
        if (row > 9) {
            return grid.isSolved() ? count + 1 : count;
        }
        int nextRow = col == 9 ? row + 1 : row;
        int nextCol = col == 9 ? 1 : col + 1;
        if (grid.getValue(row, col) != 0) {
            return numOfSolutions(grid, nextRow, nextCol, count);
        }
        for (int num = 1; num <= 9; num++) {
            if (grid.setValue(row, col, num) && grid.isValid()) {
                count = numOfSolutions(grid, nextRow, nextCol, count);
            }
            grid.setValue(row, col, 0);
        }
        return count;
    }
}
