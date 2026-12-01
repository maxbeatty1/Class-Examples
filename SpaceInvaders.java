import java.lang.Math;
import java.util.Scanner;

public class SpaceInvaders {

    
    public static void main(String[] args) {
        String[][] gameBoard = new String[12][12];

        // create top border
        for (int col = 0; col < 12; col++) {
            gameBoard[0][col] = "--";
        }

        // add left border 
        for (int row = 0; row < 11; row++) {
            gameBoard[row][0] = "|";
        }

        // add right border 
        for (int row = 0; row < 11; row++) {
            gameBoard[row][11] = "|";
        }

        // add base of game board for the spaceship
        for (int col = 0; col < 12; col++) {
            gameBoard[11][col] = "  ";
        }

        // fill game board with spaces
        for (int row = 1; row <= 10; row++) {
            for (int col = 1; col < 11; col++) {
                gameBoard[row][col] = "  ";
            }
        }

        // place the space ship
        int spaceShipLocation = 6;
        gameBoard[11][spaceShipLocation] = "/\\";

        // place the aliens
        for (int row = 1; row <= 8; row++) {
            gameBoard[row][(int) ((Math.random() * 10) + 1)] = ":(";
        }

        printGameBoard(gameBoard);
        Scanner input = new Scanner(System.in);

        while (!checkGameOver(gameBoard)) {
            printGameBoard(gameBoard);

            String command = input.nextLine();

            // if it's "r" then we move right
            if (command.equals("r") && spaceShipLocation < 10) {
                spaceShipLocation++;
                gameBoard[11][spaceShipLocation-1] = "  ";
                gameBoard[11][spaceShipLocation] = "/\\";
            }

            // if command is "l" then we move left
            if (command.equals("l") && spaceShipLocation >= 2) {
                spaceShipLocation--;
                gameBoard[11][spaceShipLocation+1] = "  ";
                gameBoard[11][spaceShipLocation] = "/\\";
            }

            // if command is "s" then we check the column
            // and the alien we find, we kill
            if (command.equals("s") || command.equals(" ")) {
                // iterate through each row at column spaceship location
                // and if there is an alien, replace with " " and break
                for (int row = 10; row > 0; row--) {
                    if (gameBoard[row][spaceShipLocation].equals(":(")) {
                        gameBoard[row][spaceShipLocation] = "  ";
                        break;
                    }
                }
            }

        }

        System.out.println("Game over! You win!");
    }

    public static void printGameBoard(String[][] gameBoard) {
        for (int row = 0; row < 12; row++) {
            for (int col = 0; col < 12; col++) {
                System.out.print(gameBoard[row][col]);
            }
            System.out.println("");
        }
    }
    
    public static boolean checkGameOver(String[][] gameBoard) {
        for (int row = 1; row <= 8; row++) {
            for (int col = 1; col <= 10; col++) {
                if (gameBoard[row][col].equals(":(")) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
    
}