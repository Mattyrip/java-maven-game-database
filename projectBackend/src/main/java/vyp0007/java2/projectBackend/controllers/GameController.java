package vyp0007.java2.projectBackend.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vyp0007.java2.projectBackend.DTO.GameDTO;
import vyp0007.java2.projectBackend.DTO.GameFinishedDTO;
import vyp0007.java2.projectBackend.DTO.GameRequestDTO;
import vyp0007.java2.projectBackend.entities.*;
import vyp0007.java2.projectBackend.enums.PawnType;
import vyp0007.java2.projectBackend.enums.Team;
import vyp0007.java2.projectBackend.repositories.GameRepository;
import vyp0007.java2.projectBackend.repositories.LeaguePlayerRepository;
import vyp0007.java2.projectBackend.repositories.LeagueRepository;
import vyp0007.java2.projectBackend.repositories.PlayerRepository;

import java.util.*;

@RestController
@RequestMapping("/games")
public class GameController {
    private final GameRepository gameRepo;
    private final LeagueRepository leagueRepo;
    private final PlayerRepository playerRepo;
    private final LeaguePlayerRepository leaguePlayerRepo;

    public GameController(GameRepository repo, LeagueRepository leagueRepo, PlayerRepository playerRepo, LeaguePlayerRepository leaguePlayerRepo) {
        this.gameRepo = repo;
        this.leagueRepo = leagueRepo;
        this.playerRepo = playerRepo;
        this.leaguePlayerRepo = leaguePlayerRepo;
    }

    @GetMapping
    public List<Game> getAll() {
        return gameRepo.findAll();
    }

    @PostMapping
    public Game add(@RequestBody Game game) {
        return gameRepo.save(game);
    }

    @PostMapping("/get-by-players")
    public ResponseEntity<GameDTO> getGame(@RequestBody Map<String, String> body) {
        UUID leagueId = UUID.fromString(body.get("leagueId"));
        UUID lightPlayerId = UUID.fromString(body.get("lightPlayerId"));
        UUID darkPlayerId = UUID.fromString(body.get("darkPlayerId"));

        Optional<Game> gameOpt = gameRepo.findByLeagueIdAndLightPlayerIdAndDarkPlayerId(leagueId, lightPlayerId, darkPlayerId);

        if (gameOpt.isPresent()) {
            Game game = gameOpt.get();
            GameDTO dto = new GameDTO();
            dto.setId(game.getId());
            dto.setActiveTeam(game.getActiveTeam().toString());

            List<GameDTO.PawnDTO> pawnList = new ArrayList<>();
            for (Pawn pawn : game.getPawns()) {
                GameDTO.PawnDTO pDto = new GameDTO.PawnDTO();
                pDto.setType(pawn.getType().toString());
                pDto.setTeam(pawn.getTeam().toString());
                pDto.setRow(pawn.getRowIndex());
                pDto.setColumn(pawn.getColumnIndex());
                pawnList.add(pDto);
            }
            dto.setPawns(pawnList);

            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.ok(null); // or ResponseEntity.noContent().build();
        }
    }

    @PostMapping("/save")
    public ResponseEntity<Game> saveOrUpdateGame(@RequestBody GameRequestDTO request) {
        Optional<Game> existingGameOpt = gameRepo.findByLeagueIdAndLightPlayerIdAndDarkPlayerId(
                request.leagueId, request.lightPlayerId, request.darkPlayerId
        );

        Game game = existingGameOpt.orElse(new Game());

        // Set players, league, and active team
        game.setLeague(leagueRepo.findById(request.leagueId).orElse(null));
        game.setLightPlayer(playerRepo.findById(request.lightPlayerId).orElse(null));
        game.setDarkPlayer(playerRepo.findById(request.darkPlayerId).orElse(null));
        game.setActiveTeam(Team.valueOf(request.activeTeam.toUpperCase()));

        // If updating, clear existing pawns first
        if (existingGameOpt.isPresent()) {
            game.getPawns().clear();
        }

        // Add new pawns
        Set<Pawn> pawnSet = new HashSet<>();
        for (GameRequestDTO.PawnDTO p : request.pawns) {
            Pawn pawn = new Pawn();
            pawn.setType(PawnType.valueOf(p.type.toUpperCase()));
            pawn.setTeam(Team.valueOf(p.team.toUpperCase()));
            pawn.setRowIndex(p.row);
            pawn.setColumnIndex(p.column);
            pawn.setGame(game); // very important
            pawnSet.add(pawn);
        }

        game.getPawns().addAll(pawnSet);

        // Save game (pawns will be saved because of cascade)
        Game saved = gameRepo.save(game);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/finish")
    public ResponseEntity<String> finishGame(@RequestBody GameFinishedDTO dto) {
        Optional<Game> gameOpt = gameRepo.findByLeagueIdAndLightPlayerIdAndDarkPlayerId(
                dto.leagueId, dto.lightPlayerId, dto.darkPlayerId);

        gameOpt.ifPresent(gameRepo::delete);

        League league = leagueRepo.findById(dto.leagueId).orElseThrow();
        Player light = playerRepo.findById(dto.lightPlayerId).orElseThrow();
        Player dark = playerRepo.findById(dto.darkPlayerId).orElseThrow();

        LeaguePlayer lpLight = leaguePlayerRepo.findByLeagueAndPlayer(league, light)
                .orElseGet(() -> createLeaguePlayer(league, light));

        LeaguePlayer lpDark = leaguePlayerRepo.findByLeagueAndPlayer(league, dark)
                .orElseGet(() -> createLeaguePlayer(league, dark));

        if ("LIGHT".equalsIgnoreCase(dto.winningTeam)) {
            lpLight.setWins(lpLight.getWins() + 1);
            lpDark.setLosses(lpDark.getLosses() + 1);
        } else if ("DARK".equalsIgnoreCase(dto.winningTeam)) {
            lpDark.setWins(lpDark.getWins() + 1);
            lpLight.setLosses(lpLight.getLosses() + 1);
        }

        leaguePlayerRepo.save(lpLight);
        leaguePlayerRepo.save(lpDark);

        return ResponseEntity.ok("Game finished and players updated.");
    }

    private LeaguePlayer createLeaguePlayer(League league, Player player) {
        LeaguePlayer lp = new LeaguePlayer();
        lp.setLeague(league);
        lp.setPlayer(player);
        lp.setWins(0);
        lp.setLosses(0);
        return lp;
    }
}