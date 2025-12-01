package vn.truongngo.ptit.oop.exercise;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ExerciseO3020 {

    static class Employee {
        private String id;
        private String name;
        private int dailySalary;
        private int workingDays;
        private String position;

        public Employee(int index, String name, int dailySalary, int workingDays, String position) {
            this.id = String.format("NV%02d", index);
            this.name = name;
            this.dailySalary = dailySalary;
            this.workingDays = workingDays;
            this.position = position;
        }

        public int getMonthlySalary() {
            return dailySalary * workingDays;
        }

        public int getBonus() {
            int base = getMonthlySalary();
            if (workingDays >= 25) return base * 20 / 100;
            else if (workingDays >= 22) return base * 10 / 100;
            else return 0;
        }

        public int getAllowance() {
            switch (position) {
                case "GD":
                    return 250000;
                case "PGD":
                    return 200000;
                case "TP":
                    return 180000;
                default:
                    return 150000;
            }
        }

        public int getTotalIncome() {
            return getMonthlySalary() + getBonus() + getAllowance();
        }

        public void printInfo() {
            System.out.printf("%s %s %d %d %d %d\n", id, name, getMonthlySalary(), getBonus(), getAllowance(), getTotalIncome());
        }

        public int getTotal() {
            return getTotalIncome();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<Employee> list = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            String name = sc.nextLine();
            int salary = Integer.parseInt(sc.nextLine());
            int days = Integer.parseInt(sc.nextLine());
            String position = sc.nextLine();
            list.add(new Employee(i, name, salary, days, position));
        }

        int totalCost = 0;
        for (Employee e : list) {
            e.printInfo();
            totalCost += e.getTotal();
        }

        System.out.println("Tong chi phi tien luong: " + totalCost);
    }
}
