package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.LinkedList;

import org.junit.jupiter.api.Test;
import org.ioopm.calculator.ast.*;

public class EqualsTests {
    @Test
    public void testAtomExpression() {
        SymbolicExpression expr;
        SymbolicExpression exprCorrect;
        SymbolicExpression exprIncorrect;

        expr = new Constant(5);
        exprCorrect = new Constant(5);
        exprIncorrect = new Constant(2);
        assertTrue(expr.equals(exprCorrect), "Equal constants are not equal");
        assertTrue(!expr.equals(exprIncorrect), "Unequal constants are equal");

        expr = new NamedConstant("Answer", 42.0);
        exprCorrect = new NamedConstant("Answer", 42.0);
        exprIncorrect = new NamedConstant("L", 6.022140857E23);
        assertTrue(expr.equals(exprCorrect), "Equal named constants are not equal");
        assertTrue(!expr.equals(exprIncorrect), "Unequal named constants are equal");

        expr = new Variable("x");
        exprCorrect = new Variable("x");
        exprIncorrect = new Variable("y");
        assertTrue(expr.equals(exprCorrect), "Equal variables are not equal");
        assertTrue(!expr.equals(exprIncorrect), "Unequal variables are equal");
    }

    @Test
    public void testUnaryExpression() {
        SymbolicExpression expr;
        SymbolicExpression exprCorrect;
        SymbolicExpression exprIncorrect;

        expr = new Sin(new Constant(1));
        exprCorrect = new Sin(new Constant(1));
        exprIncorrect = new Sin(new Constant(3));

        assertTrue(expr.equals(exprCorrect), "Equal unary expressions are not equal");
        assertTrue(!expr.equals(exprIncorrect), "Unequal unary expressions are equal");
    }

    @Test
    public void testBinaryExpression() {
        SymbolicExpression expr;
        SymbolicExpression exprCorrect;
        SymbolicExpression exprIncorrect;

        expr = new Addition(new Constant(2), new Constant(3));
        exprCorrect = new Addition(new Constant(2), new Constant(3));
        exprIncorrect = new Addition(new Constant(2), new Constant(4));

        assertTrue(expr.equals(exprCorrect), "Equal binary expressions are not equal");
        assertTrue(!expr.equals(exprIncorrect), "Unequal binary expressions are equal");
    }

    @Test
    public void testEqualValueButNotEqualTree() {
        SymbolicExpression expr1 = new Addition(new Constant(2), new Constant(3));
        SymbolicExpression expr2 = new Constant(5);

        assertTrue(!expr1.equals(expr2), "Expressions without identical trees should not be equal");
    }

    @Test
    public void testFunctionDeclaration() {
        LinkedList<Variable> parameters1 = new LinkedList<Variable>();
        parameters1.addLast(new Variable("x"));
        parameters1.addLast(new Variable("y"));
        LinkedList<SymbolicExpression> sequence1 = new LinkedList<SymbolicExpression>();
        sequence1.addLast(new Addition(new Variable("x"), new Variable("y")));
        SymbolicExpression expr1 = new FunctionDeclaration(new Variable("add"), parameters1, new Sequence(sequence1));

        LinkedList<Variable> parameters2 = new LinkedList<Variable>();
        parameters2.addLast(new Variable("x"));
        parameters2.addLast(new Variable("y"));
        LinkedList<SymbolicExpression> sequence2 = new LinkedList<SymbolicExpression>();
        sequence2.addLast(new Addition(new Variable("x"), new Variable("y")));
        SymbolicExpression expr2 = new FunctionDeclaration(new Variable("add"), parameters2, new Sequence(sequence2));

        LinkedList<Variable> parameters3 = new LinkedList<Variable>();
        parameters3.addLast(new Variable("y"));
        parameters3.addLast(new Variable("x"));
        LinkedList<SymbolicExpression> sequence3 = new LinkedList<SymbolicExpression>();
        sequence3.addLast(new Addition(new Variable("y"), new Variable("x")));
        SymbolicExpression expr3 = new FunctionDeclaration(new Variable("add"), parameters3, new Sequence(sequence3));

        assertTrue(expr1.equals(expr2));

        assertFalse(expr1.equals(expr3));

        assertFalse(expr2.equals(expr3));
    }

    @Test
    public void testFunctionCall() {
        LinkedList<SymbolicExpression> arguments1 = new LinkedList<SymbolicExpression>();
        arguments1.addLast(new Constant(3));
        arguments1.addLast(new Constant(2));
        SymbolicExpression expr1 = new FunctionCall(new Variable("add"), arguments1);

        LinkedList<SymbolicExpression> arguments2 = new LinkedList<SymbolicExpression>();
        arguments2.addLast(new Constant(3));
        arguments2.addLast(new Constant(2));
        SymbolicExpression expr2 = new FunctionCall(new Variable("add"), arguments2);

        LinkedList<SymbolicExpression> arguments3 = new LinkedList<SymbolicExpression>();
        arguments3.addLast(new Constant(2));
        arguments3.addLast(new Constant(3));
        SymbolicExpression expr3 = new FunctionCall(new Variable("add"), arguments3);

        assertTrue(expr1.equals(expr2));

        assertFalse(expr1.equals(expr3));

        assertFalse(expr2.equals(expr3));
    }

    @Test
    public void testScope() {
        SymbolicExpression expr1 = new Scope(new Constant(3));
        SymbolicExpression expr2 = new Scope(new Constant(3));
        SymbolicExpression expr3 = new Scope(new Constant(2));

        assertTrue(expr1.equals(expr2));

        assertFalse(expr1.equals(expr3));

        assertFalse(expr2.equals(expr3));
    }

    @Test
    public void testSequence() {
        LinkedList<SymbolicExpression> sequence1 = new LinkedList<SymbolicExpression>();
        sequence1.addLast(new Addition(new Constant(3), new Constant(2)));
        SymbolicExpression expr1 = new Sequence(sequence1);

        LinkedList<SymbolicExpression> sequence2 = new LinkedList<SymbolicExpression>();
        sequence2.addLast(new Addition(new Constant(3), new Constant(2)));
        SymbolicExpression expr2 = new Sequence(sequence2);

        LinkedList<SymbolicExpression> sequence3 = new LinkedList<SymbolicExpression>();
        sequence3.addLast(new Addition(new Constant(3), new Constant(4)));
        SymbolicExpression expr3 = new Sequence(sequence3);

        assertTrue(expr1.equals(expr2));

        assertFalse(expr1.equals(expr3));

        assertFalse(expr2.equals(expr3));
    }
}
