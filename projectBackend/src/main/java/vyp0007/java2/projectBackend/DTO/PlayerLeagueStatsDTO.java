package vyp0007.java2.projectBackend.DTO;

public class PlayerLeagueStatsDTO {
    private String playerName;
    private int wins;
    private int losses;

    public PlayerLeagueStatsDTO(String playerName, int wins, int losses) {
        this.playerName = playerName;
        this.wins = wins;
        this.losses = losses;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }
}
