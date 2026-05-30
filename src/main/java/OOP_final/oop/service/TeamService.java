package OOP_final.oop.service;

import OOP_final.oop.dto.TeamRequestDTO;
import OOP_final.oop.dto.TeamResponseDTO;
import java.util.List;

public interface TeamService {
    TeamResponseDTO createTeam(TeamRequestDTO request);
    TeamResponseDTO getTeamById(Long id);
    List<TeamResponseDTO> getAllTeams();
    void deleteTeam(Long id);
}
