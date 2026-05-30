package OOP_final.oop.service;

import OOP_final.oop.dto.MatchRequestDTO;
import OOP_final.oop.dto.MatchResponseDTO;
import java.util.List;

public interface MatchService {
    MatchResponseDTO createMatch(MatchRequestDTO request);
    List<MatchResponseDTO> getMatchesByTournament(Long tournamentId);
    String processMatchResult(Long matchId, String strategyType);
}
