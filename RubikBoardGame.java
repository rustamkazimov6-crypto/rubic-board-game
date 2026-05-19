package game;

import javax.swing.*;
import java.awt.*;

/**
 * The {@code RubikBoardGame} class represents the main application window for the
 * 2D Rubik-style board game.
 */
public class RubikBoardGame extends JFrame {

    private JComboBox<String> sizeSelector;
    private JButton newGameButton;
    private JLabel stepsLabel;
    private BoardPanel boardPanel;
    private RubikBoard boardModel;
    private int steps;

    /**
     * Constructs the main game window, initializes the user interface,
     * starts a default 4×4 game, and makes the window visible.
     * Also adds a simple confirmation dialog when closing the window.
     */
    public RubikBoardGame() {
        super("Rubik Board (2D)");

        // Stop automatic closing — we handle it manually
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        // Simple exit confirmation dialog
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                int result = JOptionPane.showConfirmDialog(
                        RubikBoardGame.this,
                        "Do you really want to exit?",
                        "Exit",
                        JOptionPane.YES_NO_OPTION
                );

                if (result == JOptionPane.YES_OPTION) {
                    dispose();
                }
            }
        });

        initUI();
        startNewGame(4);
        setVisible(true);
    }

    private void initUI() {
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Board size:"));

        sizeSelector = new JComboBox<>(new String[]{"2 x 2", "4 x 4", "6 x 6"});
        newGameButton = new JButton("New Game");
        stepsLabel = new JLabel("Steps: 0");

        top.add(sizeSelector);
        top.add(newGameButton);
        top.add(stepsLabel);

        boardPanel = new BoardPanel(4);

        JPanel outer = new JPanel(new BorderLayout(8, 8));
        outer.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        outer.add(top, BorderLayout.NORTH);
        outer.add(boardPanel, BorderLayout.CENTER);

        setContentPane(outer);

        sizeSelector.addActionListener(e -> startNewGame(getSelectedSize()));
        newGameButton.addActionListener(e -> startNewGame(getSelectedSize()));
    }

    private int getSelectedSize() {
        String sel = (String) sizeSelector.getSelectedItem();
        if (sel == null) return 4;
        if (sel.startsWith("2")) return 2;
        if (sel.startsWith("4")) return 4;
        return 6;
    }

    private void startNewGame(int n) {
        steps = 0;
        stepsLabel.setText("Steps: 0");

        boardModel = new RubikBoard(n);
        boardModel.shuffle(20 + n * 10);

        replaceBoardPanel(n);
    }

    private void replaceBoardPanel(int n) {
        if (boardPanel != null) getContentPane().remove(boardPanel);

        boardPanel = new BoardPanel(n);
        getContentPane().add(boardPanel, BorderLayout.CENTER);

        setupButtonActions(n);
        boardPanel.refresh(boardModel.getGrid());

        pack();
        setLocationRelativeTo(null);
    }

    private void setupButtonActions(int n) {
        for (int r = 0; r < n; r++) {
            int row = r;
            boardPanel.getLeftButtons()[r].addActionListener(
                    e -> doMove(() -> boardModel.shiftRowLeft(row))
            );
            boardPanel.getRightButtons()[r].addActionListener(
                    e -> doMove(() -> boardModel.shiftRowRight(row))
            );
        }

        for (int c = 0; c < n; c++) {
            int col = c;
            boardPanel.getUpButtons()[c].addActionListener(
                    e -> doMove(() -> boardModel.shiftColUp(col))
            );
            boardPanel.getDownButtons()[c].addActionListener(
                    e -> doMove(() -> boardModel.shiftColDown(col))
            );
        }
    }

    private void doMove(Runnable move) {
        move.run();
        steps++;
        stepsLabel.setText("Steps: " + steps);

        boardPanel.refresh(boardModel.getGrid());

        if (boardModel.isSolved()) {
            JOptionPane.showMessageDialog(
                    this,
                    "You solved it in " + steps + " steps!",
                    "Victory",
                    JOptionPane.INFORMATION_MESSAGE
            );
            startNewGame(getSelectedSize());
        }
    }
}
