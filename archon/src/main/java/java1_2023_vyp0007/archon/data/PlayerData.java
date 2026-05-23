package java1_2023_vyp0007.archon.data;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PlayerData {
    private UUID id;
    private String name;

    @Override
    public String toString() {
        return "PlayerData [id=" + id + ", name=" + name + "]";
    }
}