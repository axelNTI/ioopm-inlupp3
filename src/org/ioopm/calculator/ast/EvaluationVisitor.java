package org.ioopm.calculator.ast;

import java.util.Iterator;
import java.util.LinkedList;

public class EvaluationVisitor implements Visitor<SymbolicExpression> {
    private EnvironmentStack env = null;
    private NamedConstantChecker checker = new NamedConstantChecker();
    private ReassignmentChecker reassignmentChecker = new ReassignmentChecker();
    private FunctionChecker functionChecker = new FunctionChecker();

    public SymbolicExpression evaluate(SymbolicExpression topLevel, Environment env) {
        this.env = new EnvironmentStack(env);
        return topLevel.accept(this);
    }

    public boolean check(SymbolicExpression topLevel) {
        checker.exceptions = new LinkedList<String>();
        topLevel.accept(checker);

        if (checker.exceptions.size() == 0) {
            return true;
        }

        System.out.println("Error, assignments to named constants:");
        while (checker.exceptions.size() > 0) {
            System.out.println("    %s".formatted(checker.exceptions.removeFirst()));
        }

        return false;
    }

    public boolean checkReassignment(SymbolicExpression topLevel) {
        reassignmentChecker.duplicates = false;
        reassignmentChecker.variables = new LinkedList<LinkedList<String>>();
        reassignmentChecker.variables.push(new LinkedList<String>());
        topLevel.accept(reassignmentChecker);

        LinkedList<String> scope = reassignmentChecker.variables.pop();
        LinkedList<String> list = new LinkedList<String>();

        for (String str : scope) {
            if (list.contains(str)) {
                System.out.println(str);
                continue;
            }
            list.addLast(str);
        }

        return !reassignmentChecker.duplicates && scope.size() == list.size();
    }
    
    public boolean checkFunction(SymbolicExpression topLevel, Environment env) {
        functionChecker.env = new EnvironmentStack(env);
        functionChecker.error = false;
        functionChecker.checkedSequences = new LinkedList<Sequence>();

        topLevel.accept(functionChecker);

        return !functionChecker.error;
    }

    public SymbolicExpression visit(Addition n) {

        SymbolicExpression left = n.lhs().accept(this);
        SymbolicExpression right = n.rhs().accept(this);

        if (left.isConstant() && right.isConstant()) {
            return new Constant(left.getValue() + right.getValue());
        } else {
            return new Addition(left, right);
        }
    }

    public SymbolicExpression visit(Subtraction n) {

        SymbolicExpression left = n.lhs().accept(this);
        SymbolicExpression right = n.rhs().accept(this);

        if (left.isConstant() && right.isConstant()) {
            return new Constant(left.getValue() - right.getValue());
        } else {
            return new Subtraction(left, right);
        }
    }

    public SymbolicExpression visit(Multiplication n) {

        SymbolicExpression left = n.lhs().accept(this);
        SymbolicExpression right = n.rhs().accept(this);

        if (left.isConstant() && right.isConstant()) {
            return new Constant(left.getValue() * right.getValue());
        } else {
            return new Multiplication(left, right);
        }
    }

    public SymbolicExpression visit(Division n) {

        SymbolicExpression left = n.lhs().accept(this);
        SymbolicExpression right = n.rhs().accept(this);

        if (left.isConstant() && right.isConstant()) {
            return new Constant(left.getValue() / right.getValue());
        } else {
            return new Division(left, right);
        }
    }

    public SymbolicExpression visit(Assignment n) {

        SymbolicExpression left = n.lhs().accept(this);
        SymbolicExpression right = n.rhs();
        if (right instanceof Variable) {
            this.env.put((Variable) right, left);
            return left;
        }
        throw new IllegalAssignmentException("Can not assign to anything other than variables");
    }

    public SymbolicExpression visit(Sin n) {

        SymbolicExpression arg = n.primary().accept(this);

        if (!arg.isConstant()) {
            return new Sin(arg);
        }

        double value = Math.round(Math.sin(arg.getValue()) * 1E5) / 1E5;

        return new Constant(value);
    }

