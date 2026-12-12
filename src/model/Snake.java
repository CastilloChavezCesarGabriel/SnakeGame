package model;

import java.util.LinkedList;
import model.visitor.PositionVisitor;
import model.visitor.SnakeVisitor;
import observer.IGameNotifier;

public final class Snake implements IFoodListener {
    private final LinkedList<Position> body;
    private Position head;
    private boolean shouldGrow;
    private Direction direction;

    public Snake() {
        this.body = new LinkedList<>();
        spawn();
    }

    public void spawn() {
        body.clear();
        int tailSegments = 3;
        int startColumn = 5;
        int startRow = 5;

        head = new Position(startColumn + tailSegments, startRow);
        for (int index = tailSegments - 1; index >= 0; index--) {
            body.addLast(new Position(startColumn + index, startRow));
        }

        shouldGrow = false;
        direction = Direction.RIGHT;
    }

    public void move() {
        body.addFirst(head);
        head = direction.translate(head);

        if (!shouldGrow) {
            body.removeLast();
        } else {
            shouldGrow = false;
        }
    }

    public void change(Direction requested) {
        direction = direction.turn(requested);
    }

    public void bite(Food food) {
        food.feed(head);
    }

    @Override
    public void onEat() {
        shouldGrow = true;
    }

    public void report(PlayArea area, IGameNotifier notifier) {
        if (hasCollided() || isOut(area)) {
            notifier.end();
        } else {
            notifier.tick();
        }
    }

    public void accept(SnakeVisitor visitor) {
        visitor.visitSnake(this);
    }

    public void iterate(PositionVisitor visitor) {
        head.accept(visitor);
        for (Position segment : body) {
            segment.accept(visitor);
        }
    }

    private boolean hasCollided() {
        for (Position segment : body) {
            if (head.matches(segment)) {
                return true;
            }
        }
        return false;
    }

    private boolean isOut(PlayArea area) {
        return !area.contains(head);
    }
}