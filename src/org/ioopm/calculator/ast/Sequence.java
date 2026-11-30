package org.ioopm.calculator.ast;

import java.util.LinkedList;

public class Sequence extends SymbolicExpression {
    private LinkedList<SymbolicExpression> sequence;

    public Sequence(LinkedList<SymbolicExpression> sequence) {
        this.sequence = new LinkedList<SymbolicExpression>();
        for (SymbolicExpression expr : sequence) {
            this.sequence.addLast(expr);
        }
    }

    public LinkedList<SymbolicExpression> getExpressions() {
        return sequence;
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        return v.visit(this);
    }
}
