import java.util.ArrayList;

public class Circuit {

    // the battery powering this circuit
    // holds the source voltage used in all current calculations
    private Battery battery;

    // the switch controlling whether current can flow
    // if open, calculateTotalResistance() returns infinity immediately
    private CircuitSwitch circuitSwitch;

    // ordered list of all component slots in the circuit
    // ArrayList chosen so slots can be iterated in series order
    private ArrayList<CircuitSlot> slots;

    // builds a circuit with a given voltage and number of slots
    // automatically creates and labels each slot (Slot 1, Slot 2)
    public Circuit(double voltage, int numSlots) {
        this.battery = new Battery(voltage);
        this.circuitSwitch = new CircuitSwitch(false);
        this.slots = new ArrayList<>();

        for (int i = 0; i < numSlots; i++) {
            slots.add(new CircuitSlot("Slot " + (1 + i)));
        }
    }

    // calculates and returns the total series resistance in ohms
    // Loops through all slots, adding each component's resistance
    // returns Double.MAX_VALUE immediately if switch is open or any slot blocks current
    public double calculateTotalResistance() {
        if (!circuitSwitch.isClosed()) {
            return Double.MAX_VALUE;
        }

        double total = 0;
        for (CircuitSlot slot : slots) {
            double r = slot.getComponent().getResistance();
            if (r == Double.MAX_VALUE) {
                return Double.MAX_VALUE;
            }
            total += r;
        }
        return total;
    }

    // calculates and returns the current in amps using Ohm's Law (I = V / R)
    // returns 0 if the circuit is open or total resistance is 0 (prevents division errors)
    public double calculateCurrent() {
        double r = calculateTotalResistance();
        if (r == Double.MAX_VALUE) {
            return 0;
        }
        if (r == 0) {
            return Double.MAX_VALUE;
        }
        return battery.getVoltage() / r;
    }

    // calculates and returns voltage across one specific slot using V = I * R
    // takes a CircuitSlot as input and uses the circuit's current for the calculation
    public double getVoltageAcross(CircuitSlot slot) {
        double current = calculateCurrent();
        return current * slot.getComponent().getResistance();
    }

    // returns the Battery object
    public Battery getBattery() {
        return battery;
    }

    // returns the CircuitSwitch object
    public CircuitSwitch getSwitch() {
        return circuitSwitch;
    }

    // returns the full list of slots
    public ArrayList<CircuitSlot> getSlots() {
        return slots;
    }
}