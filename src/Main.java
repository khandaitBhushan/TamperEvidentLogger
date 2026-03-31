import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Log");
            System.out.println("2. Verify Logs");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Event Type: ");
                    String type = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();

                    LoggerSystem.addLog(type, desc);
                    break;

                case 2:
                    LoggerSystem.verifyLogs();
                    break;

                case 3:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}