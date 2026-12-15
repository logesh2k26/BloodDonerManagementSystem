
package Admin;

import java.util.Scanner;

public class AdminDashboard {

    public void showDashboard(Scanner sc) {

        int choice=0;

        do {
            System.out.println("\n==================================");
            System.out.println("        ADMIN DASHBOARD");
            System.out.println("==================================");

            System.out.println("1. View All Donors");
            System.out.println("2. Update Donor Details");
            System.out.println("3. Delete Donor Records");
            System.out.println("4. Add Blood Stock");
            System.out.println("5. Update Blood Stock");
            System.out.println("6. View Blood Stock");
            System.out.println("7. View All Blood Requests");
            System.out.println("8. Approve Blood Request");
            System.out.println("9. Reject Blood Request");
            System.out.println("10. Logout");

            System.out.print("\nEnter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("View All Donors - Coming Next");
                    break;

                case 2:
                    System.out.println("Update Donor Details - Coming Next");
                    break;

                case 3:
                    System.out.println("Delete Donor Records - Coming Next");
                    break;

                case 4:
                    System.out.println("Add Blood Stock - Coming Next");
                    break;

                case 5:
                    System.out.println("Update Blood Stock - Coming Next");
                    break;

                case 6:
                    System.out.println("View Blood Stock - Coming Next");
                    break;

                case 7:
                    System.out.println("View Blood Requests - Coming Next");
                    break;

                case 8:
                    System.out.println("Approve Blood Request - Coming Next");
                    break;

                case 9:
                    System.out.println("Reject Blood Request - Coming Next");
                    break;

                case 10:
                    System.out.println("Admin Logged Out Successfully!");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 10);
    }
}
