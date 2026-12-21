package domain;

import java.util.LinkedList;
import java.util.List;

public final class Snake implements FoodListener {
    private final LinkedList<Position> segments;
    private final PlayArea area;
    private final Food food;
    private final Score score;
    private Direction direction;
    private static final int LENGTH = 4;
    private static final int TAIL_COLUMN = 5;
    private static final int TAIL_ROW = 5;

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
        food.relocate(List.copyOf(segments));
    }

    public void exportSegment(PositionBuilder builder) {
        for (Position segment : segments) {
            segment.export(builder);
        }
    }

    public void exportScore(ScoreBuilder builder) {
        score.export(builder);
    }

    public void spawn() {
        segments.clear();
        direction = Direction.RIGHT;
        Position segment = new Position(TAIL_COLUMN, TAIL_ROW);
        segments.addFirst(segment);

        for (int length = 1; length < LENGTH; length++) {
            segment = direction.translate(segment);
            segments.addFirst(segment);
        }

        score.reset();
        food.relocate(List.copyOf(segments));
    }

    public void move() {
        Position head = segments.getFirst();
        Position destination = direction.translate(head);
        segments.addFirst(destination);
        segments.removeLast();
    }

    public void change(Direction candidate) {
        Position head = segments.getFirst();
        Position neck = segments.get(1);
        Position destination = candidate.translate(head);
        if (!destination.matches(neck)) {
            direction = candidate;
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
            area.report(List.copyOf(segments), listener);
        }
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