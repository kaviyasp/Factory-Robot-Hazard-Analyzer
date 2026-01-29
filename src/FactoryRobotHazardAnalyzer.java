import java.util.Scanner;

/**
 * FactoryRobotHazardAnalyzer UC7 – Machinery State Risk Mapping
 *
 * This use case refactors machinery state handling by mapping
 * each supported state to a predefined risk factor using
 * structured logic. Unsupported states are handled using
 * a custom exception.
 *
 * @author Developer
 * @version 7.0
 */
public class FactoryRobotHazardAnalyzer {

    /**
     * Custom exception for robot safety violations.
     */
    static class RobotSafetyException extends Exception {

        public RobotSafetyException(String message) {
            super(message);
        }
    }

    /**
     * Returns the risk factor for a given machinery state.
     *
     * @param machineryState the state of the machinery
     * @return corresponding risk factor
     * @throws RobotSafetyException if state is unsupported
     */
    public static double getMachineryRiskFactor(String machineryState)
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

    /**
     * Calculates hazard risk score after validating inputs.
     *
     * @param armPrecision precision of robot arm
     * @param workerDensity number of workers nearby
     * @param machineryState state of machinery
     * @return calculated hazard risk score
     * @throws RobotSafetyException if any input is invalid
     */
    public static double calculateHazardRisk(double armPrecision,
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

        // Get machinery risk factor using structured mapping
        double machineRiskFactor =
                getMachineryRiskFactor(machineryState);

        // Calculate hazard risk
        return ((1.0 - armPrecision) * 15.0) +
                (workerDensity * machineRiskFactor);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            // Read inputs
            System.out.println("Enter Arm Precision (0.0 - 1.0):");
            double armPrecision = scanner.nextDouble();

            System.out.println("Enter Worker Density (1 - 20):");
            int workerDensity = scanner.nextInt();

            scanner.nextLine(); // consume newline

            System.out.println("Enter Machinery State (Worn/Faulty/Critical):");
            String machineryState = scanner.nextLine();

            // Calculate and display hazard risk
            double risk = calculateHazardRisk(
                    armPrecision, workerDensity, machineryState);

            System.out.println("Robot Hazard Risk Score: " + risk);

        } catch (RobotSafetyException e) {
            // Exception prints its own message
            System.out.println(e.getMessage());
        }

        scanner.close();
    }
}
