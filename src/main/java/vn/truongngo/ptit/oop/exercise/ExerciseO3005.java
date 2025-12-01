package vn.truongngo.ptit.oop.exercise;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ExerciseO3005 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        List<Employee> employees = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = sc.nextLine();
            String gender = sc.nextLine();
            String dob = sc.nextLine();
            String address = sc.nextLine();
            String taxCode = sc.nextLine();
            String contractDate = sc.nextLine();

            employees.add(new Employee(name, gender, dob, address, taxCode, contractDate));
        }

        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }

    static class Employee {
        private static int count = 1;

        private String code;
        private String name;
        private String gender;
        private String dob;
        private String address;
        private String taxCode;
        private String contractDate;

        public Employee(String name, String gender, String dob, String address, String taxCode, String contractDate) {
            this.code = String.format("%05d", count++);
            this.name = name;
            this.gender = gender;
            this.dob = dob;
            this.address = address;
            this.taxCode = taxCode;
            this.contractDate = contractDate;
        }

        @Override
        public String toString() {
            return code + " " + name + " " + gender + " " + dob + " " + address + " " + taxCode + " " + contractDate;
        }
    }
}


