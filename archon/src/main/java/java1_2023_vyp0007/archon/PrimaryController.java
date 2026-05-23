package java1_2023_vyp0007.archon;



import java.io.IOException;

import java1_2023_vyp0007.archon.data.LeagueData;
import java1_2023_vyp0007.archon.data.PlayerData;
import javafx.animation.AnimationTimer;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
//import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import lombok.Setter;

public class PrimaryController {
	
	
	class MyGameListener implements GameListener {
		
		@Override
		public void currentTeamChanged(String turnInfo) {
			currentTurnLabel.setText(turnInfo);
			
		}

		@Override
		public void combatStarted() {
			player2control.visibleProperty().set(true);
			stopButton.setText("attack");
		}

		@Override
		public void combatOver() {
			player2control.visibleProperty().set(false);		
			stopButton.setText("stop");
		}

		@Override
		public void gameFinished(String winner) {
			switchToSelection();
		}
	}
	
	
	private EventHandler<MouseEvent> myMouseHandler = new EventHandler<MouseEvent>() {
		public double x;
		public double y;
		@Override
		public void handle(MouseEvent event) {			
			x = event.getX();
			y = event.getY();
			game.screenClick(x, y);
			
		}
	};
	
	/*private EventHandler<KeyEvent> myKeyEventHandler = new EventHandler<KeyEvent>() {

		@Override
		public void handle(KeyEvent event) {
			event.KEY_PRES
			
		}
	};*/
	
	
	private AnimationTimer animationTimer;
	
	private Game game;
	PlayerData lightPlayer;
	PlayerData darkPlayer;
	LeagueData league;
	@Setter
	App app;
	
	@FXML
	GridPane player2control;
	
	@FXML
	VBox parrent;
	
	@FXML
	Label currentTurnLabel;
	
	@FXML
	Button stopButton;
	
	@FXML
	private Canvas canvas;

    @FXML
    private void switchToSecondary() throws IOException {
        //App.setRoot("secondary");
    	System.out.println(Color.ALICEBLUE);
    }

    public void startGame(PlayerData lightPlayerData, PlayerData darkPlayerData, LeagueData in_league) {
    	darkPlayer = darkPlayerData;
		lightPlayer = lightPlayerData;
		league = in_league;
    	game = new Game(canvas.getWidth(),canvas.getHeight(),lightPlayer,darkPlayer,league);
    	animationTimer = new DrawingThread(canvas, game);
    	animationTimer.start();
    	canvas.setOnMouseClicked(myMouseHandler);
    	currentTurnLabel.setText(game.getCurrentTurn());
    	player2control.visibleProperty().set(false);
    	game.setGameListener(new MyGameListener());
    }
    
    @FXML
    private void downButtonClick() {
    	game.downClick();
    }
    @FXML
    private void leftButtonClick() {
    	game.leftClick();
    }
    
    @FXML
    private void rightButtonClick() {
    	game.rightClick();
    	
    }    
    
    @FXML
    private void upButtonClick() {
    	game.upClick();
    	//System.out.println("up button clicked");
    }
    
    @FXML
    private void stopButtonClick() {
    	game.stopClick();
    	
    	
    }
    
    @FXML
    private void downPressed1() {
    	game.downPressed1();
    }
   
    @FXML
    private void upPressed1() {
    	game.upPressed1();
    }
    
    @FXML
    private void leftPressed1() {
    	game.leftPressed1();
    }
    
    @FXML
    private void rightPressed1() {
    	game.rightPressed1();
    }
    
    @FXML
    private void horizontalReleassed1() {
    	game.horizontalReleased1();
    }
    
    @FXML
    private void verticalReleassed1() {
    	game.verticalReleased1();
    }
    
    @FXML
    private void downPressed2() {
    	game.downPressed2();
    }
   
    @FXML
    private void upPressed2() {
    	game.upPressed2();
    }
    
    @FXML
    private void leftPressed2() {
    	game.leftPressed2();
    }
    
    @FXML
    private void rightPressed2() {
    	game.rightPressed2();
    }
    
    @FXML
    private void horizontalReleassed2() {
    	game.horizontalReleased2();
    }
    
    @FXML
    private void verticalReleassed2() {
    	game.verticalReleased2();
    }
    
    @FXML
    private void stopButtonClick2() {
    	game.stopClick2();
    }
    
    @FXML 
    private void newGame() {
    	game.restartGame();
    }
    
    @FXML
    private void loadGame() {
    	newGame();
    	game.loadGame();
    }
    
    @FXML
    private void saveGame(){
    	game.saveToDatabase();
		switchToSelection();
    }

	private void switchToSelection()  {
		animationTimer.stop();
		try {
			app.switchToSelection();
		}
		catch (IOException e) {
			e.printStackTrace();
		}
	};
    
}
