import java.lang.Math;

public class Test {
    public static void main(String[] args) {
        printInRows();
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