package org.ioopm.calculator.ast;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class FunctionDeclaration extends SymbolicExpression {
    private Variable name;
    private LinkedList<Variable> parameters;
    private Sequence sequence;

    public FunctionDeclaration(Variable variableName, LinkedList<Variable> parameters, Sequence sequence) {
        this.name = new Variable(variableName.toString());
        this.sequence = sequence;
        this.parameters = new LinkedList<Variable>();

        for (Variable var : parameters) {
            this.parameters.addLast(var);
        }
    }

    public Variable getFunctionName() {
        return name;
    }

    public LinkedList<Variable> getParameters() {
        return parameters;
    }

    public Sequence getSequence() {
        return sequence;
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        return v.visit(this);
    }

    @Override
    public boolean isFunction() {
        return true;
    }

    @Override 
    public String toString() {
        List<String> args = this.parameters.stream().map(SymbolicExpression::toString).collect(Collectors.toList());
        return "%s(%s)".formatted(name, String.join(", ", args));
    }

    @Override
    public String getName() {
        return this.name.getName();
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof FunctionDeclaration o) {
            return equals(o);
        }

        return false;
    }

    public boolean equals(FunctionDeclaration other) {
        return this.name.equals(other.name)
            && this.parameters.equals(other.parameters)
            && this.sequence.equals(other.sequence);
    }
}
