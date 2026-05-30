package OOP_final.oop.pattern.factory;

import OOP_final.oop.entity.Tournament;
import java.time.LocalDate;

public class TournamentFactory {
    public static Tournament createTournament(String name, LocalDate start, LocalDate end) {
        return Tournament.builder()
                .name(name)
                .startDate(start)
                .endDate(end)
                .build();
    }
}
