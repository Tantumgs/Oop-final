package OOP_final.oop.dto;

import lombok.Data;

@Data
public class PlayerResponseDTO {
    private Long id;
    private String nickname;
    private String email;
    private String teamName;
}
