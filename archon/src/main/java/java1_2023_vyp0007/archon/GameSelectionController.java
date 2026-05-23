package java1_2023_vyp0007.archon;

import java1_2023_vyp0007.archon.data.LeagueData;
import java1_2023_vyp0007.archon.data.LeaguePlayerData;
import java1_2023_vyp0007.archon.data.PlayerData;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import lombok.Setter;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

public class GameSelectionController {

    @Setter
    App app;


    @FXML
    private ComboBox<LeagueData> leaguesCombobox;

    @FXML
    private TextField newLeagueTextField;

    @FXML
    private ComboBox<String> lightPlayerCombobox;
    @FXML
    private ComboBox<String> darkPlayerCombobox;

    @FXML
    private TableView<LeaguePlayerData> playersTableView;
    @FXML
    private TableColumn<LeaguePlayerData, String> playerNameColumn;
    @FXML
    private TableColumn<LeaguePlayerData, Integer> playerWinsColumn;
    @FXML
    private TableColumn<LeaguePlayerData, Integer> playerLossesColumn;

    @FXML
    private void initialize() {
        playerNameColumn.setCellValueFactory(new PropertyValueFactory<>("playerName"));
        playerWinsColumn.setCellValueFactory(new PropertyValueFactory<>("wins"));
        playerLossesColumn.setCellValueFactory(new PropertyValueFactory<>("losses"));
        refreshLeagues();
        List<String> playerNames = BackendAccess.getPlayerNames();
        ObservableList<String> playerComboboxItems = FXCollections.observableArrayList();
        if (playerNames != null) {
            playerComboboxItems.addAll(playerNames);
        }
        lightPlayerCombobox.setItems(playerComboboxItems);
        darkPlayerCombobox.setItems(playerComboboxItems);

    }

    private void refreshLeagues() {
        List<LeagueData> test = BackendAccess.getLeagues();
        ObservableList<LeagueData> leagues = FXCollections.observableArrayList();
        if (test != null) {
            leagues.addAll(test);
        }
        leaguesCombobox.setItems(leagues);
        leaguesCombobox.getSelectionModel().select(0);
        refreshLeaguePlayers();

    }

    @FXML
    private void newLeagueButtonPress() {
        String newLeagueName = newLeagueTextField.getText();
        newLeagueTextField.clear();
        if (newLeagueName.isBlank()) {
            return;
        }
        if (BackendAccess.uploadLeague(newLeagueName)) {
            refreshLeagues();
        }

    }

    @FXML
    private void startGameButtonPress() throws IOException {
        String lightPlayerName = lightPlayerCombobox.getSelectionModel().getSelectedItem();
        String darkPlayerName = darkPlayerCombobox.getSelectionModel().getSelectedItem();
        System.out.println(lightPlayerName + " " + darkPlayerName);
        if (lightPlayerName.equals(darkPlayerName)) {
            System.out.println("must select two different players");
            return;
        }
        PlayerData lightPlayer = BackendAccess.findOrCreatePlayer(lightPlayerName);
        PlayerData darkPlayer = BackendAccess.findOrCreatePlayer(darkPlayerName);
        LeagueData league = leaguesCombobox.getSelectionModel().getSelectedItem();
        System.out.println(league);
        System.out.println(league.getId());
        if (league == null) {
            System.out.println("league is null");
            return;
        }
        app.switchToGame(lightPlayer, darkPlayer, league);
        //System.out.println(lightPlayer + " " + darkPlayer);
    }

    private void refreshLeaguePlayers(){
        if (leaguesCombobox.getSelectionModel().getSelectedItem() != null) {
            System.out.println("selected league: " + leaguesCombobox.getSelectionModel().getSelectedItem());
            List<LeaguePlayerData> leaguePlayers = BackendAccess.getLeaguePlayers(leaguesCombobox.getSelectionModel().getSelectedItem().getId());
            ObservableList<LeaguePlayerData> observableLeaguePlayers = FXCollections.observableArrayList(leaguePlayers);
            playersTableView.setItems(observableLeaguePlayers);
        }
    }

    @FXML
    private void leagueSelected() {
        refreshLeaguePlayers();
    }
}
