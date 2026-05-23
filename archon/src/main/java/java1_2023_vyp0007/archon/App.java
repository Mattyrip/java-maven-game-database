package java1_2023_vyp0007.archon;

import java1_2023_vyp0007.archon.data.LeagueData;
import java1_2023_vyp0007.archon.data.PlayerData;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    private Stage myStage;

    private GameSelectionController gameSelectionController;
    private PrimaryController primaryController;
    
    @Override
    public void start(Stage stage) throws IOException {
        myStage = stage;
        showSelectionScene();
        //controller.init();
    }

    public void switchToGame(PlayerData light, PlayerData dark, LeagueData league) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("primary.fxml"));
        scene = new Scene(fxmlLoader.load());
        primaryController = fxmlLoader.getController();
        primaryController.setApp(this);
        primaryController.startGame(light,dark,league);
        myStage.resizableProperty().set(false);
        myStage.setScene(scene);
        myStage.show();
    }

    public void switchToSelection() throws IOException {
        showSelectionScene();
    }

    private void showSelectionScene() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("gameSelection.fxml"));
        scene = new Scene(fxmlLoader.load());
        gameSelectionController = fxmlLoader.getController();
        gameSelectionController.setApp(this);
        myStage.resizableProperty().set(false);
        myStage.setScene(scene);
        myStage.show();
    }


    static void setRoot(String fxml) throws IOException {
       // scene.setRoot(loadFXML(fxml));
    }

    /*private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }*/

    public static void main(String[] args) {
        launch();
    }

}