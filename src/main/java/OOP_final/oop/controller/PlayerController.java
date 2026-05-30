package OOP_final.oop.controller;

import OOP_final.oop.dto.PlayerRequestDTO;
import OOP_final.oop.dto.PlayerResponseDTO;
import OOP_final.oop.service.PlayerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService playerService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PlayerResponseDTO createPlayer(@Valid @RequestBody PlayerRequestDTO request) {
        return playerService.createPlayer(request);
    }

    @GetMapping("/{id}")
    public PlayerResponseDTO getPlayerById(@PathVariable Long id) {
        return playerService.getPlayerById(id);
    }

    @GetMapping
    public List<PlayerResponseDTO> getAllPlayers() {
        return playerService.getAllPlayers();
    }

    @PutMapping("/{id}")
    public PlayerResponseDTO updatePlayer(@PathVariable Long id, @Valid @RequestBody PlayerRequestDTO request) {
        return playerService.updatePlayer(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePlayer(@PathVariable Long id) {
        playerService.deletePlayer(id);
    }
}
