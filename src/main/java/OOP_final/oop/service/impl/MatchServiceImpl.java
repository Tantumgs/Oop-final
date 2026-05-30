package OOP_final.oop.service.impl;

import OOP_final.oop.dto.MatchRequestDTO;
import OOP_final.oop.dto.MatchResponseDTO;
import OOP_final.oop.entity.Match;
import OOP_final.oop.entity.Team;
import OOP_final.oop.entity.Tournament;
import OOP_final.oop.exception.ResourceNotFoundException;
import OOP_final.oop.pattern.strategy.ScoringStrategy;
import OOP_final.oop.repository.MatchRepository;
import OOP_final.oop.repository.TeamRepository;
import OOP_final.oop.repository.TournamentRepository;
import OOP_final.oop.service.MatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MatchServiceImpl implements MatchService {

    private final MatchRepository matchRepository;
    private final TournamentRepository tournamentRepository;
    private final TeamRepository teamRepository;
    private final Map<String, ScoringStrategy> scoringStrategies;

    @Override
    @Transactional
    public MatchResponseDTO createMatch(MatchRequestDTO request) {
        Tournament tournament = tournamentRepository.findById(request.getTournamentId())
                .orElseThrow(() -> new ResourceNotFoundException("Tournament not found"));
        Team team1 = teamRepository.findById(request.getTeam1Id())
                .orElseThrow(() -> new ResourceNotFoundException("Team 1 not found"));
        Team team2 = teamRepository.findById(request.getTeam2Id())
                .orElseThrow(() -> new ResourceNotFoundException("Team 2 not found"));

        Match match = Match.builder()
                .tournament(tournament)
                .team1(team1)
                .team2(team2)
                .team1Score(request.getTeam1Score())
                .team2Score(request.getTeam2Score())
                .matchTime(request.getMatchTime())
                .build();

        return mapToResponseDTO(matchRepository.save(match));
    }

    @Override
    public List<MatchResponseDTO> getMatchesByTournament(Long tournamentId) {
        return matchRepository.findAll().stream()
                .filter(m -> m.getTournament().getId().equals(tournamentId))
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public String processMatchResult(Long matchId, String strategyType) {
        Match match = matchRepository.findById(matchId)
                .orElseThrow(() -> new ResourceNotFoundException("Match not found"));

        ScoringStrategy strategy = scoringStrategies.get(strategyType);
        if (strategy == null) {
            throw new IllegalArgumentException("Invalid scoring strategy");
        }

        boolean team1Won = match.getTeam1Score() > match.getTeam2Score();
        int team1Points = strategy.calculatePoints(match.getTeam1Score(), team1Won);
        int team2Points = strategy.calculatePoints(match.getTeam2Score(), !team1Won);

        return String.format("Match %d processed using %s. Team 1 points: %d, Team 2 points: %d",
                matchId, strategyType, team1Points, team2Points);
    }

    private MatchResponseDTO mapToResponseDTO(Match match) {
        MatchResponseDTO dto = new MatchResponseDTO();
        dto.setId(match.getId());
        dto.setTournamentId(match.getTournament().getId());
        dto.setTeam1Name(match.getTeam1().getName());
        dto.setTeam2Name(match.getTeam2().getName());
        dto.setTeam1Score(match.getTeam1Score());
        dto.setTeam2Score(match.getTeam2Score());
        dto.setMatchTime(match.getMatchTime());
        return dto;
    }
}
