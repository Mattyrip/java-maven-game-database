package vyp0007.java2.projectBackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import vyp0007.java2.projectBackend.entities.Pawn;

import java.util.UUID;

public interface PawnRepository extends JpaRepository<Pawn, UUID> {}
