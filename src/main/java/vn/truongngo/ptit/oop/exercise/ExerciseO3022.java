package vn.truongngo.ptit.oop.exercise;

import java.util.*;

public class ExerciseO3022 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<Product> list = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            String name = sc.nextLine();
            String unit = sc.nextLine();
            int unitPrice = Integer.parseInt(sc.nextLine());
            int quantity = Integer.parseInt(sc.nextLine());
            list.add(new Product(i, name, unit, unitPrice, quantity));
        }

        for (Product p : list) {
            System.out.println(p);
        }
    }

    static class Product {
        private String id, name, unit;
        private int unitPrice, quantity;

        public Product(int order, String name, String unit, int unitPrice, int quantity) {
            this.id = String.format("MH%02d", order);
            this.name = name;
            this.unit = unit;
            this.unitPrice = unitPrice;
            this.quantity = quantity;
        }

        public int getTransportFee() {
            return (int) Math.round(unitPrice * quantity * 0.05);
        }

        public int getTotalCost() {
            return unitPrice * quantity + getTransportFee();
        }

        public int getSellingPrice() {
            return (int) Math.round(getTotalCost() * 1.02);
        }

        @Override
        public String toString() {
            return String.format("%s %s %s %d %d %d", id, name, unit, getTransportFee(), getTotalCost(), getSellingPrice());
        }
    }
}
