import java.util.Scanner;

/**
 * FactoryRobotHazardAnalyzer UC5 – Refactor Validation into a Separate Method
 *
 * This use case refactors the hazard calculation and validation logic
 * into a separate method, keeping the main method minimal and clean.
 *
 * @author Developer
 * @version 5.0
 */
public class FactoryRobotHazardAnalyzer {

    /**
     * Calculates the hazard risk score after validating inputs.
     *
     * @param armPrecision precision of robot arm
     * @param workerDensity number of workers nearby
     * @param machineryState state of machinery
     * @return calculated hazard risk score
     */
    public static double calculateHazardRisk(double armPrecision,
                                             int workerDensity,
                                             String machineryState) {

        double machineRiskFactor = 0.0;

        // Validate arm precision
        if (armPrecision < 0.0 || armPrecision > 1.0) {
            System.out.println("Error: Arm precision must be 0.0-1.0");
            return -1;
        }

        // Validate worker density
        if (workerDensity < 1 || workerDensity > 20) {
            System.out.println("Error: Worker density must be 1-20");
            return -1;
        }

        // Validate machinery state
        if (machineryState.equals("Worn")) {
            machineRiskFactor = 1.3;
        } else if (machineryState.equals("Faulty")) {
            machineRiskFactor = 2.0;
        } else if (machineryState.equals("Critical")) {
            machineRiskFactor = 3.0;
        } else {
            System.out.println("Error: Unsupported machinery state");
            return -1;
        }

        // Calculate hazard risk
        return ((1.0 - armPrecision) * 15.0) +
                (workerDensity * machineRiskFactor);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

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

        // Print result if valid
        if (risk != -1) {
            System.out.println("Robot Hazard Risk Score: " + risk);
        }

        scanner.close();
    }
}
