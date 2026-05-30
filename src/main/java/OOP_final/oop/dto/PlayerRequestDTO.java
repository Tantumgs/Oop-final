package OOP_final.oop.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PlayerRequestDTO {
    @NotBlank(message = "Nickname is required")
    private String nickname;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    private Long teamId;
}
