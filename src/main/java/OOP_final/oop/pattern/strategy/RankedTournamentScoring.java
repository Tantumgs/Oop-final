package OOP_final.oop.pattern.strategy;

import org.springframework.stereotype.Component;

@Component("rankedScoring")
public class RankedTournamentScoring implements ScoringStrategy {
    @Override
    public int calculatePoints(int score, boolean isWinner) {
        return isWinner ? 10 : 2;
    }
}
