public class MatchSchedule {
    private String matchID;
    private RegisterPlayer p1;
    private RegisterPlayer p2;
    private String status;

    public MatchSchedule(String id, RegisterPlayer p1, RegisterPlayer p2) {
        this.matchID = id;
        this.p1 = p1;
        this.p2 = p2;
        this.status = "Pending";
    }

    public String getMatchID() {
        return matchID;
    }

    public RegisterPlayer getP1() {
        return p1;
    }

    public RegisterPlayer getP2() {
        return p2;
    }

    public String getStatus() {
        return status;
    }

    public boolean isCompleted() {
    return status.equals("Completed");
   }

    public void completeMatch(RegisterPlayer winner) {
        if (status.equals("Completed")) return;

        if (winner == p1) {
            p1.addWin();
            p2.addLoss();
        } else {
            p2.addWin();
            p1.addLoss();
        }

        status = "Completed";
    }
}