package vn.truongngo.ptit.oop.exercise;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class ExerciseO2005 {
    public static void main(String[] args) throws Exception {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("SONGUYEN.in"))) {
            @SuppressWarnings("unchecked")
            ArrayList<Integer> numbers = (ArrayList<Integer>) ois.readObject();
            int[] arr = new int[10001];
            for (Integer i : numbers) {
                arr[i]++;
            }
            for (int i = 2; i < 10000; i++) {
                if (arr[i] > 0 && isPrime(i)) {
                    System.out.println(i + " " + arr[i]);
                }
            }
        }
    }

    public static boolean isPrime(int number) {
        if (number == 2) return true;
        if (number % 2 == 0) return false;
        for (int i = 3; i * i <= number; i += 2) {
            if (number % i == 0) return false;
        }
        return true;
    }
}
