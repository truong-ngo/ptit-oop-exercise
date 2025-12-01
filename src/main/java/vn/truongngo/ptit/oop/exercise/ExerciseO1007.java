package vn.truongngo.ptit.oop.exercise;

import java.util.Scanner;

public class ExerciseO1007 {
    public static boolean isValid(String s) {
        if (s.isEmpty() || s.charAt(0) == '0') return false;
        for (char c : s.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }

    public static String check(String s) {
        if (!isValid(s)) return "INVALID";

        int even = 0, odd = 0;
        for (char c : s.toCharArray()) {
            int digit = c - '0';
            if (digit % 2 == 0)
                even++;
            else
                odd++;
        }

        int len = s.length();
        if (len % 2 == 0 && even > odd) return "YES";
        if (len % 2 == 1 && odd > even) return "YES";
        return "NO";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while (t-- > 0) {
            String s = sc.nextLine().trim();
            System.out.println(check(s));
        }
    }

}
