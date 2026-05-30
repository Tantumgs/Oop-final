package OOP_final.oop.dto;

import lombok.Data;
import java.util.List;

@Data
public class TeamResponseDTO {
    private Long id;
    private String name;
    private List<String> playerNicknames;
}
