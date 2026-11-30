public class ConnectFour {
    public static void main(String[] args) {
        // setting up the board
        String[][] board = new String[6][7];
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 7; c++) {
                board[r][c] = ".";
            }
        }

        // initial print of board
        IO.println("Welcome to Connect Four!");
        IO.println("1 2 3 4 5 6 7");
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 6; c++) {
                IO.print(board[r][c] + " ");
            }
            IO.println(board[r][6]);
        }

        // setting up two-player turn state
        boolean playerOne = true;
        boolean playerTwo = false;
        boolean changed = false;
        String piece = "";
        String outputOne = "Player 1 (X)";
        String outputTwo = "Player 2 (O)";
        int input = 0;

        // prompting current player and dropping piece
        changed = false;
        while (!changed) {
            if (playerOne == true) {
                input = Integer.parseInt(IO.readln(outputOne + " - Choose a column:\n"));
                piece = "X";
            }
            if (playerTwo == true) {
                input = Integer.parseInt(IO.readln(outputTwo + " - Choose a column:\n"));
                piece = "O";
            }

            // dropping piece into lowest available row and toggling turn
            if (input > 0 && input < 8) {
                for (int i = 5; i >= 0; i--) {
                    if (board[i][input - 1].equals(".")) {
                        board[i][input - 1] = piece;
                        changed = true;
                        if (playerOne) {
                            playerOne = false;
                            playerTwo = true;
                            break;
                        } else if (playerTwo) {
                            playerOne = true;
                            playerTwo = false;
                            break;
                        }
                    }
                }
            }

            // reprompt the current player without toggling turns
            if (!changed) {
                IO.println("Invalid Column");
                continue;
            }
        }
    }
}