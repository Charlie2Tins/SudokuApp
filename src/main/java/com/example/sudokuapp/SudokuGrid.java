public class SudokuGrid implements ISudokuGrid {

    public static final int GRID_SIZE = 9;
    private int[][] grid;
    public boolean[][] isStartingCell = new boolean[GRID_SIZE][GRID_SIZE];

    public SudokuGrid() {
        this.grid = new int[GRID_SIZE][GRID_SIZE];
    }

    @Override
    public int getValue(int row, int col) {
        validateIndices(row, col);
        return grid[row - 1][col - 1];
    }

    @Override
    public boolean setValue(int row, int col, int value) {
        validateIndices(row, col);
        if (value < 0 || value > 9) {
            System.out.println("Value can only be between 1 and 9 inclusive");
            return false;
        }
        if (isStartingCell[row - 1][col - 1]) { // When playing command line sudoku, starting cells are immutable
            System.out.println("You cannot change the value of a starting cell.");
            return false;
        } else {
            grid[row - 1][col - 1] = value;
        }
        return true;
    }

    @Override
    public void clearGrid() {
        grid = new int[GRID_SIZE][GRID_SIZE];
        isStartingCell = new boolean[GRID_SIZE][GRID_SIZE];
    }

    public void markStartingCell() {
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                isStartingCell[i][j] = grid[i][j] != 0;
            }
        }
    }

    @Override
    public void displayGrid() {
        String BLUE = "\u001B[34m"; // ANSI escape code for blue
        String RESET = "\u001B[0m"; // ANSI escape code to reset color
        for (int i = 0; i < GRID_SIZE; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println(BLUE + " ------+------+------" + RESET); // Add BLUE horizontal lines every 3 rows
            }
            for (int j = 0; j < GRID_SIZE; j++) {
                if (j % 3 == 0 && j != 0) {
                    System.out.print(BLUE + "| " + RESET); // Add BLUE vertical lines every 3 columns
                }
                int cell = grid[i][j];
                if (cell == 0) {
                    System.out.print(". ");
                } else if (isStartingCell[i][j]) {
                    System.out.print(BLUE + cell + RESET + " ");
                } else {
                    System.out.print(cell + " ");
                }
            }
            System.out.println();
        }
    }

    @Override
    public boolean isSolved() {
        if (hasEmpty()) {
            return false;
        }
        return isValid();
    }

    // possible to just add to usage cases??
    private void validateIndices(int row, int col) {
        if (row <= 0 || row > 9 || col <= 0 || col > 9) {
            throw new IndexOutOfBoundsException();
        }
    }

    private boolean isRowValid(int row) {
        boolean[] seen = new boolean[GRID_SIZE + 1];
        for (int col = 0; col < GRID_SIZE; col++) {
            int value = grid[row - 1][col];
            if (value != 0) {
                if (seen[value]) {
                    return false; // Duplicate is found
                } else {
                    seen[value] = true; // Mark this number as seen in the column
                }
            }
        }
        return true;
    }

    private boolean isColumnValid(int col) {
        boolean[] seen = new boolean[GRID_SIZE + 1];
        for (int row = 0; row < GRID_SIZE; row++) {
            int value = grid[row][col - 1];
            if (value != 0) {
                if (seen[value]) {
                    return false;
                } else {
                    seen[value] = true;
                }
            }
        }
        return true;
    }

    private boolean isBoxValid(int row, int col) {
        boolean[] seen = new boolean[GRID_SIZE + 1];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int value = grid[row + i - 1][col + j - 1];
                if (value != 0) {
                    if (seen[value]) {
                        return false;
                    } else {
                        seen[value] = true;
                    }
                }
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (int i = 0; i < GRID_SIZE; i += 3) {
            for (int j = 0; j < GRID_SIZE; j += 3) {
                if (!isBoxValid(i + 1, j + 1)) {
                    return false;
                }
            }
        }

        for (int i = 1; i <= GRID_SIZE; i++) {
            if (!isRowValid(i) || !isColumnValid(i)) {
                return false;
            }
        }
        return true;
    }

    private boolean hasEmpty() {
        for (int[] row : grid) {
            for (int value : row) {
                if (value == 0) {
                    return true;
                }
            }
        }
        return false;
    }


}