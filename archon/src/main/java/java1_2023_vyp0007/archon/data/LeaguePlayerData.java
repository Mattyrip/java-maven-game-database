package java1_2023_vyp0007.archon.data;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LeaguePlayerData {
    private String playerName;
    private int wins;
    private int losses;
}
