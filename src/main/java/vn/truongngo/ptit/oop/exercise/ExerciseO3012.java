package vn.truongngo.ptit.oop.exercise;

import java.util.*;

public class ExerciseO3012 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        List<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String id = scanner.nextLine().trim();
            String name = scanner.nextLine().trim();
            String className = scanner.nextLine().trim();
            double s1 = Double.parseDouble(scanner.nextLine().trim());
            double s2 = Double.parseDouble(scanner.nextLine().trim());
            double s3 = Double.parseDouble(scanner.nextLine().trim());
            students.add(new Student(id, name, className, s1, s2, s3));
        }

        Collections.sort(students);

        int index = 1;
        for (Student student : students) {
            System.out.println(index + " " + student);
            index++;
        }
    }

    static class Student implements Comparable<Student> {
        private String id;
        private String name;
        private String className;
        private double score1, score2, score3;

        public Student(String id, String name, String className, double score1, double score2, double score3) {
            this.id = id;
            this.name = name;
            this.className = className;
            this.score1 = score1;
            this.score2 = score2;
            this.score3 = score3;
        }

        public String getId() {
            return id;
        }

        @Override
        public int compareTo(Student other) {
            return this.id.compareTo(other.id);
        }

        @Override
        public String toString() {
            return String.format("%s %s %s %.1f %.1f %.1f", id, name, className, score1, score2, score3);
        }
    }
}
