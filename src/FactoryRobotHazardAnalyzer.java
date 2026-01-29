import java.util.Scanner;

/**
 * FactoryRobotHazardAnalyzer UC8 – Modular OOPS-Compliant Application
 *
 * Acts as the entry point of the application.
 * Handles user interaction and delegates business logic.
 *
 * @author Developer
 * @version 8.0
 */
public class FactoryRobotHazardAnalyzer {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            // Collect inputs
            System.out.println("Enter Arm Precision (0.0 - 1.0):");
            double armPrecision = scanner.nextDouble();

            System.out.println("Enter Worker Density (1 - 20):");
            int workerDensity = scanner.nextInt();

            scanner.nextLine(); // consume newline

            System.out.println("Enter Machinery State (Worn/Faulty/Critical):");
            String machineryState = scanner.nextLine();

            // Delegate business logic
            RobotHazardAuditor auditor = new RobotHazardAuditor();
            double risk = auditor.calculateHazardRisk(
                    armPrecision, workerDensity, machineryState);

            // Display result
            System.out.println("Robot Hazard Risk Score: " + risk);

        } catch (RobotSafetyException e) {
            // Exception handles its own message
            System.out.println(e.getMessage());
        }

        scanner.close();
    }
}
