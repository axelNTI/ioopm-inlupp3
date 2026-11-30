package org.ioopm.calculator.ast;

public class Negation extends Unary implements ExpressionInterface {

    public Negation(SymbolicExpression primary) {
        super(primary);
        this.priority = 100;
    }

    @Override 
    public String getName() {
        return "-";
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        return v.visit(this);
    }
}
