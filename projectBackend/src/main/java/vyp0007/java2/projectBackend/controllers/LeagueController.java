package vyp0007.java2.projectBackend.controllers;

import org.springframework.web.bind.annotation.*;
import vyp0007.java2.projectBackend.DTO.LeagueProjection;
import vyp0007.java2.projectBackend.DTO.PlayerLeagueStatsDTO;
import vyp0007.java2.projectBackend.entities.League;
import vyp0007.java2.projectBackend.repositories.LeaguePlayerRepository;
import vyp0007.java2.projectBackend.repositories.LeagueRepository;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/leagues")
public class LeagueController {
    private final LeagueRepository repo;
    private final LeaguePlayerRepository leaguePlayerRepository;

    public LeagueController(LeagueRepository repo, LeaguePlayerRepository playerLeagueRepository) {
        this.repo = repo;
        this.leaguePlayerRepository = playerLeagueRepository;
    }

    @GetMapping
    public List<League> getAll() {
        return repo.findAll();
    }

    @GetMapping("/summary")
    public List<LeagueProjection> getLeagueSummaries() {
        return repo.findAllBy();
    }

    @PostMapping
    public League add(@RequestBody League league) {
        return repo.save(league);
    }

    @GetMapping("/{leagueId}/players")
    public List<PlayerLeagueStatsDTO> getPlayerStats(@PathVariable UUID leagueId) {
        return leaguePlayerRepository.findPlayerStatsByLeagueId(leagueId);
    }
}
