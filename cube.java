import java.util.Scanner;

public class RubiksSolver {
    // وجوه مکعب: 0:U, 1:D, 2:F, 3:B, 4:L, 5:R
    char[][][] cube = new char[6][3][3];

    public static void main(String[] args) {
        RubiksSolver solver = new RubiksSolver();

        System.out.println("--- Rubik's Cube Solver ---");
        solver.inputCubeState(); // دریافت وضعیت فعلی از کاربر

        System.out.println("\nSearching for solution (Max depth: 7)...");
        if (!solver.solve(7, "")) {
            System.out.println("No solution found within 7 moves. Try a simpler scramble.");
        }
    }

    // --- دریافت ورودی از کاربر ---
    public void inputCubeState() {
        Scanner sc = new Scanner(System.in);
        String[] faceNames = {"UP (Top)", "DOWN (Bottom)", "FRONT", "BACK", "LEFT", "RIGHT"};

        for (int i = 0; i < 6; i++) {
            System.out.println("Enter face " + faceNames[i] + " (3x3 grid, use W, Y, G, B, O, R):");
            for (int r = 0; r < 3; r++) {
                String row = sc.next().toUpperCase();
                for (int c = 0; c < 3; c++) {
                    cube[i][r][c] = row.charAt(c);
                }
            }
        }
    }

    // --- منطق حل (Backtracking) ---
    public boolean solve(int depth, String moves) {
        if (isSolved()) {
            System.out.println("SUCCESS! Sequence: " + moves);
            return true;
        }
        if (depth == 0) return false;

        // تست حرکت U
        moveU();
        if (solve(depth - 1, moves + " U")) return true;
        undoMoveU(); // برگشت به عقب

        // تست حرکت R
        moveR();
        if (solve(depth - 1, moves + " R")) return true;
        undoMoveR();

        // تست حرکت F
        moveF();
        if (solve(depth - 1, moves + " F")) return true;
        undoMoveF();

        return false;
    }

    public boolean isSolved() {
        for (int i = 0; i < 6; i++) {
            char color = cube[i][0][0];
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    if (cube[i][r][c] != color) return false;
                }
            }
        }
        return true;
    }

    // --- تعریف حرکات اصلی ---

    public void moveU() {
        rotateFace(0);
        char[] temp = {cube[2][0][0], cube[2][0][1], cube[2][0][2]};
        for (int i = 0; i < 3; i++) {
            cube[2][0][i] = cube[5][0][i];
            cube[5][0][i] = cube[3][0][i];
            cube[3][0][i] = cube[4][0][i];
            cube[4][0][i] = temp[i];
        }
    }

    public void moveR() {
        rotateFace(5);
        char[] temp = {cube[0][0][2], cube[0][1][2], cube[0][2][2]};
        for (int i = 0; i < 3; i++) {
            cube[0][i][2] = cube[2][i][2];
            cube[2][i][2] = cube[1][i][2];
            cube[1][i][2] = cube[3][2-i][0];
            cube[3][2-i][0] = temp[i];
        }
    }

    public void moveF() {
        rotateFace(2);
        char[] temp = {cube[0][2][0], cube[0][2][1], cube[0][2][2]};
        for (int i = 0; i < 3; i++) {
            cube[0][2][i] = cube[4][2-i][2];
            cube[4][2-i][2] = cube[1][0][2-i];
            cube[1][0][2-i] = cube[5][i][0];
            cube[5][i][0] = temp[i];
        }
    }

    // --- توابع بازگشت (Undo) برای خنثی کردن حرکات ---
    private void undoMoveU() { moveU(); moveU(); moveU(); }
    private void undoMoveR() { moveR(); moveR(); moveR(); }
    private void undoMoveF() { moveF(); moveF(); moveF(); }

    private void rotateFace(int f) {
        char[][] temp = new char[3][3];
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                temp[c][2-r] = cube[f][r][c];
        cube[f] = temp;
    }
}
