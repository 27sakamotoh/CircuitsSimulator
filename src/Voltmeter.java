public class Voltmeter implements CircuitComponent{

    // creates a Voltmeter with no parameters
    // an ideal voltmeter has no adjustable properties
    public Voltmeter() {}

    // returns effectively infinite resistance
    // an ideal voltmeter draws no current, so it uses Double.MAX_VALUE
    // to represent infinite resistance without breaking division in Circuit
    @Override
    public double getResistance() {
        return Double.MAX_VALUE;
    }

    @Override
    public String getDisplayInfo() {
        return "Voltmeter";
    }

}
