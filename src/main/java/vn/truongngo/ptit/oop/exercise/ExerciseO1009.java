package vn.truongngo.ptit.oop.exercise;

import java.math.BigInteger;
import java.util.Scanner;

public class ExerciseO1009 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            BigInteger a = sc.nextBigInteger();
            BigInteger b = sc.nextBigInteger();
            String result = a.mod(b).equals(BigInteger.ZERO) || b.mod(a).equals(BigInteger.ZERO) ? "YES" : "NO";
            System.out.println(result);
        }
    }
}
