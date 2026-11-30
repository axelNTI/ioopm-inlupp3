package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.LinkedList;

import org.junit.jupiter.api.*;

import org.ioopm.calculator.ast.*;

public class ToStringTests {

    @Test
    public void testAtomExpression() {
        SymbolicExpression actual;
        String expected;

        actual = new Constant(7734);
        expected = "7734.0";

        assertEquals(expected, actual.toString());

        actual = new Variable("x");
        expected = "x";

        assertEquals(expected, actual.toString());

        actual = new NamedConstant("Answer", 42.0);
        expected = "Answer";

        assertEquals(expected, actual.toString());
    }

    @Test
    public void testUnaryExpression() {
        SymbolicExpression actual;
        String expected;

        actual = new Sin(new Constant(4859));
        expected = "Sin( 4859.0 )";

        assertEquals(expected, actual.toString());

        actual = new Cos(new Constant(3234));
        expected = "Cos( 3234.0 )";

        assertEquals(expected, actual.toString());

        actual = new Exp(new Constant(1589));
        expected = "Exp( 1589.0 )";

        assertEquals(expected, actual.toString());

        actual = new Log(new Constant(1648));
        expected = "Log( 1648.0 )";

        assertEquals(expected, actual.toString());

        actual = new Negation(new Constant(1916));
        expected = "-1916.0";

        assertEquals(expected, actual.toString());
    }

    @Test
    public void testBinaryExpression() {
        SymbolicExpression actual;
        String expected;

        actual = new Addition(new Constant(1), new Constant(2));
        expected = "1.0 + 2.0";

        assertEquals(expected, actual.toString());

        actual = new Subtraction(new Constant(5), new Constant(2));
        expected = "5.0 - 2.0";

        assertEquals(expected, actual.toString());

        actual = new Multiplication(new Constant(5), new Constant(6));
        expected = "5.0 * 6.0";

        assertEquals(expected, actual.toString());

        actual = new Division(new Constant(15), new Constant(3));
        expected = "15.0 / 3.0";

        assertEquals(expected, actual.toString());

        actual = new Assignment(new Constant(10), new Variable("x"));
        expected = "10.0 = x";

        assertEquals(expected, actual.toString());
    }

    @Test
    public void testNestedExpression() {
        SymbolicExpression actual;
        String expected;

        actual = new Division(
                new Addition(new Constant(3), new Constant(2)),
                new Multiplication(new Constant(2), new Constant(3)));

        expected = "( 3.0 + 2.0 ) / ( 2.0 * 3.0 )";

        assertEquals(expected, actual.toString());

        actual = new Negation(new Addition(new Constant(2), new Constant(3)));

        expected = "-( 2.0 + 3.0 )";

        assertEquals(expected, actual.toString());
    }

    @Test
    public void testScope() {
        SymbolicExpression actual;
        String expected;

        actual = new Scope(new Constant(3));

        expected = "3.0";

        assertEquals(expected, actual.toString());
    }

    @Test
    public void testConditional() {
        SymbolicExpression actual;
        String expected;

        actual = new Conditional(
                new Constant(3),
                new Constant(1),
                ">",
                new Scope(new Constant(3)),
                new Scope(new Constant(1)));

        expected = "if 3.0 > 1.0 { 3.0 } else { 1.0 }";

        assertEquals(expected, actual.toString());
    }

    @Test
    public void testFunction() {
        SymbolicExpression actual;
        String expected;

        LinkedList<Variable> parameters = new LinkedList<Variable>();
        parameters.addLast(new Variable("x"));
        parameters.addLast(new Variable("y"));
        LinkedList<SymbolicExpression> sequence = new LinkedList<SymbolicExpression>();
        sequence.addLast(new Addition(new Variable("x"), new Variable("y")));
        actual = new FunctionDeclaration(new Variable("add"), parameters, new Sequence(sequence));

        expected = "add(x, y)";

        assertEquals(expected, actual.toString());

        LinkedList<SymbolicExpression> arguments = new LinkedList<SymbolicExpression>();
        arguments.addLast(new Constant(3));
        arguments.addLast(new Constant(2));
        actual = new FunctionCall(new Variable("add"), arguments);

        expected = "add(3.0, 2.0)";

        assertEquals(expected, actual.toString());
    }
}
