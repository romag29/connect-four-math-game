public class ConnectFour {
    public static void  main(String[] args) {
        //setting up the board
        String[][] board = new String[6][7];
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 7; c++) {
                board[r][c] = ".";
            }
        }
        //initial print of the board with welcome message
        IO.println("Welcome to Connect Four!");
        IO.println("1 2 3 4 5 6 7");
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 6; c++) {
                IO.print(board[r][c] + " ");
            }
            IO.println(board[r][6]);
        }
    }
}