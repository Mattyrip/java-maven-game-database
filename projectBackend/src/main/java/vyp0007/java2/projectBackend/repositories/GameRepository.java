package vyp0007.java2.projectBackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import vyp0007.java2.projectBackend.entities.Game;

import java.util.UUID;
import java.util.Optional;

public interface GameRepository extends JpaRepository<Game, UUID> {
    Optional<Game> findByLeagueIdAndLightPlayerIdAndDarkPlayerId(UUID leagueId, UUID lightPlayerId, UUID darkPlayerId);
}

