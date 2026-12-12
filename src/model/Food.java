package model;

import java.util.List;
import model.visitor.FoodVisitor;
import model.visitor.PositionVisitor;

public final class Food {
    private final PlayArea area;
    private final List<IFoodListener> listeners;
    private Position position;

    public Food(PlayArea area, List<IFoodListener> listeners) {
        this.area = area;
        this.listeners = listeners;
        relocate();
    }

    public void feed(Position head) {
        if (position.matches(head)) {
            relocate();
            for (IFoodListener listener : listeners) {
                listener.onEat();
            }
        }
    }

    public void relocate() {
        this.position = area.place();
    }

    public void accept(FoodVisitor visitor) {
        visitor.visitFood(this);
    }

    public void iterate(PositionVisitor visitor) {
        position.accept(visitor);
    }
}