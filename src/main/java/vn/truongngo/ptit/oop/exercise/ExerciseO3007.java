package vn.truongngo.ptit.oop.exercise;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ExerciseO3007 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numberOfCandidates = Integer.parseInt(scanner.nextLine());
        List<Candidate> candidates = new ArrayList<>();

        for (int i = 0; i < numberOfCandidates; i++) {
            String name = scanner.nextLine().trim();
            String birthDate = scanner.nextLine().trim();
            double score1 = Double.parseDouble(scanner.nextLine().trim());
            double score2 = Double.parseDouble(scanner.nextLine().trim());
            double score3 = Double.parseDouble(scanner.nextLine().trim());
            candidates.add(new Candidate(name, birthDate, score1, score2, score3));
        }

        double maxTotalScore = candidates.stream()
                .mapToDouble(Candidate::getTotalScore)
                .max()
                .orElse(0);

        candidates.stream()
                .filter(candidate -> candidate.getTotalScore() == maxTotalScore)
                .sorted()
                .forEach(System.out::println);
    }

    static class Candidate implements Comparable<Candidate> {
        private static int nextId = 1;
        private int id;
        private String name;
        private String birthDate;
        private double score1, score2, score3;

        public Candidate(String name, String birthDate, double score1, double score2, double score3) {
            this.id = nextId++;
            this.name = name;
            this.birthDate = birthDate;
            this.score1 = score1;
            this.score2 = score2;
            this.score3 = score3;
        }

        public double getTotalScore() {
            return score1 + score2 + score3;
        }

        public int getId() {
            return id;
        }

        @Override
        public int compareTo(Candidate other) {
            return Integer.compare(this.id, other.id); // sort by id ascending
        }

        @Override
        public String toString() {
            return String.format("%d %s %s %.1f", id, name, birthDate, getTotalScore());
        }
    }
}
