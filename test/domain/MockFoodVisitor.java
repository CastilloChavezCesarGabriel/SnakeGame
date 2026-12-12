package domain;

import domain.visitor.FoodVisitor;

public final class MockFoodVisitor implements FoodVisitor {
    private final MockPositionVisitor cell;

    public MockFoodVisitor(int column, int row) {
        this.cell = new MockPositionVisitor(new int[]{column, row});
    }

    @Override
    public void visitFood(Food food) {
        food.iterate(cell);
    }

    public void verify() {
        cell.verify();
    }
}