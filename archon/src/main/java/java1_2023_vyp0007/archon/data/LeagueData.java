package java1_2023_vyp0007.archon.data;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LeagueData {
    private UUID id;
    private String name;

    @Override
    public String toString() {
        return name;
    }
}