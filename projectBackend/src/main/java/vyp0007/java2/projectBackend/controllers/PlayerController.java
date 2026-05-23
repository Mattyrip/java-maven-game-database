package vyp0007.java2.projectBackend.controllers;

import org.springframework.web.bind.annotation.*;
import vyp0007.java2.projectBackend.entities.Player;
import vyp0007.java2.projectBackend.repositories.PlayerRepository;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/players")
public class PlayerController {

    private final PlayerRepository repository;

    public PlayerController(PlayerRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Player> getAllPlayers() {
        return repository.findAll();
    }

    @PostMapping
    public Player addPlayer(@RequestBody Player player) {
        return repository.save(player);
    }

    @PostMapping("/find-or-create")
    public Player findOrCreatePlayer(@RequestBody Map<String, String> body) {
        String name = body.get("name");
        return repository.findByName(name)
                .orElseGet(() -> repository.save(new Player(name)));

    }
}