package domain;

public final class Food {
    private final PlayArea area;
    private Position position;

    public Food(PlayArea area) {
        this.area = area;
        relocate();
    }

    public void feed(Position head, FoodListener listener) {
        if (position.matches(head)) {
            relocate();
            listener.onEat();
        }
    }

    public void relocate() {
        position = area.pick();
    }

    public void export(PositionBuilder builder) {
        position.export(builder);
    }
}