package domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class Food implements PlayAreaListener {
    private final PlayArea area;
    private final Random random;
    private final List<Position> positions;

    public Food(PlayArea area) {
        this.area = area;
        this.random = new Random();
        this.positions = new ArrayList<>();
        List<Position> body = List.of();
        relocate(body);
    }

    @Override
    public void onExclude(List<Position> cells) {
        int choice = random.nextInt(cells.size());
        positions.add(cells.get(choice));
    }

    public void feed(Position head, FoodListener listener) {
        if (positions.removeIf(head::matches)) {
            listener.onEat();
        }
    }

    public void relocate(List<Position> body) {
        positions.clear();
        area.exclude(body, this);
    }

    public void export(PositionBuilder builder) {
        for (Position position : positions) {
            position.export(builder);
        }
    }
}