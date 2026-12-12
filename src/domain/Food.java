package domain;

import domain.visitor.FoodVisitor;
import domain.visitor.PositionVisitor;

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

    public void accept(FoodVisitor visitor) {
        visitor.visitFood(this);
    }

    public void iterate(PositionVisitor visitor) {
        position.accept(visitor);
    }
}