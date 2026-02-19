package test.dfa;

import fa.dfa.DFA;
import static org.junit.Assert.*;
import org.junit.Test;

public class MyDFATest {

  @Test
public void testSimpleDFA() {
    DFA dfa = new DFA();
    dfa.addSigma('0');
    dfa.addSigma('1');
    dfa.addState("a");
    dfa.addState("b");
    dfa.setStart("a");
    dfa.setFinal("b");
    dfa.addTransition("a", "b", '1');
    dfa.addTransition("a", "a", '0');
    dfa.addTransition("b", "b", '1');
    dfa.addTransition("b", "a", '0');

    assertTrue(dfa.accepts("1"));
    assertTrue(dfa.accepts("101"));
    assertFalse(dfa.accepts("0"));
    assertTrue(dfa.accepts("11")); // fixed
}
}
