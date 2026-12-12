package domain;

import domain.visitor.FoodVisitor;

public final class ExpectingFoodVisitor implements FoodVisitor {
    private final ExpectingPositionVisitor cell;

    public ExpectingFoodVisitor(int column, int row) {
        this.cell = new ExpectingPositionVisitor(new int[]{column, row});
    }

    @Override
    public void visitFood(Food food) {
        food.iterate(cell);
    }

    public void verify() {
        cell.verify();
    }
}