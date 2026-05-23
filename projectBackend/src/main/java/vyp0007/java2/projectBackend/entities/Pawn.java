package vyp0007.java2.projectBackend.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import vyp0007.java2.projectBackend.enums.PawnType;
import vyp0007.java2.projectBackend.enums.Team;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Getter
@Setter
public class Pawn {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    private PawnType type;

    @Enumerated(EnumType.STRING)
    private Team team;

    private int rowIndex;
    private int columnIndex;

    @ManyToOne
    private Game game;

}
