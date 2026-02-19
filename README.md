# CS 361 – Project 1: Deterministic Finite Automata (DFA)

## Overview

This project implements a **Deterministic Finite Automaton (DFA)** in Java. The goal was to create a DFA class (`DFA.java`) that can:  

- Store states and the alphabet (Sigma)  
- Set a start state and final states  
- Add transitions between states  
- Simulate input strings to determine acceptance  
- Swap symbols in transitions to produce a new DFA  

We also implemented a `DFAState.java` class that extends an abstract `State` class to represent individual states and their transitions.

---

## How It Works

- `DFA.java` keeps track of all DFA states, the alphabet, and the transition function.  
- `DFAState.java` stores transitions for each state in a `Map<Character, DFAState>`.  
- `accepts(String s)` simulates the DFA on an input string to check if it’s accepted.  
- `swap(char sym1, char sym2)` creates a **copy of the DFA** with two symbols in all transitions swapped.  
- `toString()` outputs the DFA in a consistent format for testing.

The code is fully object-oriented and uses `Set` and `Map` from Java’s Collections API.

---

## How to Compile and Run

### 1. Compile DFA classes and test files

From the project root (`CS-361-P1`) in **Git Bash or terminal**:

```bash
javac -cp ".;libs/junit-4.13.2.jar;libs/hamcrest-core-1.3.jar" fa/*.java fa/dfa/*.java test/dfa/*.java

Run the provided jUnit tests
java -cp ".;libs/junit-4.13.2.jar;libs/hamcrest-core-1.3.jar" org.junit.runner.JUnitCore test.dfa.DFATest

You  should see output like:
JUnit version 4.13.2
......
OK (18 tests)


You can also create yoyur own test file I made one titled MyDFATest.java and created a simple test in there to see if my logic worked 100%