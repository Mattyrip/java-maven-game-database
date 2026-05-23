package vyp0007.java2.projectBackend.DTO;

import java.util.UUID;

public class GameFinishedDTO {
    public UUID leagueId;
    public UUID lightPlayerId;
    public UUID darkPlayerId;
    public String winningTeam; // Optional: "LIGHT" or "DARK"
}