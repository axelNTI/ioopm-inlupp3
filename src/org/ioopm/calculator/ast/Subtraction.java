package org.ioopm.calculator.ast;

public class Subtraction extends Binary {

    public Subtraction(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
        this.priority = 30;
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
