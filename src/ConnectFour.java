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

        // getting player 1 name and piece
        String nameOne = IO.readln("Enter Player 1 name:\n").trim();
        if (nameOne.equals("")) {
            nameOne = "Player 1";
        }
        String pieceOne = IO.readln("Enter " + nameOne + "'s piece character:\n").trim();
        if (pieceOne.equals("") || pieceOne.equals(".")) {
            pieceOne = "X";
        }
        pieceOne = pieceOne.substring(0, 1);

        // getting player 2 name and piece
        String nameTwo = IO.readln("Enter Player 2 name:\n").trim();
        if (nameTwo.equals("")) {
            nameTwo = "Player 2";
        }
        String pieceTwo = IO.readln("Enter " + nameTwo + "'s piece character:\n").trim();
        if (pieceTwo.equals("") || pieceTwo.equals(".") || pieceTwo.substring(0, 1).equals(pieceOne)) {
            if (pieceOne.equals("O")) {
                pieceTwo = "X";
            } else {
                pieceTwo = "O";
            }
        } else {
            pieceTwo = pieceTwo.substring(0, 1);
        }

        // setting up two-player turn and game state
        boolean playerOne = true;
        boolean playerTwo = false;
        boolean changed = false;
        boolean won = false;
        boolean draw = false;
        String piece = "";
        String currentPlayer = "";
        String outputOne = nameOne + " (" + pieceOne + ")";
        String outputTwo = nameTwo + " (" + pieceTwo + ")";
        int input = 0;
        int count = 0;

        // main two-player game loop
        do {
            // setting active player label and piece before math challenge
            if (playerOne == true) {
                currentPlayer = outputOne;
                piece = pieceOne;
            }
            if (playerTwo == true) {
                currentPlayer = outputTwo;
                piece = pieceTwo;
            }

            // generating random numbers between 1 and 500 with Math.random()
            int num1 = (int) (Math.random() * 500) + 1;
            int num2 = (int) (Math.random() * 500) + 1;
            int answer = num1 + num2;
            int userAnswer = Integer.parseInt(
                    IO.readln(currentPlayer + " - Solve to take your turn: " + num1 + " + " + num2 + " =\n")
            );

            // skipping turn and alternating to other player if answer is wrong
            if (userAnswer != answer) {
                IO.println("Incorrect! Answer was " + answer + ". Turn skipped.");
                if (playerOne) {
                    playerOne = false;
                    playerTwo = true;
                } else if (playerTwo) {
                    playerOne = true;
                    playerTwo = false;
                }

                // printing board after skipped turn
                IO.println("1 2 3 4 5 6 7");
                for (int r = 0; r < 6; r++) {
                    for (int c = 0; c < 6; c++) {
                        IO.print(board[r][c] + " ");
                    }
                    IO.println(board[r][6]);
                }
                continue;
            }

            IO.println("Correct!");

            // prompting current player and dropping piece
            changed = false;
            while (!changed) {
                if (playerOne == true) {
                    input = Integer.parseInt(IO.readln(outputOne + " - Choose a column:\n"));
                }
                if (playerTwo == true) {
                    input = Integer.parseInt(IO.readln(outputTwo + " - Choose a column:\n"));
                }

                // dropping piece into lowest available row and alternating turn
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

            // checking for vertical winner
            for (int c = 0; c < 7; c++) {
                for (int r = 0; r < 3; r++) {
                    if (board[r][c].equals(piece) &&
                            board[r + 1][c].equals(piece) &&
                            board[r + 2][c].equals(piece) &&
                            board[r + 3][c].equals(piece)) {
                        won = true;
                    }
                }
            }

            // checking for horizontal winner
            for (int r = 0; r < 6; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c].equals(piece) &&
                            board[r][c + 1].equals(piece) &&
                            board[r][c + 2].equals(piece) &&
                            board[r][c + 3].equals(piece)) {
                        won = true;
                    }
                }
            }

            // check for diagonal winner (right to left)
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c].equals(piece) &&
                            board[r + 1][c + 1].equals(piece) &&
                            board[r + 2][c + 2].equals(piece) &&
                            board[r + 3][c + 3].equals(piece)) {
                        won = true;
                    }
                }
            }

            // check for diagonal winner (left to right)
            for (int r = 0; r < 3; r++) {
                for (int c = 6; c > 2; c--) {
                    if (board[r][c].equals(piece) &&
                            board[r + 1][c - 1].equals(piece) &&
                            board[r + 2][c - 2].equals(piece) &&
                            board[r + 3][c - 3].equals(piece)) {
                        won = true;
                    }
                }
            }

            // printing updated board after move
            IO.println("1 2 3 4 5 6 7");
            for (int r = 0; r < 6; r++) {
                for (int c = 0; c < 6; c++) {
                    IO.print(board[r][c] + " ");
                }
                IO.println(board[r][6]);
            }

            // announcing winner if someone got four in a row
            if (won == true && piece.equals(pieceOne)) {
                IO.println(nameOne + " Wins!");
                break;
            }
            if (won == true && piece.equals(pieceTwo)) {
                IO.println(nameTwo + " Wins!");
                break;
            }

            // checking for a draw and ending game if board is full
            count = 0;
            for (int r = 0; r < 6; r++) {
                for (int c = 0; c < 7; c++) {
                    if (!board[r][c].equals(".")) {
                        count++;
                    }
                }
            }
            if (count == 42) {
                draw = true;
                IO.println("Game Ends in a Draw!");
                break;
            }
        } while (won == false && draw == false);
    }
}