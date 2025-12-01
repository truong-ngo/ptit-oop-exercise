package vn.truongngo.ptit.oop.exercise;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class ExerciseO3019 {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<Customer> customers = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
//            String name = sc.nextLine();
//            int room = Integer.parseInt(sc.nextLine());
//            String checkIn = sc.nextLine();
//            String checkOut = sc.nextLine();
//            int extraFee = Integer.parseInt(sc.nextLine());
//
//            Customer c = new Customer(i, name, room, checkIn, checkOut, extraFee);
            customers.add(new Customer(i, sc.nextLine(), sc.nextInt(), sc.next(), sc.next(), sc.nextInt()));
            sc.nextLine();
        }
        Collections.sort(customers);

        for (Customer c : customers) {
            System.out.println(c);
        }
    }

    static class Customer implements Comparable<Customer> {
        private String code;
        private String name;
        private int room;
        private int days;
        private int bill;

        public Customer(int index, String rawName, int room, String checkInStr, String checkOutStr, int extraFee) {
            this.code = String.format("KH%02d", index);
            this.name = standardizeName(rawName);
            this.room = room;

            String checkIn = parseDate(checkInStr);
            String checkOut = parseDate(checkOutStr);

            SimpleDateFormat d = new SimpleDateFormat("dd/MM/yyyy");
            try {
                days = (int) ((d.parse(checkOut).getTime() - d.parse(checkIn).getTime()) / (24 * 60 * 60 * 1000) + 1);
            } catch (ParseException ignored) {}
            int pricePerDay = getRoomPricePerDay(room);
            this.bill = pricePerDay * days + extraFee;
        }

        private String standardizeName(String s) {
            String[] n = s.toLowerCase().split("[' ']+");
            String r = "";
            for (int i = 0; i < n.length; i++) {
                if (n[i].length() == 0)
                    continue;
                r = r + Character.toString(n[i].charAt(0)).toUpperCase() + n[i].substring(1) + " ";
            }
            return r;
        }

        private int getRoomPricePerDay(int roomNumber) {
            int floor = roomNumber / 100;
            switch (floor) {
                case 1: return 25;
                case 2: return 34;
                case 3: return 50;
                case 4: return 80;
                default: return 0;
            }
        }

        private String parseDate(String rawDate) {
            String[] a = rawDate.split("/");
            return (a[0].length() == 1 ? "0" + a[0] : a[0]) + '/' + (a[1].length() == 1 ? "0" + a[1] : a[1]) + '/' + a[2];
        }

        public int getBill() {
            return bill;
        }

        @Override
        public String toString() {
            return code + ' ' + name + room + ' ' + days + ' ' + bill;
        }

        @Override
        public int compareTo(Customer o) {
            return o.getBill() - this.getBill();
        }
    }
}
