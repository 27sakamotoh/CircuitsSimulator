public class CircuitSlot {

    // stores the label for this slot
    private String label;

    // stores whichever component is currently in this slot
    // declared as the interface type
    // allowed to hold an instance of any class that implements CircuitComponent
    private CircuitComponent component;

    // creates a slot with a label
    // wire is the default CircuitComponent because an empty slot should allow current to flow normally
    public CircuitSlot(String label) {
        this.label = label;
        this.component = new Wire();
    }

    // swaps in a new component for this slot
    public void setComponent(CircuitComponent component) {
        this.component = component;
    }

    // returns whatever component is in this slot
    // called by Circuit to get each slot's resistance during the calculation
    public CircuitComponent getComponent() {
        return component;
    }

    // returns the label for this slot
    public String getLabel() {
        return label;
    }
}