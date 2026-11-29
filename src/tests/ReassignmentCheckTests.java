package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.ioopm.calculator.ast.*;

public class ReassignmentCheckTests {
    
    @Test
    public void testConditional() {
        EvaluationVisitor visitor = new EvaluationVisitor();
        Assignment x3 = new Assignment(new Constant(3), new Variable("x"));
        Scope scope1 = new Scope(new Addition(new Assignment(new Constant(0), new Variable("x")), x3));

        Conditional cond1 = new Conditional(new Constant(3), new Constant(5), "<", new Scope(x3), new Scope(x3));
        Conditional cond2 = new Conditional(new Constant(3), new Constant(5), "<", scope1, new Scope(x3));

        assertTrue(visitor.checkReassignment(cond1));
        assertFalse(visitor.checkReassignment(cond2));
    }

    @Test
    public void testScope() {
        EvaluationVisitor visitor = new EvaluationVisitor();

        Assignment x1 = new Assignment(new Constant(1), new Variable("x"));
        Assignment x2 = new Assignment(new Constant(2), new Variable("x"));
        Assignment z3 = new Assignment(new Constant(3), new Variable("z"));
        Addition add = new Addition(x1, x2);
        Addition sub = new Addition(x1, z3);

        Scope scope1 = new Scope(add);
        Scope scope2 = new Scope(sub);

        assertFalse(visitor.checkReassignment(scope1));
        assertTrue(visitor.checkReassignment(scope2));
    }
}
