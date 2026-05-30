package OOP_final.oop.controller;

import OOP_final.oop.dto.MatchRequestDTO;
import OOP_final.oop.dto.MatchResponseDTO;
import OOP_final.oop.service.MatchService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
@RequiredArgsConstructor
public class MatchController {

    private final MatchService matchService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MatchResponseDTO createMatch(@Valid @RequestBody MatchRequestDTO request) {
        return matchService.createMatch(request);
    }

    @GetMapping("/tournament/{tournamentId}")
    public List<MatchResponseDTO> getMatchesByTournament(@PathVariable Long tournamentId) {
        return matchService.getMatchesByTournament(tournamentId);
    }

    @PostMapping("/{id}/process")
    public String processMatch(@PathVariable Long id, @RequestParam String strategy) {
        // strategy может быть "regularScoring" или "rankedScoring"
        return matchService.processMatchResult(id, strategy);
    }
}
