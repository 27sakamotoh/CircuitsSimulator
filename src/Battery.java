public class Battery {

    // stores the battery's voltage in volts
    // this is the source voltage (EMF) that drives current through the circuit
    private double voltage;

    // creates a Battery with a given voltage
    public Battery(double voltage) {
        this.voltage = voltage;
    }

    // returns the current voltage value
    // called by Circuit.calculateCurrent() to apply Ohm's Law: I = V / R
    public double getVoltage() {
        return voltage;
    }

    // updates the voltage value
    public void setVoltage(double voltage) {
        this.voltage = voltage;
    }
}