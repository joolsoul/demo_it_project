public class ProductionLineCalculator {

    public double calculateLineProductivity(double qSut, double t) {
        return qSut / (2 * t);
    }

    public double calculateTestLineProductivity(double rTl, double aT) {
        return rTl * (aT / 100);
    }

    public double calculateFarshLineProductivity(double rTl, double aF) {
        return rTl * (aF / 100);
    }

    public int calculateMachineCount(double rTl, double rMachine) {
        return (int) Math.ceil(rTl / rMachine);
    }
}
