package org.ioopm.calculator.ast;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class FunctionCall extends SymbolicExpression {
    private Variable name;
    private LinkedList<SymbolicExpression> arguments;

    public FunctionCall(Variable identifier, LinkedList<SymbolicExpression> args) {
        this.name = new Variable(identifier.toString());
        this.priority = 90;
        this.arguments = new LinkedList<SymbolicExpression>();
        for (SymbolicExpression expr : args) {
            this.arguments.addLast(expr);
        }
    }

    public Variable getFunctionName() {
        return name;
    }

    public LinkedList<SymbolicExpression> getArguments() {
        return arguments;
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        return v.visit(this);
    }

    @Override
    public String toString() {
        List<String> args = this.arguments.stream().map(SymbolicExpression::toString).collect(Collectors.toList());
        return "%s(%s)".formatted(name, String.join(", ", args));
    }

    @Override
    public java.lang.String getName() {
        return this.name.getName();
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof FunctionCall o) {
            return equals(o);
        }
    
        return false;
    }

    public boolean equals(FunctionCall other) {
        return this.name.equals(other.name) && this.arguments.equals(other.arguments);
    }
}
