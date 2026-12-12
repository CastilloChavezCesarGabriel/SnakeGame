package domain.unit;

import domain.ExpectingScoreVisitor;
import domain.Score;
import org.junit.jupiter.api.Test;

class ScoreTest {
    @Test
    void increment_addsAPoint() {
        Score score = new Score();
        ExpectingScoreVisitor points = new ExpectingScoreVisitor(1);
        score.increment();
        score.accept(points);
        points.verify();
    }

    @Test
    void reset_startsTheCountOver() {
        Score score = new Score();
        ExpectingScoreVisitor points = new ExpectingScoreVisitor(0);
        score.increment();
        score.reset();
        score.accept(points);
        points.verify();
    }
}