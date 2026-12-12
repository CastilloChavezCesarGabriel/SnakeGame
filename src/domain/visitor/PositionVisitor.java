package domain.visitor;

public interface PositionVisitor {
    void visitPosition(int column, int row);
}