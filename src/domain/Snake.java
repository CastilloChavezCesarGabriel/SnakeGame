package domain;

import java.util.LinkedList;
import java.util.List;
import domain.visitor.PositionVisitor;
import domain.visitor.ScoreVisitor;
import domain.visitor.SnakeVisitor;

public final class Snake implements FoodListener {
    private final LinkedList<Position> segments;
    private final PlayArea area;
    private final Food food;
    private final Score score;
    private Direction direction;

    public Snake(PlayArea area, Food food) {
        this.segments = new LinkedList<>();
        this.area = area;
        this.food = food;
        this.score = new Score();
        spawn();
    }

    @Override
    public void onEat() {
        Position tail = segments.getLast();
        segments.addLast(tail);
        score.increment();
    }

    public void spawn() {
        segments.clear();
        int length = 4;
        int startColumn = 5;
        int startRow = 5;

        for (int index = length - 1; index >= 0; index--) {
            segments.addLast(new Position(startColumn + index, startRow));
        }

        direction = Direction.RIGHT;
        score.reset();
    }

    public void move() {
        Position head = segments.getFirst();
        Position destination = direction.translate(head);
        segments.addFirst(destination);
        segments.removeLast();
    }

    public void change(Direction requested) {
        Position head = segments.getFirst();
        Position neck = segments.get(1);
        Position destination = requested.translate(head);
        if (!destination.matches(neck)) {
            direction = requested;
        }
    }

    public void bite() {
        Position head = segments.getFirst();
        food.feed(head, this);
    }

    public void report(GameListener listener) {
        if (hasCollided() || isOut()) {
            listener.onEnd();
        } else {
            listener.onAdvance();
        }
    }

    public void accept(SnakeVisitor visitor) {
        visitor.visitSnake(this);
    }

    public void iterate(PositionVisitor visitor) {
        for (Position segment : segments) {
            segment.accept(visitor);
        }
    }

    public void tally(ScoreVisitor visitor) {
        score.accept(visitor);
    }

    private boolean hasCollided() {
        Position head = segments.getFirst();
        int length = segments.size();
        List<Position> body = segments.subList(1, length);
        for (Position segment : body) {
            if (head.matches(segment)) {
                return true;
            }
        }
        return false;
    }

    private boolean isOut() {
        Position head = segments.getFirst();
        return !area.contains(head);
    }
}