package fa.dfa;
import fa.State;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents a single state in a DFA.
 * Stores transitions for this state.
 * 
 * @author Tristin Watkins
 */
public class DFAState extends State {

    // Maps symbol → destination state
    private Map<Character, DFAState> transitions;

    /**
     * Constructor
     * @param name name of state
     */
    public DFAState(String name) {
        super(name);
        transitions = new HashMap<>();
    }

    /**
     * Adds a transition from this state on a symbol
     * @param symbol input character
     * @param state destination state
     */
    public void addTransition(char symbol, DFAState state) {
        transitions.put(symbol, state);
    }

    /**
     * Gets the transition state for a symbol
     * @param symbol input character
     * @return destination state or null
     */
    public DFAState getTransition(char symbol) {
        return transitions.get(symbol);
    }

    /**
     * Returns all transitions for this state
     * @return transition map
     */
    public Map<Character, DFAState> getTransitions() {
        return transitions;
    }
}
