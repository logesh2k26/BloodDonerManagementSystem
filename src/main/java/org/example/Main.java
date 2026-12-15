
package org.example;

import Admin.AdminDashboard;
import DAO.AdminDAO;
import Model.Admin;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AdminDAO adminDAO = new AdminDAO();

        System.out.println("==================================");
        System.out.println("   BLOOD BANK MANAGEMENT SYSTEM");
        System.out.println("==================================");

        System.out.println("\n          ADMIN LOGIN");

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        Admin admin = adminDAO.loginAdmin(username, password);

        if (admin != null) {

            System.out.println("\nLogin Successful!");
            System.out.println("Welcome, " + admin.getUsername());

            AdminDashboard dashboard = new AdminDashboard();
            dashboard.showDashboard(sc);

        } else {
            System.out.println("\nInvalid Username or Password!");
        }

        sc.close();
    }
}
