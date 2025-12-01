package vn.truongngo.ptit.oop.exercise;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class ExerciseO1003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        Set<Integer> setA = new TreeSet<>();
        Set<Integer> setB = new HashSet<>();

        for (int i = 0; i < n; i++) {
            setA.add(sc.nextInt());
        }

        for (int i = 0; i < m; i++) {
            setB.add(sc.nextInt());
        }

        setA.retainAll(setB);

        for (int x : setA) {
            System.out.print(x + " ");
        }
    }

}