    public SymbolicExpression visit(Cos n) {

        SymbolicExpression arg = n.primary().accept(this);

        if (!arg.isConstant()) {
            return new Cos(arg);
        }

        double value = Math.round(Math.cos(arg.getValue()) * 1E5) / 1E5;

        return new Constant(value);
    }

    public SymbolicExpression visit(Exp n) {

        SymbolicExpression arg = n.primary().accept(this);

        if (!arg.isConstant()) {
            return new Exp(arg);
        }

        return new Constant(Math.exp(arg.getValue()));
    }

    public SymbolicExpression visit(Log n) {

        SymbolicExpression arg = n.primary().accept(this);

        if (!arg.isConstant()) {
            return new Log(arg);
        }

        return new Constant(Math.log(arg.getValue()));
    }

    public SymbolicExpression visit(Negation n) {

        SymbolicExpression arg = n.primary().accept(this);

        if (!arg.isConstant()) {
            return new Negation(arg);
        }

        return new Constant(-(arg.getValue()));
    }

    public SymbolicExpression visit(Variable n) {
        SymbolicExpression arg = this.env.get(n);

        if (arg == null) {
            return n;
        }

        if (!arg.isConstant()) {
            return arg;
        }

        return new Constant(arg.getValue());
    }

    public SymbolicExpression visit(Constant n) {
        return n;
    }

    public SymbolicExpression visit(NamedConstant n) {
        return new Constant(n.getValue());
    }

    public SymbolicExpression visit(Vars n) {
        return n.accept(this);
    }

    public SymbolicExpression visit(Clear n) {
        return n.accept(this);
    }

    public SymbolicExpression visit(Quit n) {
        return n.accept(this);
    }

    public SymbolicExpression visit(Scope n) {

        env.pushEnvironment();
        SymbolicExpression arg = n.getExpr().accept(this);
        env.popEnvironment();

        if (!arg.isConstant()) {
            return new Scope(arg);
        }

        return new Constant(arg.getValue());
    }

    public SymbolicExpression visit(Conditional n) {
        double id1 = ((Constant) n.getFirstIdentifier().accept(this)).getValue();
        double id2 = ((Constant) n.getSecondIdentifier().accept(this)).getValue();
        String op = n.getOperator();
        // rename
        boolean conditionalResult = false;

        switch (op) {
            case "<":
                conditionalResult = id1 < id2;
                break;
            case ">":
                conditionalResult = id1 > id2;
                break;
            case "<=":
                conditionalResult = id1 <= id2;
                break;
            case ">=":
                conditionalResult = id1 >= id2;
                break;
            case "==":
                conditionalResult = id1 == id2;
                break;
        }

        if (conditionalResult) {
            return n.getFirstScope().accept(this);
        }
        return n.getSecondScope().accept(this);
    }

    public SymbolicExpression visit(FunctionDeclaration n) {

        SymbolicExpression expr = this.env.get(n.getFunctionName());

        if (expr instanceof FunctionDeclaration || expr == null) {
            this.env.put(n.getFunctionName(), n);
            return n;
        }

        throw new IllegalAssignmentException("Can't redefine variable as function");
    }

    public SymbolicExpression visit(FunctionCall n) {

        FunctionDeclaration function = (FunctionDeclaration) this.env.get(n.getFunctionName());

        env.pushEnvironment();

        Sequence sequence = function.getSequence();
        LinkedList<Variable> parameters = function.getParameters();
        LinkedList<SymbolicExpression> arguments = n.getArguments();

        Iterator<SymbolicExpression> iterArgs = arguments.iterator();
        for (Iterator<Variable> iterParams = parameters.iterator(); iterParams.hasNext();) {
            Variable par = iterParams.next();
            SymbolicExpression arg = iterArgs.next().accept(this);

            if (!(arg instanceof Constant)) {
                throw new IllegalAssignmentException("Can't use undefined variable as argument");
            }

            env.put(par, arg);
        }

        SymbolicExpression result = sequence.accept(this);

        env.popEnvironment();
        
        return result;
    }

    public SymbolicExpression visit(Sequence n) {
        
        LinkedList<SymbolicExpression> seq = n.getExpressions();

        SymbolicExpression result = null;
        for (Iterator<SymbolicExpression> iter = seq.iterator(); iter.hasNext();) {
            result = iter.next().accept(this);
        }

        return result;
    }
}
