/**
 *
 */
public interface ISudokuGrid {

    //void initialiseGrid(int[][] grid);

    int getValue(int row, int col);

    boolean setValue(int row, int col, int value);

    boolean isValid();

    boolean isSolved();

    void clearGrid();

    void displayGrid();

    void markStartingCell();
}
