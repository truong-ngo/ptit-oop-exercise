package vn.truongngo.ptit.oop.exercise;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ExerciseO1002 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String regex = "\\s+"; // Regular expression to match one or more whitespace characters
        int t = scanner.nextInt();
        scanner.nextLine();
        while (t-- > 0) {
            String s = scanner.nextLine();
            String replaced = s
                    .replace('\u00A0', ' ')
                    .replaceAll(regex, " ").trim();

            String[] words = replaced.split(regex); // Split by whitespace
            String result = Arrays.stream(words)
                    .map(str -> str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase())
                    .collect(Collectors.joining(" ")); // Capitalize first letter of each word and join them with a space
            System.out.println(result); // Print the result
        }
    }
}
