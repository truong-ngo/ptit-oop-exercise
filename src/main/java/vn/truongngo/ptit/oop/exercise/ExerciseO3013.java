package vn.truongngo.ptit.oop.exercise;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class ExerciseO3013 {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        List<Person> people = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String[] parts = scanner.nextLine().trim().split(" ");
            String name = parts[0];
            String birthDate = parts[1];
            people.add(new Person(name, birthDate));
        }

        Collections.sort(people);

        System.out.println(people.get(people.size() - 1).name); // Trẻ nhất
        System.out.println(people.get(0).name);                 // Già nhất
    }

    static class Person implements Comparable<Person> {
        private String name;
        private Date birthDate;

        public Person(String name, String birthDateStr) throws ParseException {
            this.name = name;
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            this.birthDate = sdf.parse(birthDateStr);
        }

        @Override
        public int compareTo(Person other) {
            return this.birthDate.compareTo(other.birthDate); // So sánh theo ngày sinh
        }
    }
}
