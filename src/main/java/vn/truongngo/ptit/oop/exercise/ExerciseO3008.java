package vn.truongngo.ptit.oop.exercise;

import java.util.*;

public class ExerciseO3008 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numberOfProducts = Integer.parseInt(scanner.nextLine());
        List<Product> productList = new ArrayList<>();

        for (int i = 0; i < numberOfProducts; i++) {
            String name = scanner.nextLine().trim();
            String category = scanner.nextLine().trim();
            double purchasePrice = Double.parseDouble(scanner.nextLine().trim());
            double sellingPrice = Double.parseDouble(scanner.nextLine().trim());
            productList.add(new Product(name, category, purchasePrice, sellingPrice));
        }

        Collections.sort(productList);

        for (Product product : productList) {
            System.out.println(product);
        }
    }

    static class Product implements Comparable<Product> {
        private static int nextId = 1;
        private int id;
        private String name;
        private String category;
        private double purchasePrice;
        private double sellingPrice;

        public Product(String name, String category, double purchasePrice, double sellingPrice) {
            this.id = nextId++;
            this.name = name;
            this.category = category;
            this.purchasePrice = purchasePrice;
            this.sellingPrice = sellingPrice;
        }

        public double getProfit() {
            return sellingPrice - purchasePrice;
        }

        @Override
        public int compareTo(Product other) {
            // Sort by profit descending
            return Double.compare(other.getProfit(), this.getProfit());
        }

        @Override
        public String toString() {
            return String.format("%d %s %s %.2f", id, name, category, getProfit());
        }
    }
}
