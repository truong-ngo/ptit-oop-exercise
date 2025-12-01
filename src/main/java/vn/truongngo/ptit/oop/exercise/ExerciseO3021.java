package vn.truongngo.ptit.oop.exercise;

import java.util.*;

public class ExerciseO3021 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<Employee> list = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            String name = sc.nextLine();
            int salaryPerDay = Integer.parseInt(sc.nextLine());
            int days = Integer.parseInt(sc.nextLine());
            String position = sc.nextLine();
            list.add(new Employee(i, name, salaryPerDay, days, position));
        }

        Collections.sort(list);

        for (Employee e : list) {
            System.out.println(e);
        }
    }

    static class Employee implements Comparable<Employee> {
        private String id, name, position;
        private int basicSalaryPerDay, workingDays;

        public Employee(int order, String name, int basicSalaryPerDay, int workingDays, String position) {
            this.id = String.format("NV%02d", order);
            this.name = name;
            this.basicSalaryPerDay = basicSalaryPerDay;
            this.workingDays = workingDays;
            this.position = position;
        }

        public int getSalary() {
            return basicSalaryPerDay * workingDays;
        }

        public int getBonus() {
            int salary = getSalary();
            if (workingDays >= 25) return salary * 20 / 100;
            else if (workingDays >= 22) return salary * 10 / 100;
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

        public int getIncome() {
            return getSalary() + getBonus() + getAllowance();
        }

        @Override
        public int compareTo(Employee o) {
            return o.getIncome() - this.getIncome(); // Giảm dần
        }

        @Override
        public String toString() {
            return String.format("%s %s %d %d %d %d", id, name, getSalary(), getBonus(), getAllowance(), getIncome());
        }
    }
}
