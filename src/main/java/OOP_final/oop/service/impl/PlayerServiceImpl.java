package OOP_final.oop.service.impl;

import OOP_final.oop.dto.PlayerRequestDTO;
import OOP_final.oop.dto.PlayerResponseDTO;
import OOP_final.oop.entity.Player;
import OOP_final.oop.entity.Team;
import OOP_final.oop.exception.ResourceNotFoundException;
import OOP_final.oop.repository.PlayerRepository;
import OOP_final.oop.repository.TeamRepository;
import OOP_final.oop.service.PlayerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlayerServiceImpl implements PlayerService {

    private final PlayerRepository playerRepository;
    private final TeamRepository teamRepository;

    @Override
    @Transactional
    public PlayerResponseDTO createPlayer(PlayerRequestDTO request) {
        Team team = null;
        if (request.getTeamId() != null) {
            team = teamRepository.findById(request.getTeamId())
                    .orElseThrow(() -> new ResourceNotFoundException("Team not found with id: " + request.getTeamId()));
        }

        Player player = Player.builder()
                .nickname(request.getNickname())
                .email(request.getEmail())
                .team(team)
                .build();

        Player savedPlayer = playerRepository.save(player);
        return mapToResponseDTO(savedPlayer);
    }

    @Override
    public PlayerResponseDTO getPlayerById(Long id) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with id: " + id));
        return mapToResponseDTO(player);
    }

    @Override
    public List<PlayerResponseDTO> getAllPlayers() {
        return playerRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PlayerResponseDTO updatePlayer(Long id, PlayerRequestDTO request) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with id: " + id));

        player.setNickname(request.getNickname());
        player.setEmail(request.getEmail());

        if (request.getTeamId() != null) {
            Team team = teamRepository.findById(request.getTeamId())
                    .orElseThrow(() -> new ResourceNotFoundException("Team not found with id: " + request.getTeamId()));
            player.setTeam(team);
        } else {
            player.setTeam(null);
        }

        return mapToResponseDTO(playerRepository.save(player));
    }

    @Override
    @Transactional
    public void deletePlayer(Long id) {
        if (!playerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Player not found with id: " + id);
        }
        playerRepository.deleteById(id);
    }

    private PlayerResponseDTO mapToResponseDTO(Player player) {
        PlayerResponseDTO dto = new PlayerResponseDTO();
        dto.setId(player.getId());
        dto.setNickname(player.getNickname());
        dto.setEmail(player.getEmail());
        if (player.getTeam() != null) {
            dto.setTeamName(player.getTeam().getName());
        }
        return dto;
    }
}
