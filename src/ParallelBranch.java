import java.util.ArrayList;

public class ParallelBranch implements CircuitComponent {

    // list of slots making up each parallel branch
    // each branch is its own CircuitSlot with its own component
    private ArrayList<CircuitSlot> branches;

    // starts with an empty list of branches
    public ParallelBranch() {
        this.branches = new ArrayList<>();
    }

    // adds a new branch slot to the parallel section
    // called during circuit setup when user configures the parallel section
    public void addBranch(CircuitSlot slot) {
        branches.add(slot);
    }

    // returns the list of all branch slots
    public ArrayList<CircuitSlot> getBranches() {
        return branches;
    }

    // calculates equivalent parallel resistance using 1/R = 1/R1 + 1/R2 + ...
    // branches with MAX_VALUE resistance (voltmeter/capacitor) contribute 0 resistance and are skipped
    @Override
    public double getResistance() {
        double inverseSum = 0;
        for (CircuitSlot branch : branches) {
            double r = branch.getComponent().getResistance();
            if (r == 0) {
                return 0; // short circuit — entire parallel resistance is 0
            }
            if (r == Double.MAX_VALUE) {
                continue; // open branch — skip it, others still carry current (used continue)
            }
            inverseSum += 1.0 / r;
        }
        if (inverseSum == 0) {
            // all slots were skipped because of infinite resistance which means the branch is open
            return Double.MAX_VALUE;
        }
        return 1.0 / inverseSum;
    }

    // calculates current through one specific branch using I = V / R
    // takes the voltage across the whole parallel section as input
    // returns 0 for open-circuit branches (voltmeter/capacitor)
    public double getCurrentThroughBranch(CircuitSlot branch, double voltageAcross) {
        double r = branch.getComponent().getResistance();
        if (r == Double.MAX_VALUE || r == 0) {
            return 0;
        }
        return voltageAcross / r;
    }

    // returns a summary showing all branches and equivalent resistance
    @Override
    public String getDisplayInfo() {
        double r = getResistance();

        String rDisplay = (r == Double.MAX_VALUE) ? "Open" : r + " Ω"; // ternery operator

        String result = "Parallel Branch (R_eq = " + rDisplay + ")";

        return result;
    }
}