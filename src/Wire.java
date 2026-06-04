public class Wire implements CircuitComponent{

    // creates a Wire with no parameters
    // a wire has no adjustable properties, always has 0 resistance
    public Wire() {}

    // always returns 0.0
    // a wire contributes no resistance to the circuit
    @Override
    public double getResistance() {
        return 0.0;
    }

    // returns a display string
    @Override
    public String getDisplayInfo() {
        return "Wire (0 Ω)";
    }

}
