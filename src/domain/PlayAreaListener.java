package domain;

import java.util.List;

public interface PlayAreaListener {
    void onExclude(List<Position> cells);
}