/**
 * RobotHazardAuditor
 *
 * Handles validation and hazard risk calculation logic.
 * Follows Single Responsibility Principle.
 */
public class RobotHazardAuditor {

    /**
     * Calculates hazard risk score after validating inputs.
     *
     * @param armPrecision   robot arm precision
     * @param workerDensity number of workers nearby
     * @param machineryState machinery condition
     * @return hazard risk score
     * @throws RobotSafetyException for invalid inputs
     */
    public double calculateHazardRisk(double armPrecision,
                                      int workerDensity,
                                      String machineryState)
            throws RobotSafetyException {

        // Validate arm precision
        if (armPrecision < 0.0 || armPrecision > 1.0) {
            throw new RobotSafetyException(
                    "Error: Arm precision must be 0.0-1.0");
        }

        // Validate worker density
        if (workerDensity < 1 || workerDensity > 20) {
            throw new RobotSafetyException(
                    "Error: Worker density must be 1-20");
        }

        // Map machinery state to risk factor
        double machineRiskFactor = getMachineryRiskFactor(machineryState);

        // Hazard risk calculation
        return ((1.0 - armPrecision) * 15.0)
                + (workerDensity * machineRiskFactor);
    }

    /**
     * Maps machinery state to risk factor.
     *
     * @param machineryState machinery condition
     * @return risk factor
     * @throws RobotSafetyException if state unsupported
     */
    private double getMachineryRiskFactor(String machineryState)
            throws RobotSafetyException {

        if (machineryState.equals("Worn")) {
            return 1.3;
        } else if (machineryState.equals("Faulty")) {
            return 2.0;
        } else if (machineryState.equals("Critical")) {
            return 3.0;
        } else {
            throw new RobotSafetyException(
                    "Error: Unsupported machinery state");
        }
    }
}
