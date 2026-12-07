import java.util.Scanner;

public class Algorithms {
    
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    String word = input.nextLine();

    System.out.println("\nPrint out all substrings of " + word + ":\n");
    // iterate through the start indices
    for (int start = 0; start < word.length(); start++) {
        // iterate through the end indices
        for (int end = start + 1; end < word.length() + 1; end++) {
            String newWord = word.substring(start, end);
            System.out.println(newWord);
        }
    }
    
}

}
