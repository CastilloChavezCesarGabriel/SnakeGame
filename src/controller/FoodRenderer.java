package controller;

import model.Food;
import model.visitor.FoodVisitor;
import view.IGameCanvas;

public final class FoodRenderer implements FoodVisitor {
    private final IGameCanvas canvas;

    public FoodRenderer(IGameCanvas canvas) {
        this.canvas = canvas;
    }

    @Override
    public void visitFood(Food food) {
        food.iterate(canvas::highlight);
    }
}