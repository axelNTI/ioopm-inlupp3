package org.ioopm.calculator.ast;

public class Exp extends Unary implements FunctionInterface {

    public Exp(SymbolicExpression primary) {
        super(primary);
        this.priority = 90;
    }

    @Override 
    public String getName() {
        return "Exp";
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        return v.visit(this);
    }
}
