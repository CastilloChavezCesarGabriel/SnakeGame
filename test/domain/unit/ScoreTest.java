package domain.unit;

import domain.MockScoreBuilder;
import domain.Score;
import org.junit.jupiter.api.Test;

class ScoreTest {
    @Test
    void increment_addsAPoint() {
        Score score = new Score();
        MockScoreBuilder points = new MockScoreBuilder(1);
        score.increment();
        score.export(points);
        points.verify();
    }

    @Test
    void reset_startsTheCountOver() {
        Score score = new Score();
        MockScoreBuilder points = new MockScoreBuilder(0);
        score.increment();
        score.reset();
        score.export(points);
        points.verify();
    }
}