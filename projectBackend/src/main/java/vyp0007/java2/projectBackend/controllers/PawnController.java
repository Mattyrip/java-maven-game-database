package vyp0007.java2.projectBackend.controllers;

import org.springframework.web.bind.annotation.*;
import vyp0007.java2.projectBackend.entities.Pawn;
import vyp0007.java2.projectBackend.repositories.PawnRepository;

import java.util.List;


@RestController
@RequestMapping("/pawns")
public class PawnController {
    private final PawnRepository repo;
    public PawnController(PawnRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Pawn> getAll() { return repo.findAll(); }

    @PostMapping
    public Pawn add(@RequestBody Pawn pawn) { return repo.save(pawn); }
}
