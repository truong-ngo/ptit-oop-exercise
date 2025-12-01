package vn.truongngo.ptit.oop.exercise;

import java.util.Comparator;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class ExerciseO1011 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            Set<Integer> odds = new TreeSet<>();
            Set<Integer> evens = new TreeSet<>();
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                if (arr[i] % 2 == 0) {
                    evens.add(arr[i]);
                } else {
                    odds.add(arr[i]);
                }
            }
            System.out.println(String.join(" ", evens.stream().map(String::valueOf).toArray(String[]::new)));
            System.out.println(String.join(" ", odds.stream().sorted(Comparator.reverseOrder()).map(String::valueOf).toArray(String[]::new)));
        }
    }
}
