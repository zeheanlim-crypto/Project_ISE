import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TournamentManager plan = new TournamentManager();

        while (true) {
            System.out.println("================================");
            System.out.println("\nEPIC ARENA TOURNAMENT MANAGER\n");
            System.out.println("================================");
            System.out.println("1. Register Player");
            System.out.println("2. Schedule Match");
            System.out.println("3. Record Match Result");
            System.out.println("4. View Matches");
            System.out.println("5. View Leaderboard");
            System.out.println("6. Exit");
            System.out.println("--------------------------------");
            System.out.print("Please enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("\n--- Register Player ---");
                    System.out.print("Enter username: ");
                    plan.registerPlayer(sc.nextLine());
                    break;

                case "2":
                    System.out.println("\n--- Schedule Match ---");
                    System.out.print("Enter Player 1 username: ");
                    String p1 = sc.nextLine();
                    System.out.print("Enter Player 2 username: ");
                    String p2 = sc.nextLine();
                    plan.scheduleMatch(p1, p2);
                    break;

                case "3":
                    System.out.println("\n--- Record Match Result ---");
                    System.out.print("Enter Match ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter winner username: ");
                    String winner = sc.nextLine();
                    plan.recordResult(id, winner);
                    break;

                case "4":
                    plan.viewMatches();
                    break;

                case "5":
                    plan.leaderboard();
                    break;

                case "6":
                    System.out.println("See you at the next tournament. Goodbye!");
                    return;

                default:
                    System.out.println("Invalid input.");
            }
        }
    }
}