package DSA;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Concat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input string
        System.out.print("Enter a string: ");
        String S = input.nextLine();

        // Convert to lowercase (optional, to make case-insensitive)
        S = S.toLowerCase();

        // HashMap to store character and count
        Map<Character, Integer> count = new HashMap<>();

        // Loop through characters
        for (char c : S.toCharArray()) {
            if (c != ' ') { // Skip spaces
                count.put(c, count.getOrDefault(c, 0) + 1);
            }
        }

        // Print character frequencies
        System.out.println("\nCharacter Frequencies:");
        for (Map.Entry<Character, Integer> entry : count.entrySet()) {
            System.out.println("'" + entry.getKey() + "' : " + entry.getValue());
        }
    }
}
