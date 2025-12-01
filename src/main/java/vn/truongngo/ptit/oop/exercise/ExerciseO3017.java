package vn.truongngo.ptit.oop.exercise;

import java.util.*;

public class ExerciseO3017 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());
        List<Invoice> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String code = sc.nextLine();
            String name = sc.nextLine();
            int quantity = Integer.parseInt(sc.nextLine());
            long unitPrice = Long.parseLong(sc.nextLine());
            long discount = Long.parseLong(sc.nextLine());

            list.add(new Invoice(code, name, quantity, unitPrice, discount));
        }

        Collections.sort(list);

        for (Invoice invoice : list) {
            System.out.println(invoice);
        }
    }

    static class Invoice implements Comparable<Invoice> {
        private String code;
        private String name;
        private int quantity;
        private long unitPrice;
        private long discount;

        public Invoice(String code, String name, int quantity, long unitPrice, long discount) {
            this.code = code;
            this.name = name;
            this.quantity = quantity;
            this.unitPrice = unitPrice;
            this.discount = discount;
        }

        public long getTotal() {
            return quantity * unitPrice - discount;
        }

        @Override
        public int compareTo(Invoice other) {
            return Long.compare(other.getTotal(), this.getTotal()); // Giảm dần
        }

        @Override
        public String toString() {
            return code + " " + name + " " + quantity + " " + unitPrice + " " + discount + " " + getTotal();
        }
    }
}
