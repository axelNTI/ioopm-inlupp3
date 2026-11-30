package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.ioopm.calculator.ast.*;

public class NamedConstantCheckTests {
    
    @Test
    public void testConditional() {
        EvaluationVisitor visitor = new EvaluationVisitor();

        SymbolicExpression x = new Variable("x");
        SymbolicExpression y = new Variable("y");

        Scope scope1 = new Scope(new Assignment(new Constant(3), new NamedConstant("pi", Math.PI)));
        Scope scope2 = new Scope(new Addition(x, y));
        Scope scope3 = new Scope(new Subtraction(x, y));
        Scope scope4 = new Scope(new Addition(new Assignment(new Constant(4), x), new Assignment(new Constant(5), x)));

        Conditional cond1 = new Conditional(new Constant(3), new Constant(10), "<", scope1, scope2);
        Conditional cond2 = new Conditional(new Constant(3), new Constant(10), ">", scope1, scope2);
        Conditional cond3 = new Conditional(new Constant(3), new Constant(10), "<", scope2, scope3);
        Conditional cond4 = new Conditional(new Constant(3), new Constant(10), ">", scope4, scope2);

        assertFalse(visitor.check(cond1));
        assertFalse(visitor.check(cond2));
        assertTrue(visitor.check(cond3));
        assertTrue(visitor.check(cond4));
    }
}
