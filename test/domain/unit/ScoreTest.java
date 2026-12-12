package domain.unit;

import domain.MockScoreVisitor;
import domain.Score;
import org.junit.jupiter.api.Test;

class ScoreTest {
    @Test
    void increment_addsAPoint() {
        Score score = new Score();
        MockScoreVisitor points = new MockScoreVisitor(1);
        score.increment();
        score.accept(points);
        points.verify();
    }

    @Test
    void reset_startsTheCountOver() {
        Score score = new Score();
        MockScoreVisitor points = new MockScoreVisitor(0);
        score.increment();
        score.reset();
        score.accept(points);
        points.verify();
    }
}