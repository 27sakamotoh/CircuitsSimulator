public interface CircuitComponent {

    // returns the component's resistances in ohms
    // used by Circuit to calculate total resistance and current
    double getResistance();

    // returns a description of the component
    String getDisplayInfo();

}
