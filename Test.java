import java.lang.Math;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        int trees = reader.nextInt();

        System.out.println("We need " + trees + " trees");
        farm(trees);
        reader.close();
    }

    public static void farm(int trees) {
        for (int i = 1; i <= 3; i++) {
            for (int j = 0; j < trees; j++) {
                if (i == 1) {
                    System.out.print("   **   ");
                } else if (i == 2) {
                    System.out.print("  ****  ");
                } else if (i == 3) {
                    System.out.print(" ****** ");
                }
            }
            System.out.println();
        }
    }




    public static void printInRows() {
        for (int i = 0; i < 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (j == 5) {
                    System.out.print((i * 10) + j + "\n");
                } else { 
                    System.out.print((i * 10) + j + " ");
                }
            }
            
        }
    }

    




}