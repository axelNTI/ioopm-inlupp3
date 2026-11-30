package org.ioopm.calculator.ast;

import java.util.LinkedList;
import java.util.Iterator;

public class NamedConstantChecker implements Visitor<Void> {
    protected LinkedList<String> exceptions;

    @Override
    public Void visit(Addition n) {
        n.lhs().accept(this);
        n.rhs().accept(this);

        return null;
    }

    @Override
    public Void visit(Assignment n) {
        n.lhs().accept(this);
        n.rhs().accept(this);

        if (n.rhs().isNamedConstant()) {
            this.exceptions.addLast("%s = %s".formatted(n.lhs(), n.rhs()));
        }

        return null;
    }

    @Override
    public Void visit(Clear n) {
        return null;
    }

    @Override
    public Void visit(Constant n) {
        return null;
    }

    @Override
    public Void visit(Cos n) {
        n.primary().accept(this);

        return null;
    }

    @Override
    public Void visit(Division n) {
        n.lhs().accept(this);
        n.rhs().accept(this);

        return null;
    }

    @Override
    public Void visit(Exp n) {
        n.primary().accept(this);

        return null;
    }

    @Override
    public Void visit(Log n) {
        n.primary().accept(this);

        return null;
    }

    @Override
    public Void visit(Multiplication n) {
        n.lhs().accept(this);
        n.rhs().accept(this);

        return null;
    }

    @Override
    public Void visit(Negation n) {
        n.primary().accept(this);

        return null;
    }

    @Override
    public Void visit(Quit n) {
        return null;
    }

    @Override
    public Void visit(Sin n) {
        n.primary().accept(this);

        return null;
    }

    @Override
    public Void visit(Subtraction n) {
        n.lhs().accept(this);
        n.rhs().accept(this);

        return null;
    }

    @Override
    public Void visit(Variable n) {
        return null;
    }

    @Override
    public Void visit(Vars n) {
        return null;
    }

    @Override
    public Void visit(NamedConstant n) {
        return null;
    }

    @Override
    public Void visit(Scope n) {
        n.getExpr().accept(this);

        return null;
    }

    @Override 
    public Void visit(Conditional n) {
        n.getFirstIdentifier().accept(this);
        n.getSecondIdentifier().accept(this);
        n.getFirstScope().accept(this);
        n.getSecondScope().accept(this);

        return null;
    }

    @Override
    public Void visit(FunctionDeclaration n) {
        n.getSequence().accept(this);
        return null;
    }

    @Override
    public Void visit(FunctionCall n) {
        return null;
    }

    @Override
    public Void visit(Sequence n) {
        LinkedList<SymbolicExpression> seq = n.getExpressions();

        for (Iterator<SymbolicExpression> iter = seq.iterator(); iter.hasNext();) {
            iter.next().accept(this);
        }

        return null;
    }
}
