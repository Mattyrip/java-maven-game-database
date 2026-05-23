package vyp0007.java2.projectBackend.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import vyp0007.java2.projectBackend.enums.Team;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Getter
@Setter
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    private Team activeTeam;

    @ManyToOne
    private League league;

    @ManyToOne
    private Player lightPlayer;

    @ManyToOne
    private Player darkPlayer;

    @OneToMany(mappedBy = "game", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Pawn> pawns = new HashSet<>();

}