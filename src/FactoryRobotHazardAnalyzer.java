import java.util.Scanner;

/**
 * FactoryRobotHazardAnalyzer UC2 – Accept Robot Hazard Inputs
 *
 * This use case accepts hazard-related inputs from the user,
 * including arm precision, worker density, and machinery state,
 * and echoes the entered values to the console.
 *
 * @author Developer
 * @version 2.0
 */
public class FactoryRobotHazardAnalyzer {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Read arm precision
        System.out.println("Enter Arm Precision:");
        double armPrecision = scanner.nextDouble();

        // Read worker density
        System.out.println("Enter Worker Density:");
        int workerDensity = scanner.nextInt();

        // Consume newline
        scanner.nextLine();

        // Read machinery state
        System.out.println("Enter Machinery State:");
        String machineryState = scanner.nextLine();

        // Echo inputs
        System.out.println("Arm Precision: " + armPrecision);
        System.out.println("Worker Density: " + workerDensity);
        System.out.println("Machinery State: " + machineryState);

        scanner.close();
    }
}
