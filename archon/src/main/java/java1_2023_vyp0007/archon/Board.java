package java1_2023_vyp0007.archon;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Objects;

import lombok.Getter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

public class Board extends Gamemode {

    @Getter
    private int rows;
    @Getter
    private int cols;
    private double width;
    private double height;
    private Pawn[][] pawns;
    private Tile[][] tiles;
    private boolean ongoingTurn;
    private Pawn activePawn;
    @Getter
    private String activeTeam;
    private BoardListener boardListener;
    private boolean victorySuspended;
    private ArrayList<Tile> pointsOfPower;
    private static final Logger logger = LogManager.getLogger("BoardLogger");

    public Board(double width, double height, JSONObject save) {
        super();
        this.width = width;
        this.height = height;
        this.rows = 9;
        this.cols = 9;
        ongoingTurn = false;
        pawns = new Pawn[rows][cols];
        prepareTiles();
        if (save == null) {
            preparePawns();
            activeTeam = Constants.Light;
        }
        else loadFromJSON(save);

        activePawn = null;
        boardListener = new EmptyBoardListener();
        victorySuspended = false;

    }

    public void combatOver() {
        checkVictory();
    }

    private void endTurn() {
        ongoingTurn = false;
        activePawn = null;
        if (Objects.equals(activeTeam, Constants.Light)) {
            activeTeam = Constants.Dark;
        } else {
            activeTeam = Constants.Light;
        }
        boardListener.currentTeamChanged(activeTeam);
        checkVictory();
    }

    public void victoryPossible() {
        victorySuspended = false;
        checkVictory();
    }

    class PawnListener1 implements PawnListener {

        @Override
        public void turnOver() {
            endTurn();
        }

        @Override
        public void combat(Pawn player1, Pawn player2, Tile tile) {
            victorySuspended = true;
            boardListener.combatStart(player1, player2, tile);
        }

    }

    private void updateTurnInfo() {
        if (activePawn != null) {
            boardListener.currentTeamChanged(activePawn.getName() + " " + activePawn.getMovesLeft());
        }

    }

    private void selectPawn(int x, int y) {
        if (pawns[x][y] != null) {
            if (Objects.equals(pawns[x][y].getTeam(), activeTeam)) {
                activePawn = pawns[x][y];
                activePawn.select();
                ongoingTurn = true;
                updateTurnInfo();
            }
        }
    }

