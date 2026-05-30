package OOP_final.oop.service;

import OOP_final.oop.dto.PlayerRequestDTO;
import OOP_final.oop.dto.PlayerResponseDTO;
import java.util.List;

public interface PlayerService {
    PlayerResponseDTO createPlayer(PlayerRequestDTO request);
    PlayerResponseDTO getPlayerById(Long id);
    List<PlayerResponseDTO> getAllPlayers();
    PlayerResponseDTO updatePlayer(Long id, PlayerRequestDTO request);
    void deletePlayer(Long id);
}
