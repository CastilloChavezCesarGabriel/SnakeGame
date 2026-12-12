package controller;

import model.visitor.ScoreVisitor;
import view.IGameCanvas;

public final class ScoreRenderer implements ScoreVisitor {
    private final IGameCanvas canvas;

    public ScoreRenderer(IGameCanvas canvas) {
        this.canvas = canvas;
    }

    @Override
    public void visitScore(int score) {
        canvas.inscribe(score);
    }
}