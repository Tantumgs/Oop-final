package OOP_final.oop.pattern.observer;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    @EventListener
    public void handleTournamentCreated(TournamentCreatedEvent event) {
        System.out.println("Notification: New tournament created - " + event.getTournamentName());
        // Здесь могла бы быть логика отправки Email или Push
    }
}
