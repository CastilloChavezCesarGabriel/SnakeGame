package model.visitor;

import model.Food;

public interface FoodVisitor {
    void visitFood(Food food);
}