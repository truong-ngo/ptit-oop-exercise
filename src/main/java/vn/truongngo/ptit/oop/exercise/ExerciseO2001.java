package vn.truongngo.ptit.oop.exercise;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ExerciseO2001 {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("DATA.in"));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Không thể đọc file: Data.in");
        }
    }
}
