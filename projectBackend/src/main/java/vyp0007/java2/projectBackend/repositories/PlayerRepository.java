package vyp0007.java2.projectBackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import vyp0007.java2.projectBackend.entities.Player;

import java.util.Optional;
import java.util.UUID;

public interface PlayerRepository extends JpaRepository<Player, UUID> {
    Optional<Player> findByName(String name);
}
