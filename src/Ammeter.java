public class Ammeter implements CircuitComponent{

    // creates an Ammeter with no parameters
    // an ideal ammeter has no adjustable properties
    public Ammeter() {}

    // always returns 0.0
    // an ideal ammeter has zero resistance so it doesn't affect the circuit
    @Override
    public double getResistance() {
        return 0;
    }

    @Override
    public String getDisplayInfo() {
        return "Ammeter";
    }

}
