package OOP_final.oop.service;

import OOP_final.oop.dto.PlayerRequestDTO;
import OOP_final.oop.dto.PlayerResponseDTO;
import OOP_final.oop.entity.Player;
import OOP_final.oop.entity.Team;
import OOP_final.oop.repository.PlayerRepository;
import OOP_final.oop.repository.TeamRepository;
import OOP_final.oop.service.impl.PlayerServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PlayerServiceTest {

    @Mock
    private PlayerRepository playerRepository;

    @Mock
    private TeamRepository teamRepository;

    @InjectMocks
    private PlayerServiceImpl playerService;

    private Player player;
    private Team team;
    private PlayerRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        team = Team.builder().id(1L).name("Liquid").build();
        player = Player.builder()
                .id(1L)
                .nickname("Solo")
                .email("solo@test.com")
                .team(team)
                .build();

        requestDTO = new PlayerRequestDTO();
        requestDTO.setNickname("Solo");
        requestDTO.setEmail("solo@test.com");
        requestDTO.setTeamId(1L);
    }

    @Test
    void createPlayer_Success() {
        when(teamRepository.findById(1L)).thenReturn(Optional.of(team));
        when(playerRepository.save(any(Player.class))).thenReturn(player);

        PlayerResponseDTO response = playerService.createPlayer(requestDTO);

        assertNotNull(response);
        assertEquals("Solo", response.getNickname());
        assertEquals("Liquid", response.getTeamName());
        verify(playerRepository, times(1)).save(any(Player.class));
    }

    @Test
    void getPlayerById_Success() {
        when(playerRepository.findById(1L)).thenReturn(Optional.of(player));

        PlayerResponseDTO response = playerService.getPlayerById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Solo", response.getNickname());
    }
}
