import java.util.*;

class Player {
    private String name;
    private int score;

    public Player(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}

public class GameSystem {

    static ArrayList<Player> players = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addPlayer() {
        System.out.print("Enter Player Name: ");
        String name = sc.next();
        System.out.print("Enter Score: ");
        int score = sc.nextInt();
        players.add(new Player(name, score));
    }

    public static void updateScore() {
        System.out.print("Enter Player Name to update score: ");
        String name = sc.next();
        for (Player p : players) {
            if (p.getName().equalsIgnoreCase(name)) {
                System.out.print("Enter New Score: ");
                p.setScore(sc.nextInt());
                return;
            }
        }
        System.out.println("Player not found!");
    }

    public static void searchPlayer() {
        System.out.print("Enter Player Name to search: ");
        String name = sc.next();
        for (Player p : players) {
            if (p.getName().equalsIgnoreCase(name)) {
                System.out.println("Player Found: " + p.getName() + " Score: " + p.getScore());
                return;
            }
        }
        System.out.println("Player not found!");
    }

    public static void displayLeaderboard() {
        players.sort((a, b) -> b.getScore() - a.getScore());
        System.out.println("\n--- Leaderboard ---");
        int rank = 1;
        for (Player p : players) {
            System.out.println(rank++ + ". " + p.getName() + " - " + p.getScore());
        }
    }

    public static void showTop3() {
        players.sort((a, b) -> b.getScore() - a.getScore());
        System.out.println("\nTop 3 Players:");
        for (int i = 0; i < Math.min(3, players.size()); i++) {
            Player p = players.get(i);
            System.out.println(p.getName() + " - " + p.getScore());
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Add Player");
            System.out.println("2. Update Score");
            System.out.println("3. Search Player");
            System.out.println("4. Display Leaderboard");
            System.out.println("5. Show Top 3 Players");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: addPlayer(); break;
                case 2: updateScore(); break;
                case 3: searchPlayer(); break;
                case 4: displayLeaderboard(); break;
                case 5: showTop3(); break;
                case 6: System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }
}