package vn.truongngo.ptit.oop.exercise;

import java.util.Scanner;

public class ExerciseO3015 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine().trim();
        long basicSalary = Long.parseLong(sc.nextLine().trim());
        int workingDays = Integer.parseInt(sc.nextLine().trim());
        String position = sc.nextLine().trim();

        Employee emp = new Employee(name, basicSalary, workingDays, position);
        System.out.println(emp);
    }


    static class Employee {
        private static int counter = 1;
        private String id;
        private String name;
        private long basicSalary;
        private int workingDays;
        private String position;

        public Employee(String name, long basicSalary, int workingDays, String position) {
            this.id = String.format("NV%02d", counter++);
            this.name = name;
            this.basicSalary = basicSalary;
            this.workingDays = workingDays;
            this.position = position;
        }

        private long getSalary() {
            return basicSalary * workingDays;
        }

        private long getBonus() {
            if (workingDays >= 25) {
                return Math.round(getSalary() * 0.2);
            } else if (workingDays >= 22) {
                return Math.round(getSalary() * 0.1);
            } else {
                return 0;
            }
        }

        private long getAllowance() {
            switch (position) {
                case "GD":
                    return 250000;
                case "PGD":
                    return 200000;
                case "TP":
                    return 180000;
                case "NV":
                    return 150000;
                default:
                    return 0;
            }
        }

        private long getTotalIncome() {
            return getSalary() + getBonus() + getAllowance();
        }

        @Override
        public String toString() {
            return id + " " + name + " " + getSalary() + " " + getBonus() + " " + getAllowance() + " " + getTotalIncome();
        }
    }
}
