public class Checkers {
    public static void main(String[] args) {
        checkersBoard(8, 8);
        //checkersBoard(4,2);
    }

    public static void checkersBoard(int rows, int cols) {
        String[][] board = new String[rows+2][cols+2];

        // create the upper border
        for (int i = 0; i < board[0].length; i++) {
            board[0][i] = " -";
        }

        // fill board with spaces ("   ")
        for (int row = 1; row < board.length-1; row++){
            for (int col = 1; col < board[row].length; col++) {
                board[row][col] = "   ";
            }
        }

        // create left wall
        for (int row = 1; row < board.length-1; row++) {
            board[row][0] = "| ";
        }

        // create right wall
        for (int row = 1; row < board.length-1; row++) {
            board[row][cols-1] = " |";
        }

        // create bottom row
        for (int col = 0; col < cols + 2; col++) {
            board[rows+1][col] = " -";
        }

        // add Os
        for (int row = 1; row < 3; row++) {
            for (int col = 1; col <= cols; col++) {
                board[row][col] = "O ";
            }
        }

        // add Xs
        for (int row = rows+1; row > rows-3; row--) {
            for (int col = 1; col <= cols; col++) {
                board[row][col] = "X ";
            }
        }

        // if rows is greater than 4(board.length > 6), 
        // than fill rows between
        // [3] and [rows-3]
        if (board.length > 6) {
            for (int row = 3; row < rows-3; row++) {
                for (int col = 1; col < cols-2; col++) {
                    board[row][col] = "  ";
                }
            } 
        }

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                System.out.print(board[row][col]);
            }
            System.out.println();
        }
    }
}