    private void checkVictory() {
        if (!victorySuspended) {
            int lightPawns = 0;
            int darkPawns = 0;
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    if (pawns[i][j] != null) {
                        if (pawns[i][j].getTeam() == Constants.Light) {
                            lightPawns++;
                        } else {
                            darkPawns++;
                        }
                    }
                }
            }
            if (lightPawns == 0 && darkPawns == 0) {
                // draw
                boardListener.onVictory("neither");
            } else if (lightPawns == 0) {
                boardListener.onVictory("dark");
            } else if (darkPawns == 0) {
                boardListener.onVictory("light");
            }
            int lightPower = 0;
            int darkPower = 0;
            for (Tile pop : pointsOfPower) {
                int row = pop.getRow();
                int col = pop.getCol();
                if (pawns[row][col] != null) {
                    if (pawns[row][col].getTeam() == Constants.Light) {
                        lightPower++;
                    } else {
                        darkPower++;
                    }
                }
            }
            if (lightPower == pointsOfPower.size()) {
                boardListener.onVictory("light");
            }
            if (darkPower == pointsOfPower.size()) {
                boardListener.onVictory("dark");
            }
        }
    }

    public void screenClicked(double x, double y) {
        if (!ongoingTurn) {
            // TODO check team
            double ySize = height / rows;
            double xSize = height / cols;
            int row = (int) (y / ySize);
            int col = (int) (x / xSize);
            // test
            // tiles[row][col].setPower(!tiles[row][col].isPointOfPower());
            selectPawn(row, col);
        }
    }

    public void downClicked() {
        if (ongoingTurn) {
            activePawn.down();
            // System.out.println("DOWN");
            updateTurnInfo();
        }
    }

    public void leftClicked() {
        if (ongoingTurn) {
            activePawn.left();
            updateTurnInfo();
        }
    }

    @Override
    public void rightClicked() {
        if (ongoingTurn) {
            activePawn.right();
            updateTurnInfo();
        }

    }

    @Override
    public void upClicked() {
        if (ongoingTurn) {
            activePawn.up();
            updateTurnInfo();
        }

    }

    @Override
    public void stopClicked() {
        if (ongoingTurn) {
            activePawn.endMove();
        }
    }

    private void prepareTiles() {
        tiles = new Tile[rows][cols];
        String temp[][] = new String[][]{ // white = 1, black = 2, neutral = 3
                {"Dark", "Light", "Dark", "Neutral", "Neutral", "Neutral", "Light", "Dark", "Light"},
                {"Light", "Dark", "Neutral", "Light", "Neutral", "Dark", "Neutral", "Light", "Dark"},
                {"Dark", "Neutral", "Light", "Dark", "Neutral", "Light", "Dark", "Neutral", "Light"},
                {"Neutral", "Light", "Dark", "Light", "Neutral", "Dark", "Light", "Dark", "Neutral"},
                {"Light", "Neutral", "Neutral", "Neutral", "Neutral", "Neutral", "Neutral", "Neutral", "Dark"},
                {"Neutral", "Light", "Dark", "Light", "Neutral", "Dark", "Light", "Dark", "Neutral"},
                {"Dark", "Neutral", "Light", "Dark", "Neutral", "Light", "Dark", "Neutral", "Light"},
                {"Light", "Dark", "Neutral", "Light", "Neutral", "Dark", "Neutral", "Light", "Dark"},
                {"Dark", "Light", "Dark", "Neutral", "Neutral", "Neutral", "Light", "Dark", "Light"}};
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                tiles[i][j] = new Tile(i, j, temp[i][j], false, this);
            }
        }
        pointsOfPower = new ArrayList<Tile>();
        tiles[4][0].setPower(true);
        pointsOfPower.add(tiles[4][0]);
        tiles[4][4].setPower(true);
        pointsOfPower.add(tiles[4][4]);
        tiles[4][8].setPower(true);
        pointsOfPower.add(tiles[4][8]);
        tiles[0][4].setPower(true);
        pointsOfPower.add(tiles[0][4]);
        tiles[8][4].setPower(true);
        pointsOfPower.add(tiles[8][4]);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (tiles[i][j] != null) {
                    super.objects.add(tiles[i][j]);
                }
            }
        }
    }

    private void preparePawns() {

        for (int i = 1; i < rows - 1; i++) {
            pawns[i][1] = new Knight(i, 1, this, Constants.Light);
            pawns[i][cols - 2] = new Knight(i, cols - 2, this, Constants.Dark);
        }
        pawns[0][1] = new Archer(0, 1, this, Constants.Light);
        pawns[rows - 1][1] = new Archer(rows - 1, 1, this, Constants.Light);
        pawns[0][cols - 2] = new Archer(0, cols - 2, this, Constants.Dark);
        pawns[rows - 1][cols - 2] = new Archer(rows - 1, cols - 2, this, Constants.Dark);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (pawns[i][j] != null) {
                    super.objects.add(pawns[i][j]);
                    pawns[i][j].setListener(new PawnListener1());
                }
            }
        }
    }

    public void saveGame() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("savegame.txt"));
            bw.write(Constants.getTeamCode(activeTeam) + "\n");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    if (pawns[i][j] != null) {
                        bw.write(i + ";" + j + ";" + pawns[i][j].getCode() + ";" + Constants.getTeamCode(pawns[i][j].getTeam()) + "\n");
                        //System.out.println(i+";"+j+";"+pawns[i][j].getCode()+";"+Constants.getTeamCode(pawns[i][j].getTeam())+"\n");

                    }
                }
            }
            bw.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            logger.warn(ex.getMessage());
        }
    }

    public JSONArray pawnsToJSON() {
        JSONArray pawnsJson = new JSONArray();
        for(int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if(pawns[i][j] instanceof Knight){
                    JSONObject p = new JSONObject();
                    p.put("type", "KNIGHT");
                    p.put("team", pawns[i][j].getTeam());
                    p.put("row", i);
                    p.put("column", j);
                    pawnsJson.put(p);
                }
                if(pawns[i][j] instanceof Archer){
                    JSONObject p = new JSONObject();
                    p.put("type", "ARCHER");
                    p.put("team", pawns[i][j].getTeam());
                    p.put("row", i);
                    p.put("column", j);
                    pawnsJson.put(p);
                }
            }
        }
        return pawnsJson;
    }

    public void loadFromJSON(JSONObject save) {
        logger.info("loading game from json: " + save.toString());
        logger.info("id: " + save.getString("id"));
        logger.info("Active team: " + save.getString("activeTeam"));
        activeTeam = save.getString("activeTeam");
        if (activeTeam.equalsIgnoreCase(Constants.Light)) {
            activeTeam = Constants.Light;
        } else {
            activeTeam = Constants.Dark;
        }
        JSONArray pawnsJson = save.getJSONArray("pawns");
        for (int i = 0; i < pawnsJson.length(); i++) {
            JSONObject pawn = pawnsJson.getJSONObject(i);

            int row = pawn.getInt("row");
            int col = pawn.getInt("column");
            String teamCode = pawn.getString("team");
            if (teamCode.equalsIgnoreCase(Constants.Light)) {
                teamCode = Constants.Light;
            } else {
                teamCode = Constants.Dark;
            }
            if (pawn.getString("type").equalsIgnoreCase("knight")) {
                pawns[row][col] = new Knight(row, col, this, teamCode);
                pawns[row][col].setListener(new PawnListener1());
                objects.add(pawns[row][col]);
            }
            if (pawn.getString("type").equalsIgnoreCase("archer")) {
                pawns[row][col] = new Archer(row, col, this, teamCode);
                pawns[row][col].setListener(new PawnListener1());
                objects.add(pawns[row][col]);
            }


            logger.info("Pawn: " + pawn.getString("type") + " at " + pawn.getInt("row") + "," + pawn.getInt("column"));
        }
    }

    public void loadGame() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("savegame.txt"));
            String read;
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    if (pawns[i][j] != null) {
                        removeObject(pawns[i][j]);
                    }
                }
            }
            //String knightClass = "Knight";
            //String archertClass = "Archer";
            pawns = new Pawn[rows][cols];
            activeTeam = Constants.teamFromCode(Integer.parseInt(br.readLine()));
            ongoingTurn = false;
            activePawn = null;
            boardListener.currentTeamChanged(activeTeam);
            while ((read = br.readLine()) != null) {
                String[] split = read.split(";");
                int row = Integer.parseInt(split[0]);
                int col = Integer.parseInt(split[1]);
                int pawnClass = Integer.parseInt(split[2]);
                int teamCode = Integer.parseInt(split[3]);
                String team = Constants.teamFromCode(teamCode);

                //System.out.println(row + " " + col + " " + pawnClass + " " + team);


                if (pawnClass == Constants.knightCode) {

                    pawns[row][col] = new Knight(row, col, this, team);
                    pawns[row][col].setListener(new PawnListener1());
                    objects.add(pawns[row][col]);
                }
                if (pawnClass == Constants.archerCode) {
                    pawns[row][col] = new Archer(row, col, this, team);
                    pawns[row][col].setListener(new PawnListener1());
                    objects.add(pawns[row][col]);
                }
            }

            br.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            logger.warn(ex.getMessage());
        }
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public Pawn[][] getPawns() {
        return pawns;
    }

    public Tile[][] getTiles() {
        return tiles;
    }

    public BoardListener getBoardListener() {
        return boardListener;
    }

    public void setBoardListener(BoardListener boardListener) {
        this.boardListener = boardListener;
        this.boardListener.currentTeamChanged(activeTeam);
    }

    @Override
    public void downPressed() {
        // TODO Auto-generated method stub

    }

    @Override
    public void upPressed() {
        // TODO Auto-generated method stub

    }

    @Override
    public void leftPressed() {
        // TODO Auto-generated method stub

    }

    @Override
    public void rightPressed() {
        // TODO Auto-generated method stub

    }

    @Override
    public void horizontalReleased() {
        // TODO Auto-generated method stub

    }

    @Override
    public void verticalReleased() {
        // TODO Auto-generated method stub

    }

    @Override
    public void stopClicked2() {
        // TODO Auto-generated method stub

    }

    @Override
    public void downPressed2() {
        // TODO Auto-generated method stub

    }

    @Override
    public void upPressed2() {
        // TODO Auto-generated method stub

    }

    @Override
    public void leftPressed2() {
        // TODO Auto-generated method stub

    }

    @Override
    public void rightPressed2() {
        // TODO Auto-generated method stub

    }

    @Override
    public void horizontalReleased2() {
        // TODO Auto-generated method stub

    }

    @Override
    public void verticalReleased2() {
        // TODO Auto-generated method stub

    }

}
