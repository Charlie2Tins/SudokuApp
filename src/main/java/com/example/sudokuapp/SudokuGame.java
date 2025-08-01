import java.util.InputMismatchException;
import java.util.Scanner;

public class SudokuGame {

    private ISudokuGrid grid;
    private SudokuSolver solver;
    private final Scanner scanner;
    private ISudokuGrid currentPuzzle;

    public SudokuGame(ISudokuGrid grid) {
        this.grid = grid;
        this.solver = new SudokuSolver(grid);
        this.scanner = new Scanner(System.in);
        this.currentPuzzle = grid;
    }

    public void start() {
        while (true) {
            int choice = 0;
            boolean validInput = false;

            do {
                System.out.println(
                        """
                        \nWelcome to Sudoku
                        ========================================
                        Choose an option:
                        1. Generate a new 9x9 Sudoku puzzle
                        2. Solve the current Sudoku puzzle
                        3. Play the current Sudoku puzzle (Command Line)
                        4. Reset the current puzzle (Clear all white values)
                        5. Clear the current puzzle (Clear all values)
                        6. Exit
                        ========================================
                        
                        This is the current Sudoku Grid:""");
                grid.displayGrid();
                System.out.println();


                try {
                    choice = scanner.nextInt();
                    validInput = true;
                    if (choice < 1 || choice > 6) {
                        System.out.println("Please choose a valid option between 1 and 6. \n");
                        validInput = false;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a number between 1 and 5. \n");
                    scanner.nextLine(); // Clear the invalid input
                }
            } while (!validInput);

            switch (choice) {
                case 1 -> generateNewPuzzle();
                case 2 -> solveCurrent();
                case 3 -> {
                    while (!grid.isSolved()) {
                        if (!commandLineSudoku()) break;
                    }
                    if (grid.isSolved()) {
                        System.out.println("\nCongratulations! You have solved the Sudoku! \n");
                    }
                }
                case 4 -> resetGrid();
                case 5 -> grid.clearGrid();
                case 6 -> {
                    scanner.close();
                    System.out.println("\nThank you for playing Sudoku! Goodbye!");
                    return; // Exit the game
                }
            }
        }
    }

    private void generateNewPuzzle() {
        boolean validDifficulty = false;
        System.out.println("\nGenerating a new Sudoku Puzzle...");
        SudokuGenerator generator = new SudokuGenerator(grid);
        int difficulty = 0;
        do {
            System.out.println(
                    """
                           Choose a difficulty level:
                           1. Easy
                           2. Medium
                           3. Hard
                           4. Very Hard
                           5. Extreme
                       """);
            try {
                difficulty = scanner.nextInt();
                validDifficulty = true;
                if (difficulty < 1 || difficulty > 5) {
                    System.out.println("Please choose a valid difficulty level.");
                    validDifficulty = false;
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number between 1 and 5.");
                scanner.nextLine();
            }
        } while (!validDifficulty);
        switch (difficulty) {
            case 1 -> generator.generatePuzzle(1);
            case 2 -> generator.generatePuzzle(2);
            case 3 -> generator.generatePuzzle(3);
            case 4 -> generator.generatePuzzle(4);
            case 5 -> generator.generatePuzzle(5);
        }
        System.out.println("\nNew Sudoku Puzzle of difficulty " + difficulty + " generated. ");
        this.currentPuzzle = deepCopy(grid);
        this.solver = new SudokuSolver(this.grid);
    }

    private void solveCurrent() {
        System.out.println("Solving the current Sudoku Puzzle...");
        if (solver.isSolvable() && solver.hasUniqueSolution()) {
            System.out.println("The current grid has been solved. \n");
            resetGrid();
            solver.solve(grid, 1, 1);
        } else if (solver.isSolvable() && !solver.hasUniqueSolution()) {
            System.out.println("This Sudoku puzzle has multiple solutions. " +
                    "The current grid has been solved and shows one possible solution. \n");
            resetGrid();
            solver.solve(grid, 1, 1);
        } else {
            System.out.println("This Sudoku puzzle is not solvable. \n");
        }
    }

    private boolean commandLineSudoku() {
        System.out.println("\nPlaying Command Line Sudoku...");
        System.out.println("Enter 0 for any field to exit the game.");
        try {
            System.out.println("Enter row (1-9): ");
            int row = scanner.nextInt();
            if (row == 0) return false;
            System.out.println("Enter column (1-9): ");
            int col = scanner.nextInt();
            if (col == 0) return false;
            System.out.println("Enter value (1-9): ");
            int value = scanner.nextInt();
            if (value == 0) return false;
            if (grid.setValue(row, col, value)) {
                System.out.println("\nValue set successfully.\n");
            } else {
                System.out.println("Invalid input.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter numbers only.");
            scanner.nextLine(); // Clear the invalid input
        }
        grid.displayGrid();
        return true;
    }

    private void resetGrid() {
        this.grid = deepCopy(currentPuzzle);
        this.grid.markStartingCell();
        this.solver = new SudokuSolver(this.grid);
    }

    private ISudokuGrid deepCopy(ISudokuGrid grid) {
        ISudokuGrid copy = new SudokuGrid();
        for (int row = 1; row <= 9; row++) {
            for (int col = 1; col <= 9; col++) {
                copy.setValue(row, col, grid.getValue(row, col));
            }
        }
        return copy;
    }

}


