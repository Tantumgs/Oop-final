package OOP_final.oop.service.impl;

import OOP_final.oop.dto.TeamRequestDTO;
import OOP_final.oop.dto.TeamResponseDTO;
import OOP_final.oop.entity.Player;
import OOP_final.oop.entity.Team;
import OOP_final.oop.exception.ResourceNotFoundException;
import OOP_final.oop.repository.TeamRepository;
import OOP_final.oop.service.TeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TeamServiceImpl implements TeamService {

    private final TeamRepository teamRepository;

    @Override
    @Transactional
    public TeamResponseDTO createTeam(TeamRequestDTO request) {
        Team team = Team.builder()
                .name(request.getName())
                .build();
        return mapToResponseDTO(teamRepository.save(team));
    }

    @Override
    public TeamResponseDTO getTeamById(Long id) {
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found with id: " + id));
        return mapToResponseDTO(team);
    }

    @Override
    public List<TeamResponseDTO> getAllTeams() {
        return teamRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteTeam(Long id) {
        if (!teamRepository.existsById(id)) {
            throw new ResourceNotFoundException("Team not found with id: " + id);
        }
        teamRepository.deleteById(id);
    }

    private TeamResponseDTO mapToResponseDTO(Team team) {
        TeamResponseDTO dto = new TeamResponseDTO();
        dto.setId(team.getId());
        dto.setName(team.getName());
        if (team.getPlayers() != null) {
            dto.setPlayerNicknames(team.getPlayers().stream()
                    .map(Player::getNickname)
                    .collect(Collectors.toList()));
        }
        return dto;
    }
}
