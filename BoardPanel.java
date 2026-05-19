package game;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Rustam
 */

/**
 * The BoardPanel class is responsible for rendering the visual representation
 * of the Rubik-style 2D board. It displays:
 * <ul>
 *   <li>A grid of colored cells representing the puzzle state</li>
 *   <li>Directional buttons around the grid (left, right, up, down)</li>
 * </ul>
 *
 * This class contains no puzzle logic. It only updates its visuals based on the
 * state provided by the RubikBoard model.
 */
public class BoardPanel extends JPanel {

    /** Fixed size of each square cell, in pixels. */
    private static final int CELL_SIZE = 60;

    /** The dimension of the board: n × n. */
    private final int n;

    /** 2D array of Swing panels representing each board cell. */
    private final JPanel[][] cells;

    /** Arrays of directional buttons that control row/column shifts. */
    private final JButton[] leftButtons, rightButtons, upButtons, downButtons;

    /**
     * Mapping from integer tile values to on-screen colors. The model provides integers,
     * and the view maps them to Colors using this array.
     */
    private static final Color[] COLORS = {
            Color.RED, Color.GREEN, Color.BLUE, Color.ORANGE,
            Color.MAGENTA, Color.CYAN, Color.YELLOW, Color.PINK
    };

    /**
     * Constructs a new BoardPanel with the specified board size.
     *
     * <p>This panel uses a BorderLayout that arranges directional buttons on
     * all four sides of the grid:</p>
     *
     * <pre>
     *        ▲ ▲ ▲ ▲
     *     ◀  grid  ▶
     *        ▼ ▼ ▼ ▼
     * </pre>
     *
     * @param n the size of the board (n × n)
     */
    public BoardPanel(int n) {
        super(new BorderLayout(4, 4));
        this.n = n;

        cells = new JPanel[n][n];
        leftButtons = new JButton[n];
        rightButtons = new JButton[n];
        upButtons = new JButton[n];
        downButtons = new JButton[n];

        // Create the grid of colored cells
        JPanel gridPanel = new JPanel(new GridLayout(n, n, 2, 2));
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                cells[r][c] = new JPanel();
                cells[r][c].setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
                cells[r][c].setBorder(new LineBorder(Color.DARK_GRAY));
                gridPanel.add(cells[r][c]);
            }
        }

        // Directional button panels
        JPanel left = new JPanel(new GridLayout(n, 1, 2, 2));
        JPanel right = new JPanel(new GridLayout(n, 1, 2, 2));
        JPanel top = new JPanel(new GridLayout(1, n, 2, 2));
        JPanel bottom = new JPanel(new GridLayout(1, n, 2, 2));

        // Create the arrow buttons for each row and column
        for (int i = 0; i < n; i++) {
            leftButtons[i] = new JButton("◀");
            rightButtons[i] = new JButton("▶");
            upButtons[i] = new JButton("▲");
            downButtons[i] = new JButton("▼");

            left.add(leftButtons[i]);
            right.add(rightButtons[i]);
            top.add(upButtons[i]);
            bottom.add(downButtons[i]);
        }

        // Add components to the BorderLayout
        add(top, BorderLayout.NORTH);
        add(left, BorderLayout.WEST);
        add(gridPanel, BorderLayout.CENTER);
        add(right, BorderLayout.EAST);
        add(bottom, BorderLayout.SOUTH);
    }

    /**
     * Updates the colors of all grid cells based on the provided board state.
     *
     * @param grid a 2D integer array from the RubikBoard model representing the new tile colors
     */
    public void refresh(int[][] grid) {
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int idx = grid[r][c] % COLORS.length;
                cells[r][c].setBackground(COLORS[idx]);
            }
        }
        revalidate();
        repaint();
    }

    /**
     * @return the array of left-arrow buttons (one per row)
     */
    public JButton[] getLeftButtons() {
        return leftButtons;
    }

    /**
     * @return the array of right-arrow buttons (one per row)
     */
    public JButton[] getRightButtons() {
        return rightButtons;
    }

    /**
     * @return the array of up-arrow buttons (one per column)
     */
    public JButton[] getUpButtons() {
        return upButtons;
    }

    /**
     * @return the array of down-arrow buttons (one per column)
     */
    public JButton[] getDownButtons() {
        return downButtons;
    }
}
