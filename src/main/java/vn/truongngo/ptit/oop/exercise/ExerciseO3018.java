package vn.truongngo.ptit.oop.exercise;

import java.util.*;

public class ExerciseO3018 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<Candidate> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String name = sc.nextLine();
            String theory = sc.nextLine();
            String practice = sc.nextLine();
            list.add(new Candidate(name, theory, practice));
        }
        Collections.sort(list);
        list.forEach(System.out::println);
    }

    static class Candidate implements Comparable<Candidate> {
        private static int counter = 1;
        private String id;
        private String name;
        private double average;
        private String classification;

        public Candidate(String name, String theoryStr, String practiceStr) {
            this.id = String.format("TS%02d", counter++);
            this.name = name;
            double theory = convertScore(theoryStr);
            double practice = convertScore(practiceStr);
            this.average = (theory + practice) / 2;
            this.classification = classify();
        }

        private double convertScore(String s) {
            if (s.contains(".")) {
                return Double.parseDouble(s);
            }

            int value = Integer.parseInt(s);
            if (value >= 0 && value <= 10) {
                return value;
            }

            return value / 10.0;
        }

        private String classify() {
            if (average < 5) return "TRUOT";
            else if (average < 8) return "CAN NHAC";
            else if (average <= 9.5) return "DAT";
            else return "XUAT SAC";
        }

        @Override
        public int compareTo(Candidate other) {
            return Double.compare(other.average, this.average);
        }

        @Override
        public String toString() {
            return String.format("%s %s %.2f %s", id, name, average, classification);
        }
    }
}
