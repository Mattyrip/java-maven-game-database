package vyp0007.java2.projectBackend.DTO;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class GameDTO {
    private UUID id;
    private String activeTeam;
    private List<PawnDTO> pawns;


    @Getter
    @Setter
    public static class PawnDTO {
        private String type;
        private String team;
        private int row;
        private int column;

    }
}
