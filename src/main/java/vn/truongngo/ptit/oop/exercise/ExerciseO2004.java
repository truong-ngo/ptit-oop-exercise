package vn.truongngo.ptit.oop.exercise;

import java.io.DataInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;
import java.util.TreeMap;

public class ExerciseO2004 {
    public static void main(String[] args) {
        try {
            DataInputStream dis = new DataInputStream(Files.newInputStream(Paths.get("DATA.IN")));
            Map<Integer, Integer> map = new TreeMap<>();
            while (dis.available() > 0) {
                int x = dis.readInt();
                map.put(x, map.getOrDefault(x, 0) + 1);
            }
            dis.close();
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                sb.append(entry.getKey()).append(" ").append(entry.getValue()).append("\n");
            }
            System.out.println(sb);
        } catch (IOException e) {
            System.out.println("Không thể đọc file: Data.in");
        }
    }
}
