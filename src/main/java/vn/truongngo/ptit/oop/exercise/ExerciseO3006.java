package vn.truongngo.ptit.oop.exercise;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class ExerciseO3006 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<Employee> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = sc.nextLine();
            String gender = sc.nextLine();
            String dob = sc.nextLine();
            String address = sc.nextLine();
            String tax = sc.nextLine();
            String signed = sc.nextLine();
            list.add(new Employee(name, gender, dob, address, tax, signed));
        }

        Collections.sort(list);

        for (Employee e : list) {
            System.out.println(e);
        }
    }

    static class Employee implements Comparable<Employee> {
        private static int count = 1;

        private String id;
        private String name;
        private String gender;
        private String dob;
        private String address;
        private String taxCode;
        private String signDate;

        public Employee(String name, String gender, String dob, String address, String taxCode, String signDate) {
            this.id = String.format("%05d", count++);
            this.name = name;
            this.gender = gender;
            this.dob = dob;
            this.address = address;
            this.taxCode = taxCode;
            this.signDate = signDate;
        }

        public LocalDate getDobAsDate() {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            return LocalDate.parse(this.dob, fmt);
        }

        @Override
        public int compareTo(Employee other) {
            return this.getDobAsDate().compareTo(other.getDobAsDate()); // già hơn => nhỏ hơn
        }

        @Override
        public String toString() {
            return id + " " + name + " " + gender + " " + dob + " " + address + " " + taxCode + " " + signDate;
        }
    }
}
