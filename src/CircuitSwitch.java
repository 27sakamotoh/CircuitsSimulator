public class CircuitSwitch {

    // tracks whether the switch is closed (true) or open (false)
    // closed = current can flow
    // open = circuit is broken, no current flows
    private boolean closed;

    // creates a switch with a given initial state
    public CircuitSwitch(boolean closed) {
        this.closed = closed;
    }

    // returns true if the switch is closed
    // called by Circuit.calculateTotalResistance() — if open, resistance is infinite
    public boolean isClosed() {
        return closed;
    }

    // flips the switch between open and closed
    public void toggle() {
        closed = !closed;
    }

    // returns a display string showing switch state
    // uses ternary operator
    public String getDisplayInfo() {
        return closed ? "Switch: CLOSED" : "Switch: OPEN";
    }
}