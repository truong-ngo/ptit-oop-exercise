package vn.truongngo.ptit.oop.exercise;

import java.util.*;

public class ExerciseO3003 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        List<Student> list = new ArrayList<>();
        Set<String> ids = new HashSet<>();

        for (int i = 0; i < n; i++) {
            String id;
            do {
                id = sc.nextLine();
            } while (ids.contains(id));
            ids.add(id);

            String name = sc.nextLine();
            String gender = sc.nextLine();
            String className = sc.nextLine();
            String email = sc.nextLine();
            String phone = sc.nextLine();

            Student st = new Student(id, name, gender, className, email, phone);
            list.add(st);
        }

        for (Student st : list) {
            System.out.println(st);
        }
    }

    static class Student {
        private String id;
        private String name;
        private String gender;
        private String className;
        private String email;
        private String phone;

        public Student(String id, String name, String gender, String className, String email, String phone) {
            this.id = id;
            this.name = name;
            this.gender = gender;
            this.className = className;
            this.email = email;
            this.phone = phone;
        }

        @Override
        public String toString() {
            return id + ", " + name + ", " + gender + ", " + className + ", " + email + ", " + phone;
        }
    }
}
