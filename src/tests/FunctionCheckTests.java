package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.LinkedList;

import org.junit.jupiter.api.Test;
import org.ioopm.calculator.ast.*;

public class FunctionCheckTests {

    @Test
    public void testValidFunctionDeclaration() {
        EvaluationVisitor visitor = new EvaluationVisitor();
        Environment vars = new Environment();

        SymbolicExpression x = new Variable("x");
        SymbolicExpression y = new Variable("y");

        Variable add = new Variable("add");

        LinkedList<Variable> par = new LinkedList<Variable>();
        par.addLast((Variable) x);
        par.addLast((Variable) y);

        LinkedList<SymbolicExpression> sequence = new LinkedList<SymbolicExpression>();
        sequence.addLast(new Addition(x, y));
        Sequence seq = new Sequence(sequence);

        FunctionDeclaration func = new FunctionDeclaration(add, par, seq);

        vars.put(add, func);

        assertTrue(visitor.checkFunction(func, vars));

        LinkedList<SymbolicExpression> args1 = new LinkedList<SymbolicExpression>();
        args1.addLast(new Constant(1));
        args1.addLast(new Constant(3));
        args1.addLast(new Constant(5));

        FunctionCall funcCall1 = new FunctionCall(add, args1);

        LinkedList<SymbolicExpression> args2 = new LinkedList<SymbolicExpression>();
        args2.addLast(new Constant(1));

        FunctionCall funcCall2 = new FunctionCall(add, args2);

        assertFalse(visitor.checkFunction(funcCall1, vars));
        assertFalse(visitor.checkFunction(funcCall2, vars));
    }

    @Test 
    public void testInvalidFunctionDeclarations() {
        EvaluationVisitor visitor = new EvaluationVisitor();
        Environment vars = new Environment();

        SymbolicExpression x = new Variable("x");
        SymbolicExpression y = new Variable("y");

        Variable cmd = new Variable("cmd");

        LinkedList<Variable> par = new LinkedList<Variable>();
        par.addLast((Variable) x);
        par.addLast((Variable) y);

        LinkedList<SymbolicExpression> cmdSequence = new LinkedList<SymbolicExpression>();
        cmdSequence.addLast(Vars.instance());
        Sequence cmdSeq = new Sequence(cmdSequence);

        FunctionDeclaration cmdFunc = new FunctionDeclaration(cmd, par, cmdSeq);
        vars.put(cmd, cmdFunc);
        assertFalse(visitor.checkFunction(cmdFunc, vars));

        Variable var = new Variable("var");

        LinkedList<SymbolicExpression> varSequence = new LinkedList<SymbolicExpression>();
        varSequence.addLast(new Variable("z"));
        Sequence varSeq = new Sequence(varSequence);

        FunctionDeclaration varFunc = new FunctionDeclaration(var, par, varSeq);
        vars.put(var, varFunc);
        assertTrue(visitor.checkFunction(varFunc, vars));

        LinkedList<SymbolicExpression> args1 = new LinkedList<SymbolicExpression>();
        args1.addLast(new Constant(1));
        args1.addLast(new Constant(3));

        FunctionCall varCall = new FunctionCall(var, args1);

        assertFalse(visitor.checkFunction(varCall, vars));
    }

    @Test 
    public void testInvalidCallFunction() {
        EvaluationVisitor visitor = new EvaluationVisitor();
        Environment vars = new Environment();

        SymbolicExpression x = new Variable("x");
        SymbolicExpression y = new Variable("y");

        LinkedList<Variable> par = new LinkedList<Variable>();
        par.addLast((Variable) x);
        par.addLast((Variable) y);

        Variable add = new Variable("add");

        LinkedList<SymbolicExpression> args1 = new LinkedList<SymbolicExpression>();
        args1.addLast(new Constant(1));
        args1.addLast(new Constant(3));
        args1.addLast(new Constant(5));

        Variable call = new Variable("call");

        LinkedList<SymbolicExpression> callSequence = new LinkedList<SymbolicExpression>();
        callSequence.addLast(new FunctionCall(add, args1));
        Sequence callSeq = new Sequence(callSequence);

        FunctionDeclaration callFunc = new FunctionDeclaration(call, par, callSeq);
        vars.put(call, callFunc);
        
        assertFalse(visitor.checkFunction(callFunc, vars));
    }
}