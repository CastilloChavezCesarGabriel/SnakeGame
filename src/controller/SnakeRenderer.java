package controller;

import model.Snake;
import model.visitor.SnakeVisitor;
import view.IGameCanvas;

public final class SnakeRenderer implements SnakeVisitor {
    private final IGameCanvas canvas;

    public SnakeRenderer(IGameCanvas canvas) {
        this.canvas = canvas;
    }

    @Override
    public void visitSnake(Snake snake) {
        snake.iterate(canvas::render);
    }
}