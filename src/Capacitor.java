public class Capacitor implements CircuitComponent{

    // stores the capacitance value in microfarads (μF)
    // set at construction and adjustable via setCapacitance()
    private double capacitance;

    // creates a Capacitor with a given capacitance value
    public Capacitor(double capacitance) {
        this.capacitance = capacitance;
    }

    // returns the capacitance value
    // used by getCharge() to calculate how much charge is stored
    public double getCapacitance() {
        return capacitance;
    }

    // updates the capacitance value
    public void setCapacitance(double capacitance) {
        this.capacitance = capacitance;
    }

    // returns effectively infinite resistance
    // in DC steady-state a capacitor fully blocks current (acts as open circuit)
    @Override
    public double getResistance() {
        return Double.MAX_VALUE;
    }

    // returns a display string with the capacitance value
    @Override
    public String getDisplayInfo() {
        return "Capacitance: " + capacitance + " μF";
    }

}
