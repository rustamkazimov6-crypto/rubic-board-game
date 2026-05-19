package game;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Rustam
 */
public class RubikTester {

    public static void main(String[] args) {
        System.out.println("RUBIK GAME TEST");
        testRubikBoard();
        testBoardPanel();
        testRubikBoardGame();
        System.out.println("================================");
    }

    // ================================
    // TEST RUBIKBOARD (LOGIC)
    // ================================
    private static void testRubikBoard() {
        System.out.println("\n-- Testing RubikBoard Logic --");

        RubikBoard board = new RubikBoard(4);

        // Test initial balanced state
        if (board.isSolved()) pass("Initial state solved");
        else fail("Initial state NOT solved");

        // Test row shift
        board.shiftRowLeft(0);
        if (!board.isSolved()) pass("Row shift breaks solved state");
        else fail("Row shift did NOT break solved state");

        // Reset
        board = new RubikBoard(4);

        // Test column shift
        board.shiftColDown(0);
        if (!board.isSolved()) pass("Column shift breaks solved state");
        else fail("Column shift did NOT break solved state");

        // Test shuffle
        board = new RubikBoard(4);
        int[][] before = board.getGrid();
        board.shuffle(20);
        int[][] after = board.getGrid();
        if (!sameGrid(before, after)) pass("Shuffle changed the board");
        else fail("Shuffle did NOT change the board");
    }

    private static boolean sameGrid(int[][] a, int[][] b) {
        for (int r = 0; r < a.length; r++)
            for (int c = 0; c < a.length; c++)
                if (a[r][c] != b[r][c]) return false;
        return true;
    }

    // ================================
    // TEST BOARDPANEL (UI STRUCTURE)
    // ================================
    private static void testBoardPanel() {
        System.out.println("\n-- Testing BoardPanel UI Component --");

        try {
            BoardPanel panel = new BoardPanel(4);

            if (panel.getLeftButtons().length == 4) pass("Left buttons = 4");
            else fail("Left button count incorrect");

            if (panel.getRightButtons().length == 4) pass("Right buttons = 4");
            else fail("Right button count incorrect");

            if (panel.getUpButtons().length == 4) pass("Up buttons = 4");
            else fail("Up button count incorrect");

            if (panel.getDownButtons().length == 4) pass("Down buttons = 4");
            else fail("Down button count incorrect");

            int[][] testGrid = {
                    {0,1,2,3},
                    {3,2,1,0},
                    {1,1,2,2},
                    {0,0,0,0}
            };
            panel.refresh(testGrid);   // Should not crash

            pass("Refresh() works without error");

        } catch (Exception e) {
            fail("BoardPanel threw exception: " + e.getMessage());
        }
    }

    // ================================
    // TEST GAME WINDOW (MINIMAL)
    // ================================
    private static void testRubikBoardGame() {
        System.out.println("\n-- Testing RubikBoardGame Window --");

        try {
            RubikBoardGame game = new RubikBoardGame();
            pass("RubikBoardGame window created");
            game.dispose();  // close immediately
        } catch (Exception e) {
            fail("RubikBoardGame FAILED to open: " + e.getMessage());
        }
    }

    // ================================
    // PASS/FAIL print helpers
    // ================================
    private static void pass(String msg) {
        System.out.println(" PASS: " + msg);
    }

    private static void fail(String msg) {
        System.out.println(" FAIL: " + msg);
    }
}

