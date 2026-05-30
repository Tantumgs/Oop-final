package OOP_final.oop.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class MatchRequestDTO {
    @NotNull(message = "Tournament ID is required")
    private Long tournamentId;

    @NotNull(message = "Team 1 ID is required")
    private Long team1Id;

    @NotNull(message = "Team 2 ID is required")
    private Long team2Id;

    private Integer team1Score;
    private Integer team2Score;
    private LocalDateTime matchTime;
}
