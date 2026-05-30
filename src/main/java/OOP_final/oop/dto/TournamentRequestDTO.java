package OOP_final.oop.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDate;

@Data
public class TournamentRequestDTO {
    @NotBlank(message = "Tournament name is required")
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
}
