package vn.truongngo.ptit.oop.exercise;

import java.time.Duration;
import java.time.LocalTime;
import java.util.*;

public class ExerciseO3016 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        List<Player> players = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String id = sc.nextLine().trim();
            String name = sc.nextLine().trim();
            String timeIn = sc.nextLine().trim();
            String timeOut = sc.nextLine().trim();

            players.add(new Player(id, name, timeIn, timeOut));
        }

        players.sort((a, b) -> Integer.compare(b.getPlayTime(), a.getPlayTime()));

        for (Player player : players) {
            System.out.println(player);
        }
    }

    static class Player {
        private String id;
        private String name;
        private LocalTime inTime;
        private LocalTime outTime;

        public Player(String id, String name, String in, String out) {
            this.id = id;
            this.name = name;
            this.inTime = LocalTime.parse(in);   // hh:mm
            this.outTime = LocalTime.parse(out);
        }

        public int getPlayTime() {
            return (int) Duration.between(inTime, outTime).toMinutes();
        }

        @Override
        public String toString() {
            int totalMinutes = getPlayTime();
            int hours = totalMinutes / 60;
            int minutes = totalMinutes % 60;
            return id + " " + name + " " + hours + " gio " + minutes + " phut";
        }
    }
}
