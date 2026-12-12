package domain.visitor;

import domain.Food;

public interface FoodVisitor {
    void visitFood(Food food);
}