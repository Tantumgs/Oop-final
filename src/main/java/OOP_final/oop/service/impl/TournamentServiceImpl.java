package OOP_final.oop.service.impl;

import OOP_final.oop.dto.TournamentRequestDTO;
import OOP_final.oop.dto.TournamentResponseDTO;
import OOP_final.oop.entity.Tournament;
import OOP_final.oop.exception.ResourceNotFoundException;
import OOP_final.oop.pattern.factory.TournamentFactory;
import OOP_final.oop.pattern.observer.TournamentCreatedEvent;
import OOP_final.oop.repository.TournamentRepository;
import OOP_final.oop.service.TournamentService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TournamentServiceImpl implements TournamentService {

    private final TournamentRepository tournamentRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public TournamentResponseDTO createTournament(TournamentRequestDTO request) {
        // Использование Factory
        Tournament tournament = TournamentFactory.createTournament(
                request.getName(), 
                request.getStartDate(), 
                request.getEndDate()
        );
        
        Tournament savedTournament = tournamentRepository.save(tournament);
        
        // Использование Observer (Spring Events)
        eventPublisher.publishEvent(new TournamentCreatedEvent(this, savedTournament.getName()));
        
        return mapToResponseDTO(savedTournament);
    }

    @Override
    public TournamentResponseDTO getTournamentById(Long id) {
        Tournament tournament = tournamentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tournament not found with id: " + id));
        return mapToResponseDTO(tournament);
    }

    @Override
    public List<TournamentResponseDTO> getAllTournaments() {
        return tournamentRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    private TournamentResponseDTO mapToResponseDTO(Tournament tournament) {
        TournamentResponseDTO dto = new TournamentResponseDTO();
        dto.setId(tournament.getId());
        dto.setName(tournament.getName());
        dto.setStartDate(tournament.getStartDate());
        dto.setEndDate(tournament.getEndDate());
        return dto;
    }
}
