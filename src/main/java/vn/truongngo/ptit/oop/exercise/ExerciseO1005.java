package vn.truongngo.ptit.oop.exercise;

import java.math.BigInteger;
import java.util.Scanner;

public class ExerciseO1005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            BigInteger numberX = sc.nextBigInteger();
            BigInteger numberY = sc.nextBigInteger();
            System.out.println(numberX.add(numberY));
        }
    }
}
