package OOP_final.oop.controller;

import OOP_final.oop.dto.TournamentRequestDTO;
import OOP_final.oop.dto.TournamentResponseDTO;
import OOP_final.oop.service.TournamentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tournaments")
@RequiredArgsConstructor
public class TournamentController {

    private final TournamentService tournamentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TournamentResponseDTO createTournament(@Valid @RequestBody TournamentRequestDTO request) {
        return tournamentService.createTournament(request);
    }

    @GetMapping("/{id}")
    public TournamentResponseDTO getTournamentById(@PathVariable Long id) {
        return tournamentService.getTournamentById(id);
    }

    @GetMapping
    public List<TournamentResponseDTO> getAllTournaments() {
        return tournamentService.getAllTournaments();
    }
}
