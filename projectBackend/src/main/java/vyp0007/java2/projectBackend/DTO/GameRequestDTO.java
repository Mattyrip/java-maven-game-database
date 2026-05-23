package vyp0007.java2.projectBackend.DTO;

import java.util.List;
import java.util.UUID;

public class GameRequestDTO {
    public UUID leagueId;
    public UUID lightPlayerId;
    public UUID darkPlayerId;
    public String activeTeam;
    public List<PawnDTO> pawns;

    public static class PawnDTO {
        public String type;
        public String team;
        public int row;
        public int column;
    }
}
