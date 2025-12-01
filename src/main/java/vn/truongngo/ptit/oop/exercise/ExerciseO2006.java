package vn.truongngo.ptit.oop.exercise;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.*;

public class ExerciseO2006 {
    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0) return false;
        return true;
    }

    public static void main(String[] args) throws Exception {
        ObjectInputStream in1 = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream in2 = new ObjectInputStream(new FileInputStream("DATA2.in"));

        ArrayList<Integer> list1 = (ArrayList<Integer>) in1.readObject();
        ArrayList<Integer> list2 = (ArrayList<Integer>) in2.readObject();

        Map<Integer, Integer> freq1 = new HashMap<>();
        Map<Integer, Integer> freq2 = new HashMap<>();

        for (int x : list1)
            freq1.put(x, freq1.getOrDefault(x, 0) + 1);

        for (int x : list2)
            freq2.put(x, freq2.getOrDefault(x, 0) + 1);

        TreeSet<Integer> commonKeys = new TreeSet<>(freq1.keySet());
        commonKeys.retainAll(freq2.keySet()); // giữ lại các số xuất hiện trong cả 2 file

        for (int x : commonKeys) {
            if (isPrime(x)) {
                System.out.println(x + " " + freq1.get(x) + " " + freq2.get(x));
            }
        }
    }
}
