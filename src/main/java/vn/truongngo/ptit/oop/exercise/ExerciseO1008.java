package vn.truongngo.ptit.oop.exercise;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ExerciseO1008 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        Set<Character> uniqueChars = new HashSet<>();
        for (int i = 0; i < str.length(); i++) {
            uniqueChars.add(str.charAt(i));
        }
        System.out.println(uniqueChars.size());
    }
}
