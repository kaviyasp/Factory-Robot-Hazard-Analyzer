import java.util.Scanner;

/**
 * FactoryRobotHazardAnalyzer UC6 – Custom Exception Handling
 *
 * This use case introduces a custom exception (RobotSafetyException)
 * to handle invalid hazard scenarios in a standardized manner.
 *
 * @author Developer
 * @version 6.0
 */
public class FactoryRobotHazardAnalyzer {

    /**
     * Custom exception class for robot safety violations.
     */
    static class RobotSafetyException extends Exception {

        public RobotSafetyException(String message) {
            super(message);
        }
    }

    /**
     * Calculates hazard risk score after validating inputs.
     *
     * @param armPrecision   precision of robot arm
     * @param workerDensity number of workers nearby
     * @param machineryState state of machinery
     * @return calculated hazard risk score
     * @throws RobotSafetyException if any input is invalid
     */
    public static double calculateHazardRisk(double armPrecision,
                                             int workerDensity,
                                             String machineryState)
            throws RobotSafetyException {

        double machineRiskFactor;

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

        // Validate machinery state
        if (machineryState.equals("Worn")) {
            machineRiskFactor = 1.3;
        } else if (machineryState.equals("Faulty")) {
            machineRiskFactor = 2.0;
        } else if (machineryState.equals("Critical")) {
            machineRiskFactor = 3.0;
        } else {
            throw new RobotSafetyException(
                    "Error: Unsupported machinery state");
        }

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

            // Call calculation method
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
