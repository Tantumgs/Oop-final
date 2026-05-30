package OOP_final.oop.pattern.strategy;

import org.springframework.stereotype.Component;

@Component("regularScoring")
public class RegularTournamentScoring implements ScoringStrategy {
    @Override
    public int calculatePoints(int score, boolean isWinner) {
        return isWinner ? 3 : 0;
    }
}
