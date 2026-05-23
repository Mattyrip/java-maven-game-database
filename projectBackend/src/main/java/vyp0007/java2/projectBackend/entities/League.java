package vyp0007.java2.projectBackend.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Getter
@Setter
public class League {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true)
    private String name;

    @OneToMany(mappedBy = "league", cascade = CascadeType.ALL)
    private Set<LeaguePlayer> leaguePlayers = new HashSet<>();

    @OneToMany(mappedBy = "league")
    private Set<Game> games = new HashSet<>();

}