public class TournamentManager {
    private RegisterPlayer[] players = new RegisterPlayer[100];
    private MatchSchedule[] matches = new MatchSchedule[100];

    private int playerCount = 0;
    private int matchCount = 0;
    private int matchCounter = 1;

    // FEATURE 1
    public void registerPlayer(String username) {
        for (int i = 0; i < playerCount; i++) {
            if (players[i].getUsername().equalsIgnoreCase(username)) {
                System.out.println("Error: Username '" + username + "' is already taken. Please choose another name");
                return;
            }
        }

        players[playerCount++] = new RegisterPlayer(username);
        System.out.println("Player '" + username + "' has been registered successfully!");
    }

    // FEATURE 2
    public void scheduleMatch(String u1, String u2) {
        if (u1.equalsIgnoreCase(u2)) {
            System.out.println("Error: Cannot schedule match with same player.");
            return;
        }

        RegisterPlayer p1 = findPlayer(u1);
        RegisterPlayer p2 = findPlayer(u2);

        if (p1 == null || p2 == null) {
            System.out.println("Error: One or both players not found.");
            return;
        }

        // duplicate match check
        for (int i = 0; i < matchCount; i++) {
            MatchSchedule m = matches[i];
            if ((m.getP1() == p1 && m.getP2() == p2) ||
                (m.getP1() == p2 && m.getP2() == p1)) {
                System.out.println("Error: Match already scheduled.");
                return;
            }
        }

        String id = String.format("M%03d", matchCounter++);
        matches[matchCount++] = new MatchSchedule(id, p1, p2);

        System.out.println("Match scheduled!");
        System.out.println("Match ID : " + id);
        System.out.println("Players  : " + u1 + " vs " + u2);
        System.out.println("Status   : Pending");
    }

    // FEATURE 3
    public void recordResult(String matchID, String winnerName) {
        MatchSchedule match = findMatch(matchID);

        if (match == null) {
            System.out.println("Error: Match not found.");
            return;
        }

        if (match.isCompleted()) {
        System.out.println("Error: Match already completed.");
        return;
    }


        RegisterPlayer winner = findPlayer(winnerName);

        if (winner == null) {
            System.out.println("Error: Player not found.");
            return;
        }

        if (winner != match.getP1() && winner != match.getP2()) {
            System.out.println("Error: Winner not in this match.");
            return;
        }

        match.completeMatch(winner);

        RegisterPlayer loser = (winner == match.getP1()) ? match.getP2() : match.getP1();

        System.out.println("\nResult recorded!");
        System.out.println("Winner : " + winner.getUsername() +
                " (Wins: " + winner.getWins() + " | Losses: " + winner.getLosses() + ")");
        System.out.println("Loser  : " + loser.getUsername() +
                " (Wins: " + loser.getWins() + " | Losses: " + loser.getLosses() + ")");
    }

    // FEATURE 4
    public void viewMatches() {
        System.out.println("\n--- All Matches ---");
        System.out.println("+-------+------------+------------+-----------+");
        System.out.println("| Match | Player 1   | Player 2   | Status    |");
        System.out.println("+-------+------------+------------+-----------+");

        for (int i = 0; i < matchCount; i++) {
            MatchSchedule match = matches[i];
            System.out.printf("| %-5s | %-10s | %-10s | %-9s |\n",
                    match.getMatchID(),
                    match.getP1().getUsername(),
                    match.getP2().getUsername(),
                    match.getStatus());
        }

        System.out.println("+-------+------------+------------+-----------+");
    }

    // FEATURE 5
    public void leaderboard() {
        // bubble sort
        for (int i = 0; i < playerCount - 1; i++) {
            for (int j = i + 1; j < playerCount; j++) {
                RegisterPlayer a = players[i];
                RegisterPlayer b = players[j];

                if (b.getWins() > a.getWins() ||
                   (b.getWins() == a.getWins() && b.getLosses() < a.getLosses())) {

                    RegisterPlayer temp = players[i];
                    players[i] = players[j];
                    players[j] = temp;
                }
            }
        }

        System.out.println("\n--- Leaderboard ---");
        System.out.println("+------+------------+------+--------+");
        System.out.println("| Rank | Username   | Wins | Losses |");
        System.out.println("+------+------------+------+--------+");

        for (int i = 0; i < playerCount; i++) {
            RegisterPlayer player = players[i];
            System.out.printf("| %-4d | %-10s | %-4d | %-6d |\n",
                    (i + 1),
                    player.getUsername(),
                    player.getWins(),
                    player.getLosses());
        }

        System.out.println("+------+------------+------+--------+");
    }

    private RegisterPlayer findPlayer(String name) {
        for (int i = 0; i < playerCount; i++) {
            if (players[i].getUsername().equalsIgnoreCase(name)) {
                return players[i];
            }
        }
        return null;
    }

    private MatchSchedule findMatch(String id) {
        for (int i = 0; i < matchCount; i++) {
            if (matches[i].getMatchID().equalsIgnoreCase(id)) {
                return matches[i];
            }
        }
        return null;
    }
}