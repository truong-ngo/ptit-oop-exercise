package vn.truongngo.ptit.oop.exercise;

import java.util.Scanner;

public class ExerciseO1004 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while (t-- > 0) {
            String n = sc.nextLine().trim();
            if (isBeautiful(n)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }

    public static boolean isBeautiful(String s) {
        int len = s.length();
        for (int i = 0; i < len / 2; i++) {
            if (s.charAt(i) != s.charAt(len - 1 - i)) {
                return false;
            }
        }
        for (char c : s.toCharArray()) {
            if ((c - '0') % 2 != 0) {
                return false;
            }
        }
        return true;
    }
}
