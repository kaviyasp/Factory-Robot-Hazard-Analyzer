import java.util.Scanner;

/**
 * FactoryRobotHazardAnalyzer UC4 – Input Validation Using Conditional Logic
 *
 * This use case introduces validation for robot hazard inputs
 * using if-else conditions. If inputs are invalid, appropriate
 * error messages are displayed. If valid, hazard risk is calculated.
 *
 * @author Developer
 * @version 4.0
 */
public class FactoryRobotHazardAnalyzer {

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

        boolean isValid = true;
        double machineRiskFactor = 0.0;

        // Validate arm precision
        if (armPrecision < 0.0 || armPrecision > 1.0) {
            System.out.println("Error: Arm precision must be 0.0-1.0");
            isValid = false;
        }

        // Validate worker density
        if (workerDensity < 1 || workerDensity > 20) {
            System.out.println("Error: Worker density must be 1-20");
            isValid = false;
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
            isValid = false;
        }

        // Calculate hazard risk only if all inputs are valid
        if (isValid) {
            double hazardRisk =
                    ((1.0 - armPrecision) * 15.0) +
                            (workerDensity * machineRiskFactor);

            System.out.println("Robot Hazard Risk Score: " + hazardRisk);
        }

        scanner.close();
    }
}
