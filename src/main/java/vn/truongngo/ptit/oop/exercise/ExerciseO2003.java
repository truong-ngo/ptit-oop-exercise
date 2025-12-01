package vn.truongngo.ptit.oop.exercise;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

public class ExerciseO2003 {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("DATA.in"));
            String line;
            Map<Integer, Integer> map = new TreeMap<>();
            while ((line = br.readLine()) != null) {
                String[] lines = line.split(" ");
                for (String s : lines) {
                    try {
                        int number = Integer.parseInt(s);
                        map.put(number, map.getOrDefault(number, 0) + 1);
                    } catch (NumberFormatException ignored) {}
                }
            }
            br.close();
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                System.out.println(entry.getKey() + " " + entry.getValue());
            }
        } catch (IOException e) {
            System.out.println("Không thể đọc file: Data.in");
        }
    }
}
