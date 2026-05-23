package vyp0007.java2.projectBackend.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Entity
@Getter
@Setter
public class LeaguePlayer {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    private Player player;

    @ManyToOne
    private League league;

    private int wins;
    private int losses;

    public LeaguePlayer() {
        this.wins = 0;
        this.losses = 0;
    }
}