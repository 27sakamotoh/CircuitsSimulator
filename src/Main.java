//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    // instantiates a circuit with a 12 volt battery and 4 slots
    Circuit circuit = new Circuit(12.0, 4);
    circuit.getSwitch().toggle();

    circuit.getSlots().get(0).setComponent(new Resistor(250));

    ParallelBranch parallel = new ParallelBranch();
    CircuitSlot b1 = new CircuitSlot("Branch 1");
    CircuitSlot b2 = new CircuitSlot("Branch 2");
    CircuitSlot b3 = new CircuitSlot("Branch 3");
    b1.setComponent(new Resistor(200));
    b2.setComponent(new Resistor(500));
    b3.setComponent(new Capacitor(100));
    parallel.addBranch(b1);
    parallel.addBranch(b2);
    parallel.addBranch(b3);
    circuit.getSlots().get(1).setComponent(parallel);
    circuit.getSlots().get(2).setComponent(new Ammeter());

    // calculates and prints out the voltage, total resistance, and current of the circuit
    System.out.println("Voltage: " + circuit.getBattery().getVoltage() + "V");
    System.out.println("R_total: " + circuit.calculateTotalResistance() + " Ω");
    System.out.println("Current: " + circuit.calculateCurrent() + " A");

    // prints out the display information and voltage across Slot 1
    CircuitSlot slot1 = circuit.getSlots().get(0);
    System.out.println(slot1.getLabel() + ": " + slot1.getComponent().getDisplayInfo()
            + " | V = " + circuit.getVoltageAcross(slot1) + "V");

    CircuitSlot slot2 = circuit.getSlots().get(1);
    System.out.println(slot2.getLabel() + ": " + slot2.getComponent().getDisplayInfo()
            + " | V = " + circuit.getVoltageAcross(slot2) + "V");

    CircuitSlot slot3 = circuit.getSlots().get(2);
    System.out.println(slot3.getLabel() + ": " + slot3.getComponent().getDisplayInfo()
            + " | V = " + circuit.getVoltageAcross(slot3) + "V");

    CircuitSlot slot4 = circuit.getSlots().get(3);
    System.out.println(slot4.getLabel() + ": " + slot4.getComponent().getDisplayInfo()
            + " | V = " + circuit.getVoltageAcross(slot4) + "V");
}
