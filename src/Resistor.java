public class Resistor implements CircuitComponent{

    // stores the resistance value in ohms
    // set at construction and adjustable via setResistance()
    private double resistance;

    // creates a Resistor with a given resistance value
    public Resistor(double resistance) {
        this.resistance = resistance;
    }

    // updates the resistance value
    public void setResistance(double resistance) {
        this.resistance = resistance;
    }

    // returns the resistance value
    // called by Circuit.calculateTotalResistance() to sum up all resistances
    @Override
    public double getResistance() {
        return resistance;
    }

    // returns a display string with the resistance value
    @Override
    public String getDisplayInfo() {
        return "Resistor: " + resistance + " Ω";
    }

}
