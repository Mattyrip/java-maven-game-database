package java1_2023_vyp0007.archon;

import java.util.ArrayList;
import java.util.UUID;

import java1_2023_vyp0007.archon.data.LeagueData;
import java1_2023_vyp0007.archon.data.PlayerData;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import lombok.Setter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

public class Game {

    Logger logger = LogManager.getLogger();

    private class MyBoardListener implements BoardListener {

        @Override
        public void currentTeamChanged(String team) {
            gameListener.currentTeamChanged(team);

        }

        @Override
        public void combatStart(Pawn player1, Pawn player2, Tile tile) {
            //System.out.println(player1.getName() + " vs " + player2.getName());
            Combat curr = new Combat(player1, player2, tile, width, height);
            curr.setListener(new myCombatListener());
            currentMode = curr;
            gameListener.combatStarted();
        }

        @Override
        public void onVictory(String winner) {
            teamWon = winner;
            saveResultToDatabase();
        }

    }

    private class myCombatListener implements CombatListener {

        @Override
        public void onWin(Pawn winner, ArrayList<Pawn> died, int row, int col) {
            board.getPawns()[row][col] = winner;
            for (Pawn dead : died) {
                board.removeObject(dead);
                board.combatOver();
            }
            board.victoryPossible();
            currentMode = board;
            gameListener.combatOver();

        }

    }

    @Setter
    private GameListener gameListener;

    private Board board;


    private Gamemode currentMode;

    private double width;
    private double height;
    private String teamWon;
    PlayerData lightPlayer;
    PlayerData darkPlayer;
    LeagueData league;


    public Game(double width, double height, PlayerData lightPlayer, PlayerData darkPlayer, LeagueData leagueData) {
        super();
        this.width = width;
        this.height = height;
        this.lightPlayer = lightPlayer;
        this.darkPlayer = darkPlayer;
        this.league = leagueData;

        JSONObject jsonGame = BackendAccess.getGame(league.getId(), lightPlayer.getId(), darkPlayer.getId());

        this.board = new Board(width, height, jsonGame);
        currentMode = board;
        gameListener = new EmptyGameListener();
        board.setBoardListener(new MyBoardListener());
        teamWon = null;

    }

    public void restartGame(){
        if(teamWon != null){
            System.out.println("game alredy over");
        }
        else{
            this.board = new Board(width, height, null);
            currentMode = board;
            board.setBoardListener(new MyBoardListener());
            saveToDatabase();
        }
    }

    public String getCurrentTurn() {
        return board.getActiveTeam();
    }

    public void draw(GraphicsContext gc) {
        //gc.setFill(Color.RED);
        //gc.fillRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());
        if (teamWon == null) {
            currentMode.draw(gc);
        } else {
            victoryScreen(gc);
        }
    }

    private void victoryScreen(GraphicsContext gc) {
        gc.setFont(new Font(40));
        gc.setFill(Color.WHITE);
        gc.fillText("the game is ended", width / 4, height / 2 - 30);
        gc.fillText(teamWon + " side wins", width / 4, height / 2 + 30);
        gc.setFont(new Font(20));
        gc.fillText("click anywhere to exit", width / 4, height / 2 + 60);

    }

    private void saveResultToDatabase() {
        BackendAccess.uploadGameResult(league.getId(), lightPlayer.getId(), darkPlayer.getId(), teamWon);
    }


    public void simulate(double timeDelta) {
        currentMode.simulate(timeDelta);
    }

    public void screenClick(double x, double y) {
        //System.out.println("clicked:"+x+","+y);
        if(teamWon != null){
            gameListener.gameFinished(teamWon);
        }
        currentMode.screenClicked(x, y);
    }

    public void downClick() {
        //currGMdown
        currentMode.downClicked();
    }

    public void leftClick() {
        currentMode.leftClicked();
    }

    public void rightClick() {
        currentMode.rightClicked();
    }

    public void upClick() {
        currentMode.upClicked();
    }

    public void stopClick() {
        currentMode.stopClicked();
    }

    public void downPressed1() {
        currentMode.downPressed();
    }

    public void upPressed1() {
        currentMode.upPressed();
    }

    public void leftPressed1() {
        currentMode.leftPressed();
    }

    public void rightPressed1() {
        currentMode.rightPressed();
    }

    public void horizontalReleased1() {
        currentMode.horizontalReleased();
    }

    public void verticalReleased1() {
        currentMode.verticalReleased();
    }

    public void downPressed2() {
        currentMode.downPressed2();

    }

    public void upPressed2() {
        currentMode.upPressed2();

    }

    public void leftPressed2() {
        currentMode.leftPressed2();

    }

    public void rightPressed2() {
        currentMode.rightPressed2();

    }

    public void horizontalReleased2() {
        currentMode.horizontalReleased2();

    }

    public void verticalReleased2() {
        currentMode.verticalReleased2();

    }

    public void stopClick2() {
        currentMode.stopClicked2();
    }

    public void loadGame() {
        if (currentMode instanceof Board) {
            board.loadGame();
        } else {
            System.out.println("CANNOT LOAD DURING COMBAT");
        }
    }

    public void saveGame() {
        if (currentMode instanceof Board) {
            if (teamWon != null) {
                System.out.println("GAME IS ALREDY OVER");
            } else {
                board.saveGame();
            }
        } else {
            System.out.println("CANNOT SAVE DURING COMBAT");
        }
    }

    public void saveToDatabase() {
        if (currentMode instanceof Board) {
            if (teamWon != null) {
                System.out.println("GAME IS ALREDY OVER");
            } else {
                BackendAccess.uploadGame(league.getId(), lightPlayer.getId(), darkPlayer.getId(),
                        board.getActiveTeam(), board.pawnsToJSON());
            }
        } else {
            System.out.println("CANNOT SAVE DURING COMBAT");
        }
    }

}
