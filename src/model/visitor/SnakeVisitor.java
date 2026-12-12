package model.visitor;

import model.Snake;

public interface SnakeVisitor {
    void visitSnake(Snake snake);
}