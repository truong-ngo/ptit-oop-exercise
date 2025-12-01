package vn.truongngo.ptit.oop.exercise;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExerciseO2002 {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("DATA.in"));
            String line;
            long sum = 0;
            while ((line = br.readLine()) != null) {
                String[] lines = line.split(" ");
                for (String s : lines) {
                    try {
                        int number = Integer.parseInt(s);
                        sum += number;
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
            br.close();
            System.out.println(sum);
        } catch (IOException e) {
            System.out.println("Không thể đọc file: Data.in");
        }
    }
}
