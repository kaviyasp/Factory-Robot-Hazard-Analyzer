import java.util.Scanner;

/**
 * FactoryRobotHazardAnalyzer UC3 – Calculate Hazard Risk Score (No Validation)
 *
 * This use case calculates and displays the hazard risk score
 * based on arm precision, worker density, and machinery state.
 * Inputs are assumed to be valid.
 *
 * @author Developer
 * @version 3.0
 */
public class FactoryRobotHazardAnalyzer {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Read inputs
        System.out.println("Enter Arm Precision:");
        double armPrecision = scanner.nextDouble();

        System.out.println("Enter Worker Density:");
        int workerDensity = scanner.nextInt();

        scanner.nextLine(); // consume newline

        System.out.println("Enter Machinery State:");
        String machineryState = scanner.nextLine();

        // Determine machine risk factor
        double machineRiskFactor = 0.0;

        if (machineryState.equals("Worn")) {
            machineRiskFactor = 1.3;
        } else if (machineryState.equals("Faulty")) {
            machineRiskFactor = 2.0;
        } else if (machineryState.equals("Critical")) {
            machineRiskFactor = 3.0;
        }

        // Calculate hazard risk score
        double hazardRisk =
                ((1.0 - armPrecision) * 15.0) +
                        (workerDensity * machineRiskFactor);

        // Display result
        System.out.println("Robot Hazard Risk Score: " + hazardRisk);

        scanner.close();
    }
}
