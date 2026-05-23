package vyp0007.java2.projectBackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import vyp0007.java2.projectBackend.DTO.LeagueProjection;
import vyp0007.java2.projectBackend.entities.League;

import java.util.List;
import java.util.UUID;

public interface LeagueRepository extends JpaRepository<League, UUID> {
    List<LeagueProjection> findAllBy();
}