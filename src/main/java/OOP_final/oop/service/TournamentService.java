package OOP_final.oop.service;

import OOP_final.oop.dto.TournamentRequestDTO;
import OOP_final.oop.dto.TournamentResponseDTO;
import java.util.List;

public interface TournamentService {
    TournamentResponseDTO createTournament(TournamentRequestDTO request);
    TournamentResponseDTO getTournamentById(Long id);
    List<TournamentResponseDTO> getAllTournaments();
}
