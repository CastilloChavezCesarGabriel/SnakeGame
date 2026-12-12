package model.visitor;

public interface PositionVisitor {
    void visitPosition(int column, int row);
}