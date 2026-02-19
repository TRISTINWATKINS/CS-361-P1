package fa.dfa;

import fa.State;
// import fa.FAInterface;
import java.util.*;

/**
 * Implementation of a Deterministic Finite Automaton (DFA)
 * 
 * @author Tristin Watkins
 */
public class DFA implements DFAInterface {

    private Set<DFAState> states;
    private Set<Character> sigma;
    private DFAState startState;
    private Set<DFAState> finalStates;

    public DFA() {
        states = new LinkedHashSet<>();
        sigma = new LinkedHashSet<>();
        finalStates = new LinkedHashSet<>();
    }

    @Override
    public State getState(String name) {
        for (DFAState s : states) {
            if (s.getName().equals(name))
                return s;
        }
        return null;
    }

    @Override
    public boolean addState(String name) {
        if (getState(name) != null)
            return false;

        states.add(new DFAState(name));
        return true;
    }

    @Override
    public void addSigma(char symbol) {
        sigma.add(symbol);
    }

    @Override
    public boolean setStart(String name) {
        DFAState s = (DFAState) getState(name);
        if (s == null)
            return false;

        startState = s;
        return true;
    }

    @Override
    public boolean setFinal(String name) {
        DFAState s = (DFAState) getState(name);
        if (s == null)
            return false;

        finalStates.add(s);
        return true;
    }

    @Override
    public boolean addTransition(String from, String to, char symbol) {

        DFAState fromState = (DFAState) getState(from);
        DFAState toState = (DFAState) getState(to);

        if (fromState == null || toState == null)
            return false;

        if (!sigma.contains(symbol))
            return false;

        fromState.addTransition(symbol, toState);
        return true;
    }

    @Override
    public boolean accepts(String input) {

        if (startState == null)
            return false;

        if (input.equals("e"))
            return finalStates.contains(startState);

        DFAState current = startState;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (!sigma.contains(c))
                return false;

            current = current.getTransition(c);

            if (current == null)
                return false;
        }

        return finalStates.contains(current);
    }

    @Override
    public DFA swap(char symb1, char symb2) {

        DFA newDFA = new DFA();

        // copy sigma
        for (char c : sigma)
            newDFA.addSigma(c);

        // copy states
        for (DFAState s : states)
            newDFA.addState(s.getName());

        // copy start
        if (startState != null)
            newDFA.setStart(startState.getName());

        // copy finals
        for (DFAState f : finalStates)
            newDFA.setFinal(f.getName());

        // copy transitions (swap symbols)
        for (DFAState s : states) {
            for (char c : sigma) {

                DFAState dest = s.getTransition(c);

                if (dest != null) {

                    char newSymbol = c;

                    if (c == symb1)
                        newSymbol = symb2;
                    else if (c == symb2)
                        newSymbol = symb1;

                    newDFA.addTransition(
                            s.getName(),
                            dest.getName(),
                            newSymbol);
                }
            }
        }

        return newDFA;
    }

    @Override
    public Set<Character> getSigma() {
        return sigma;
    }

    @Override
    public boolean isFinal(String name) {
        DFAState s = (DFAState) getState(name);
        if (s == null)
            return false;
        return finalStates.contains(s);
    }

    @Override
    public boolean isStart(String name) {
        DFAState s = (DFAState) getState(name);
        if (s == null)
            return false;
        return s.equals(startState);
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        // Q
        sb.append("Q = { ");
        for (DFAState s : states)
            sb.append(s.getName()).append(" ");
        sb.append("}\n");

        // Sigma
        sb.append("Sigma = { ");
        for (char c : sigma)
            sb.append(c).append(" ");
        sb.append("}\n");

        // delta
        sb.append("delta =\n");

        // header row
        for (char c : sigma)
            sb.append(c).append(" ");
        sb.append("\n");

        // transition rows
        for (DFAState s : states) {
            sb.append(s.getName()).append(" ");
            for (char c : sigma) {
                DFAState dest = s.getTransition(c);
                if (dest != null)
                    sb.append(dest.getName());
                sb.append(" ");
            }
            sb.append("\n");
        }

        // start state
        sb.append("q0 = ");
        if (startState != null)
            sb.append(startState.getName());
        sb.append("\n");

        // final states
        sb.append("F = { ");
        for (DFAState f : finalStates)
            sb.append(f.getName()).append(" ");
        sb.append("}");

        return sb.toString();
    }
}
