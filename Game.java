import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Game {
    static String[] board;
    static String turn;

    //check winner method that compute the winner
    static String checkWinner(){

        for(int a=0; a<8; a++){
            
            String line = null;

            switch (a) {
                case 0:
                    line = board[0] + board[1] + board[2];
                    break;
            
                case 1:
                    line = board[3] + board[4] + board[5];
                    break;
                case 2:
                    line = board[6] + board[7] + board[8];
                    break;
                
                case 3:
                    line = board[0] + board[3] + board[6];
                    break;

                case 4:
                    line = board[1] + board[4] + board[7];
                    break;
                case 5:
                    line = board[2] + board[5] + board[8];
                    break;

                case 6:
                    line = board[0] + board[4] + board[8];
                    break;
                case 7: 
                    line = board[2] + board[4] + board[6];
                    break;

            }
            //in case of X winns
            if (line.equals("XXX")) {
                return "X";
            }
            else if(line.equals("OOO")){
                return "O";
            }

        }


        for(int i=0; i<9; i++){
            if (Arrays.asList(board).contains(String.valueOf(i+1))) {
                break;
            }else if (i==8) {
                return "Draw";
            }

        }
        System.out.println(turn + "'s: Enter a slot number to place " + turn + " in: ");
        return null;

    }



    //printing board of game
    static void printBoard(){
        System.out.println("|---|---|---|");
        System.out.println("| " + board[0] + " | " + board[1] + " | " + board[2] + " | ");
        System.out.println("|---|---|---|");
        System.out.println("| " + board[3] + " | " + board[4] + " | " + board[5] + " | ");
        System.out.println("|---|---|---|");
        System.out.println("| " + board[6] + " | " + board[7] + " | " + board[8] + " | ");




    }


    //Main method 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        board = new String[9];
        turn = "X";
        String winner = null;

        //filling the value in the borad
        for(int i=0; i<9; i++){
            board[i] = String.valueOf(i+1);
        }

        //printing board 
        System.out.println("Welcome to 3x3 Tic To game");
        printBoard();

        System.out.println("X will Play first. Enter a slot number to place x in");

        //creating a while loop runs utill we match winner
        while (winner == null) {
            //taking input at what number of board he want to print his mark X or O respectively
            int numInput;

            try {
                numInput = sc.nextInt();

                //in case user typed number like that not available in board 
                if (!(numInput > 0 && numInput <=9)) {
                    System.out.println("Invalid input: re-enter the slot number");
                    continue;
                }

                //check if slot is available
                if (board[numInput-1].equals(String.valueOf(numInput))) {
                    board[numInput - 1] = turn;



                      //toggle turn
                turn = turn.equals("X") ? "O" : "X";

                printBoard();

                winner = checkWinner();

                }else{
                    System.out.println("slot it already taken : re-enter slot number:");
                }


            } catch (InputMismatchException e) {
                System.out.println("Invalid input re-enter slot number ");
                sc.nextLine();

            }
        }

        //Final result

        if (winner.equalsIgnoreCase("draw")) {
            System.out.println("Its a draw thenks for playing:");
        }
        else{
            System.out.println("Congratulation: " + winner + "'s have won! Thanks for playing.  ");
        }

        sc.close();
    }
}
