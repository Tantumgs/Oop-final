package OOP_final.oop.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class MatchResponseDTO {
    private Long id;
    private Long tournamentId;
    private String team1Name;
    private String team2Name;
    private Integer team1Score;
    private Integer team2Score;
    private LocalDateTime matchTime;
}
