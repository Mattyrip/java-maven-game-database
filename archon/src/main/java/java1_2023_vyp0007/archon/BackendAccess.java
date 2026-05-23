package java1_2023_vyp0007.archon;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java1_2023_vyp0007.archon.data.LeagueData;
import java1_2023_vyp0007.archon.data.LeaguePlayerData;
import java1_2023_vyp0007.archon.data.PlayerData;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;
import java.util.stream.Collectors;

import org.json.*;

public class BackendAccess {

    private static Logger logger = Logger.getLogger(BackendAccess.class.getName());
    private static final String BASE_URL = "http://localhost:8080/";
    private static final HttpClient client = HttpClient.newHttpClient();
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static List<LeagueData> getLeagues() {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "leagues/summary"))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String jsonResponse = response.body();
            //System.out.println("RESPONSE: " + jsonResponse);
            logger.info("leagues: " + jsonResponse);
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            List<LeagueData> leagues = objectMapper.readValue(jsonResponse, new TypeReference<List<LeagueData>>() {
            });

            return leagues;
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean uploadLeague(String leagueName) {
        try {
            String json = String.format("{\"name\": \"%s\"}", leagueName);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "leagues"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // 5. Print result
            if (response.statusCode() == 200 || response.statusCode() == 201) {
                System.out.println("League created successfully");
                System.out.println("Returned JSON: " + response.body());
                return true;
            } else {
                System.out.println("add league failed: " + response.statusCode());
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

    }

    public static PlayerData findOrCreatePlayer(String playerName) {
        if (playerName == null || playerName.trim().isEmpty()) {
            System.out.println("playerName is null or empty");
            return null;
        }
        String json = String.format("{\"name\": \"%s\"}", playerName);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "players/find-or-create"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = null;
        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            System.out.println("sending failed: " + e.getMessage());
            return null;
        }
        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            String jsonString = response.body();
            try {
                return objectMapper.readValue(jsonString, PlayerData.class);
            } catch (IOException e) {
                System.out.println("Error parsing JSON: " + jsonString);
                return null;
            }
        } else {
            System.out.println("add player failed: " + response.statusCode());
            return null;
        }

    }

    public static JSONObject getGame(UUID leagueId, UUID lightPlayerId, UUID darkPlayerId) {
        try {
            JSONObject requestJson = new JSONObject();
            requestJson.put("leagueId", leagueId.toString());
            requestJson.put("lightPlayerId", lightPlayerId.toString());
            requestJson.put("darkPlayerId", darkPlayerId.toString());

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "games/get-by-players"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requestJson.toString()))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                if (response.body() != null && !response.body().isEmpty() && !response.body().equals("null")) {
                    JSONObject gameJson = new JSONObject(response.body());
                    return gameJson;
                } else {
                    System.out.println("No game found.");
                }
            } else {
                System.out.println("Error: " + response.statusCode());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public static List<String> getPlayerNames() {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "players"))
                .GET()
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String jsonResponse = response.body();

            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            List<PlayerData> players = objectMapper.readValue(jsonResponse, new TypeReference<List<PlayerData>>() {
            });
            return players.stream().map(PlayerData::getName).toList();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void uploadGame(UUID leagueId, UUID lightId, UUID darkId, String activeTeam, JSONArray pawnsArray) {
        try {
            JSONObject gameJson = new JSONObject();
            gameJson.put("leagueId", leagueId.toString());
            gameJson.put("lightPlayerId", lightId.toString());
            gameJson.put("darkPlayerId", darkId.toString());
            gameJson.put("activeTeam", activeTeam.toUpperCase());
            gameJson.put("pawns", pawnsArray);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "games/save"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(gameJson.toString()))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                System.out.println("Game saved or updated successfully.");
            } else {
                System.out.println("Error uploading game: " + response.statusCode());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void uploadGameResult(UUID leagueId, UUID lightId, UUID darkId, String winner) {
        try {
            JSONObject gameResult = new JSONObject();
            gameResult.put("leagueId", leagueId.toString());
            gameResult.put("lightPlayerId", lightId.toString());
            gameResult.put("darkPlayerId", darkId.toString());
            gameResult.put("winningTeam", winner);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "games/finish"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(gameResult.toString()))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                System.out.println("result saved successfully.");
            }
            else {
                System.out.println("Error uploading result: " + response.statusCode());
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            System.out.println("Error uploading game result: " + e.getMessage());
        }

    }

    public static List<LeaguePlayerData> getLeaguePlayers(UUID leagueId) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "leagues/"+leagueId.toString()+"/players"))
                .GET()
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String jsonResponse = response.body();
            //System.out.println("RESPONSE: " + jsonResponse);
            logger.info("league players: " + jsonResponse);
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            List<LeaguePlayerData> leaguePlayers = objectMapper.readValue(jsonResponse, new TypeReference<List<LeaguePlayerData>>() {
            });

            return leaguePlayers;
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return null;
        }

    }

}
