package game;

import java.util.Random;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Rustam
 */

/**
 * The {@code RubikBoard} class represents the logical model of an n×n
 * Rubik-style sliding board. The board stores integer values for each tile,
 * where each value represents a color index.
 *
 * <p>This class contains no rendering code. It only manages:
 * <ul>
 *     <li>The internal board state</li>
 *     <li>Row and column circular shifts</li>
 *     <li>Random shuffling</li>
 *     <li>Solved-state detection</li>
 * </ul>
 *
 * The visual representation is handled externally (e.g., by {@code BoardPanel}).
 */
public class RubikBoard {

    /** The dimension of the board (n×n). */
    private final int n;

    /** 2D array storing the tile values for the board. Each value is a color index. */
    private final int[][] grid;

    /** Random number generator used for shuffling the board. */
    private final Random rand = new Random();

    /**
     * Constructs a new RubikBoard of size {@code n × n} and initializes it
     * into a solved balanced state.
     *
     * @param n the dimension of the square board
     */
    public RubikBoard(int n) {
        this.n = n;
        grid = new int[n][n];
        fillBalanced();
    }

    /**
     * Fills the board with balanced rows of colors. Each row contains identical
     * values, and each row uses a different color index:
     *
     * <pre>
     * Row 0 → 0 0 0 0
     * Row 1 → 1 1 1 1
     * Row 2 → 2 2 2 2
     * ...
     * </pre>
     *
     * This represents the solved state used as the starting point before shuffling.
     */
    private void fillBalanced() {
        int color = 0, count = 0;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                grid[r][c] = color;
                count++;
                if (count == n) {
                    color = (color + 1) % n;
                    count = 0;
                }
            }
        }
    }

    /**
     * Returns a deep copy of the board array. This prevents external classes
     * from modifying the internal board state directly.
     *
     * @return a new 2D array containing the current tile values
     */
    public int[][] getGrid() {
        int[][] copy = new int[n][n];
        for (int r = 0; r < n; r++)
            System.arraycopy(grid[r], 0, copy[r], 0, n);
        return copy;
    }

    /**
     * Performs a circular left shift on the specified row.
     * Example:
     * <pre>
     * A B C D → B C D A
     * </pre>
     *
     * @param row the index of the row to shift
     */
    public void shiftRowLeft(int row) {
        int first = grid[row][0];
        for (int c = 0; c < n - 1; c++)
            grid[row][c] = grid[row][c + 1];
        grid[row][n - 1] = first;
    }

    /**
     * Performs a circular right shift on the specified row.
     * Example:
     * <pre>
     * A B C D → D A B C
     * </pre>
     *
     * @param row the index of the row to shift
     */
    public void shiftRowRight(int row) {
        int last = grid[row][n - 1];
        for (int c = n - 1; c > 0; c--)
            grid[row][c] = grid[row][c - 1];
        grid[row][0] = last;
    }

    /**
     * Performs a circular upward shift on the specified column.
     * Example:
     * <pre>
     * A
     * B    becomes:
     * C    B
     * D →  C
     *      D
     *      A
     * </pre>
     *
     * @param col the index of the column to shift
     */
    public void shiftColUp(int col) {
        int first = grid[0][col];
        for (int r = 0; r < n - 1; r++)
            grid[r][col] = grid[r + 1][col];
        grid[n - 1][col] = first;
    }

    /**
     * Performs a circular downward shift on the specified column.
     * Example:
     * <pre>
     * A       D
     * B       A
     * C  →    B
     * D       C
     * </pre>
     *
     * @param col the index of the column to shift
     */
    public void shiftColDown(int col) {
        int last = grid[n - 1][col];
        for (int r = n - 1; r > 0; r--)
            grid[r][col] = grid[r - 1][col];
        grid[0][col] = last;
    }

    /**
     * Randomly applies a sequence of moves to scramble the board.
     * Possible move types are:
     * <ul>
     *     <li>0 = shiftRowLeft</li>
     *     <li>1 = shiftRowRight</li>
     *     <li>2 = shiftColUp</li>
     *     <li>3 = shiftColDown</li>
     * </ul>
     *
     * @param moves the number of random moves to apply
     */
    public void shuffle(int moves) {
        for (int i = 0; i < moves; i++) {
            int type = rand.nextInt(4);
            int idx = rand.nextInt(n);
            switch (type) {
                case 0 -> shiftRowLeft(idx);
                case 1 -> shiftRowRight(idx);
                case 2 -> shiftColUp(idx);
                case 3 -> shiftColDown(idx);
            }
        }
    }

    /**
     * Checks whether the board is in a solved configuration. The board is considered
     * solved if either:
     * <ul>
     *     <li>every row contains identical values, or</li>
     *     <li>every column contains identical values</li>
     * </ul>
     *
     * @return {@code true} if the board is solved; {@code false} otherwise
     */
    public boolean isSolved() {
        // Check row-uniformity
        boolean rows = true;
        for (int r = 0; r < n; r++) {
            int color = grid[r][0];
            for (int c = 1; c < n; c++)
                if (grid[r][c] != color) rows = false;
        }
        if (rows) return true;

        // Check column-uniformity
        boolean cols = true;
        for (int c = 0; c < n; c++) {
            int color = grid[0][c];
            for (int r = 1; r < n; r++)
                if (grid[r][c] != color) cols = false;
        }
        return cols;
    }
}
