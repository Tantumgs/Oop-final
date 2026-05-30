package OOP_final.oop.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class TournamentResponseDTO {
    private Long id;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
}
