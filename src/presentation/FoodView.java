package presentation;

import domain.Food;
import domain.visitor.FoodVisitor;
import domain.visitor.PositionVisitor;
import java.awt.Color;
import java.awt.Graphics2D;

public final class FoodView implements FoodVisitor, PositionVisitor {
    private static final Color CORE = new Color(248, 113, 113);
    private static final Color GLOW = new Color(248, 113, 113, 40);
    private static final Color SHINE = new Color(255, 200, 200);
    private static final int PADDING = 6;
    private final Graphics2D surface;
    private final SwingGrid grid;

    public FoodView(Graphics2D surface, SwingGrid grid) {
        this.surface = surface;
        this.grid = grid;
    }

    @Override
    public void visitFood(Food food) {
        food.iterate(this);
    }

    @Override
    public void visitPosition(int column, int row) {
        int left = grid.measure(column);
        int top = grid.measure(row);
        int size = grid.measure(1);
        glow(left, top, size);
        surface.setColor(CORE);
        surface.fillOval(left, top, size, size);
        shine(left, top, size);
    }

    private void glow(int left, int top, int size) {
        int glowSize = size + PADDING * 2;
        surface.setColor(GLOW);
        surface.fillOval(left - PADDING, top - PADDING, glowSize, glowSize);
    }

    private void shine(int left, int top, int size) {
        int shineSize = size / 3;
        surface.setColor(SHINE);
        surface.fillOval(left + size / 4, top + size / 4, shineSize, shineSize);
    }
}