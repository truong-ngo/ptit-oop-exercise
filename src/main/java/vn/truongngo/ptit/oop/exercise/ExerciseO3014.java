package vn.truongngo.ptit.oop.exercise;

import java.util.*;
import java.util.stream.Collectors;

public class ExerciseO3014 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());
        List<Intern> interns = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            String id = sc.nextLine().trim();
            String name = sc.nextLine().trim();
            String className = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            String company = sc.nextLine().trim();

            interns.add(new Intern(id, name, className, email, company));
        }

        int q = Integer.parseInt(sc.nextLine());
        List<String> queries = new ArrayList<>();
        for (int i = 0; i < q; i++) {
            queries.add(sc.nextLine().trim());
        }

        for (String companyQuery : queries) {
            List<Intern> filtered = interns.stream().filter(intern -> companyQuery.equals(intern.getCompany())).sorted().collect(Collectors.toList());

            for (Intern intern : filtered) {
                System.out.println(intern);
            }
        }
    }

    static class Intern implements Comparable<Intern> {
        private static int counter = 1;
        private int order;
        private String id;
        private String name;
        private String className;
        private String email;
        private String company;

        public Intern(String id, String name, String className, String email, String company) {
            this.order = counter++;
            this.id = id;
            this.name = normalizeName(name);
            this.className = className;
            this.email = email;
            this.company = company;
        }

        public String getCompany() {
            return company;
        }

        public String getName() {
            return name;
        }

        @Override
        public int compareTo(Intern other) {
            return this.name.compareTo(other.name);
        }

        @Override
        public String toString() {
            return order + " " + id + " " + name + " " + className + " " + email + " " + company;
        }

        private String normalizeName(String name) {
            String[] parts = name.trim().toLowerCase().split("\\s+");
            StringBuilder sb = new StringBuilder();
            for (String part : parts) {
                if (!part.isEmpty()) {
                    sb.append(Character.toUpperCase(part.charAt(0)));
                    sb.append(part.substring(1));
                    sb.append(" ");
                }
            }
            return sb.toString().trim();
        }
    }
}
