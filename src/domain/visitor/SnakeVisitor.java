package domain.visitor;

import domain.Snake;

public interface SnakeVisitor {
    void visitSnake(Snake snake);
}