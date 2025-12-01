package vn.truongngo.ptit.oop.exercise;

import java.util.*;

public class ExerciseO3011 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        while (scanner.hasNextLine()) {
            String id = scanner.nextLine().trim();
            String name = scanner.nextLine().trim();
            String className = scanner.nextLine().trim();
            String email = scanner.nextLine().trim();
            students.add(new Student(id, name, className, email));
        }

        Collections.sort(students);

        for (Student student : students) {
            System.out.println(student);
        }
    }

    static class Student implements Comparable<Student> {
        private String id;
        private String name;
        private String className;
        private String email;

        public Student(String id, String name, String className, String email) {
            this.id = id;
            this.name = name;
            this.className = className;
            this.email = email;
        }

        public String getId() {
            return id;
        }

        @Override
        public int compareTo(Student other) {
            return this.id.compareTo(other.id); // Sắp xếp theo mã sinh viên tăng dần
        }

        @Override
        public String toString() {
            return String.format("%s %s %s %s", id, name, className, email);
        }
    }
}
