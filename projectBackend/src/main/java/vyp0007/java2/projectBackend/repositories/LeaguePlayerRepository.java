package vyp0007.java2.projectBackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import vyp0007.java2.projectBackend.DTO.PlayerLeagueStatsDTO;
import vyp0007.java2.projectBackend.entities.League;
import vyp0007.java2.projectBackend.entities.LeaguePlayer;
import vyp0007.java2.projectBackend.entities.Player;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LeaguePlayerRepository extends JpaRepository<LeaguePlayer, UUID> {
    @Query("SELECT new vyp0007.java2.projectBackend.DTO.PlayerLeagueStatsDTO(pl.player.name, pl.wins, pl.losses) " +
            "FROM LeaguePlayer pl WHERE pl.league.id = :leagueId")
    List<PlayerLeagueStatsDTO> findPlayerStatsByLeagueId(UUID leagueId);
    Optional<LeaguePlayer> findByLeagueAndPlayer(League league, Player player);
}
