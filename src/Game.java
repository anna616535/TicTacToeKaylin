import java.util.Objects;
import java.util.Scanner;

public class Game {
    //Make game board here so it can be accessed by all methods
    private static String[][] board = new String[3][3];

    static void main() {
        Scanner scan = new Scanner(System.in);
        String player1 = "X";
        String player2 = "O";
        int p1row = 0;
        int p1col = 0;
        int p2row = 0;
        int p2col = 0;
        boolean player1Valid = false;
        boolean player2Valid = false;
        boolean gameOver = false;
        boolean playAgain = false;

//        String open=Game.emptyBoard();
        //     System.out.println(empty);


        //This do-while loops allows for multiple games to be played
        do {
            System.out.println("Tic Tac Toe");
            System.out.println();
            emptyBoard();
//This do-while loop keeps running while the game is still going
//Stops once a winner or tie occurs
            do {
                //Player 1 - loops until valid move made
                do {
                    p1row = InputHelper.getRangedInt(scan, "Player 1 Enter your row 1-3");
                    p1col = InputHelper.getRangedInt(scan, "Player 1 Enter your col 1-3");
                    p1row-=1;
                    p1col-=1;
                    if(isValidMove(p1row, p1col)){
                        board[p1row][p1col] = player1;
                        displayBoard();
                        player1Valid=true;
                    }
                } while (!player1Valid);


                //Player 2 - loops until valid move made
                do {
                    p2row = InputHelper.getRangedInt(scan, "Player 2 Enter your row 1-3");
                    p2col = InputHelper.getRangedInt(scan, "Player 2 Enter your col 1-3");
                    p2row-=1;
                    p2col-=1;
                    if(isValidMove(p2row, p2col)){
                        for (int r = 0; r < p2row; r++) {
                            for (int c = 0; c < p2col; c++) {
                                board[p2row][p2col] = player2;
                            }
                        }
                        displayBoard();
                        player2Valid = true;
                    }
                } while (!player2Valid);

               if(isColWin(player1)){
                   System.out.println("col win player 1");
                   gameOver=true;
               }else if(isRowWin(player1)){
                   System.out.println("row win player 1");
                   gameOver=true;
               }else if(isDiagonalWin(player1)) {
                   System.out.println("dia win player 1");
                   gameOver = true;
               }else if(isColWin(player2)){
                   System.out.println("col win player 2");
                   gameOver=true;
               }else if(isRowWin(player2)){
                   System.out.println("row win player 2");
                   gameOver=true;
               }else if(isDiagonalWin(player2)){
                   gameOver=true;
                   System.out.println("dia win player 2");
               }else if(isTie(player1, player2)){
                   System.out.println("tie");
                   gameOver=true;
               }else{
                   System.out.println("no wins");
                   gameOver=false;
               }
            } while (!gameOver);
            playAgain=InputHelper.getYNConfirm(scan, "Done playing? enter true or false");
        } while (!playAgain);
    }
    //helper methods go here

    private static void emptyBoard() {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                board[r][c] = " - ";
                System.out.print(board[r][c]);
            }
            System.out.println("");
        }
    }
//displayBoard
    private static void displayBoard () {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
             //   board[r][c] = " - ";
                System.out.print(board[r][c] + " ");
            }
            System.out.println("");
        }
    }

   private static boolean isValidMove(int row, int col){
               if (board[row][col].equals("-")){
                   return false;
               }else{
                   return true;
                   //System.out.print(board[r][c] + " ");
               }
    }

    /*private static boolean isWin(String player){

        return;
    }*/

    private static boolean isColWin(String player) {
        int colWin = 0;
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length-1; c++) {
                if (board[r][c].equals(board[r][c + 1])) {
                    colWin++;
                }//System.out.print(board[r][c] + " ");
            }
        }
        if(colWin>=3){
            return false;
        }else{
            return true;
        }
    }

    private static boolean isRowWin(String player){
        int rowWin = 0;
        for (int r = 0; r < board.length-1; r++) {
            for (int c = 0; c < board[r].length; c++) {
                if (board[r][c].equals(board[r+1][c])) {
                    rowWin++;
                }//System.out.print(board[r][c] + " ");
            }
        }
        if(rowWin >=3){
            return false;
        }else{
            return true;
        }
    }
    private static boolean isDiagonalWin(String player){
        int diaWin = 0;
        for (int r = 0; r < board.length-1; r++) {
            for (int c = 0; c < board[r].length - 1; c++) {
                if (board[r][c].equals(board[r + 1][c + 1])) {
                    if (!Objects.equals(board[r + 1][c + 1], "-")){
                        diaWin++;
                    }
                }
            }
        }

        for (int r = 2; r < board.length+1; r--) {
            for (int c = 2; c < board[r].length + 1; c--) {
                if ((board[r][c].equals(board[r - 1][c - 1]))) {
                    if (!Objects.equals(board[r - 1][c - 1], "-")) {
                        diaWin++;
                    }
                }
            }
        }
        if(diaWin >=3){
            return true;
        }else{
            return false;
        }
    }
    private static boolean isTie(String player1, String player2){
        int right=0;
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col].equals("-")){
                    right++;
                }//System.out.print(board[r][c] + " ");
            }
        }
        if (right>=9){
            return true;
        }else{
            return false;
        }
    }

}
