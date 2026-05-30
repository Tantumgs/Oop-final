package OOP_final.oop.pattern.observer;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class TournamentCreatedEvent extends ApplicationEvent {
    private final String tournamentName;

    public TournamentCreatedEvent(Object source, String tournamentName) {
        super(source);
        this.tournamentName = tournamentName;
    }
}
