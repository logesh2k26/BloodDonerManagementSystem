
package Donor;

import java.util.ArrayList;
import java.util.Scanner;

public class DonorModule {

    private final Scanner in = new Scanner(System.in);
    private Donor donor;

    public static void main(String[] args) {
        DonorModule module = new DonorModule();
        module.displayMenu();
    }

    // MAIN PORTAL
    public void displayMenu() {
        int choice;

        do {
            System.out.println("\n===== DONOR MANAGEMENT PORTAL =====");
            System.out.println("1: DONOR REGISTRATION");
            System.out.println("2: DONOR LOGIN");
            System.out.println("3: EXIT");

            choice = readMenuChoice();

            switch (choice) {
                case 1:
                    registerDonor();
                    break;
                case 2:
                    donorLogin();
                    break;
                case 3:
                    System.out.println("Thank you for using the portal!");
                    break;
                default:
                    System.out.println("INVALID REQUEST!");
            }

        } while (choice != 3);
    }

    // READ MENU CHOICE
    private int readMenuChoice() {
        while (true) {
            System.out.print("Enter your option: ");

            try {
                return Integer.parseInt(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    // VALIDATE AGE
    private int readValidAge() {
        while (true) {
            System.out.println("Enter your age:");

            try {
                int age = Integer.parseInt(in.nextLine().trim());

                if (age >= 18 && age <= 65) {
                    return age;
                }

                System.out.println("Age must be between 18 and 65.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid age! Enter a number.");
            }
        }
    }

    // VALIDATE GENDER
    private String readValidGender() {
        while (true) {
            System.out.println("Enter your Gender:");
            String gender = in.nextLine().trim();

            if (gender.equalsIgnoreCase("Male") ||
                    gender.equalsIgnoreCase("Female") ||
                    gender.equalsIgnoreCase("Other")) {
                return gender;
            }

            System.out.println("Enter Male, Female or Other.");
        }
    }

    // VALIDATE BLOOD GROUP
    private String readValidBloodGroup() {
        while (true) {
            System.out.println("Enter your Blood Group:");
            String bloodGroup = in.nextLine().trim().toUpperCase();

            if (bloodGroup.matches("A\\+|A-|B\\+|B-|AB\\+|AB-|O\\+|O-")) {
                return bloodGroup;
            }

            System.out.println("Enter a valid blood group.");
        }
    }

    // VALIDATE PHONE NUMBER
    private String readValidPhoneNumber() {
        while (true) {
            System.out.println("Enter your Phone Number:");
            String phoneNumber = in.nextLine().trim();

            if (phoneNumber.matches("[6-9][0-9]{9}")) {
                return phoneNumber;
            }

            System.out.println("Enter a valid 10-digit Indian phone number.");
        }
    }

    // VALIDATE ADDRESS
    private String readValidAddress() {
        while (true) {
            System.out.println("Enter your Address:");
            String address = in.nextLine().trim();

            if (!address.isEmpty()) {
                return address;
            }

            System.out.println("Address cannot be empty!");
        }
    }

    // VALIDATE PASSWORD
    private String readValidPassword() {
        while (true) {
            System.out.println("Enter the Password:");
            String password = in.nextLine();

            if (password.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9]).{8,}")) {
                return password;
            }

            System.out.println("Weak password!");
            System.out.println(
                    "Password must contain at least 8 characters, " +
                            "one uppercase letter, one lowercase letter and one digit."
            );
        }
    }

    // DONOR REGISTRATION
    public void registerDonor() {
        System.out.println("\n===== DONOR REGISTRATION =====");

        System.out.println("Enter your name:");
        String name = in.nextLine().trim();

        while (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            System.out.println("Enter your name again:");
            name = in.nextLine().trim();
        }

        int age = readValidAge();
        String gender = readValidGender();
        String bloodGroup = readValidBloodGroup();
        String phoneNumber = readValidPhoneNumber();
        String address = readValidAddress();
        String password = readValidPassword();

        Donor newDonor = new Donor(
                0, name, age, gender, bloodGroup,
                phoneNumber, address, password
        );

        DonorDAO donorDAO = new DonorDAO();

        if (donorDAO.registerDonor(newDonor)) {
            System.out.println("Donor registered successfully!");
        } else {
            System.out.println("Donor registration failed!");
        }
    }

    // DONOR LOGIN
    public void donorLogin() {
        System.out.println("\n===== DONOR LOGIN =====");

        System.out.println("Enter the registered phone number:");
        String phoneNumber = in.nextLine().trim();

        System.out.println("Enter the password:");
        String password = in.nextLine();

        DonorDAO donorDAO = new DonorDAO();
        donor = donorDAO.loginDonor(phoneNumber, password);

        if (donor != null) {
            System.out.println("Login Successful!");
            displayDonorMenu();
        } else {
            System.out.println("Invalid Phone Number or Password!");
        }
    }

    // DONOR DASHBOARD
    public void displayDonorMenu() {
        int choice;

        do {
            System.out.println("\n===== DONOR DASHBOARD =====");
            System.out.println("1: VIEW PROFILE");
            System.out.println("2: UPDATE PROFILE");
            System.out.println("3: VIEW DONATION HISTORY");
            System.out.println("4: LOG OUT");

            choice = readMenuChoice();

            switch (choice) {
                case 1:
                    viewProfile();
                    break;
                case 2:
                    updateProfile();
                    break;
                case 3:
                    viewDonationHistory();
                    break;
                case 4:
                    System.out.println("Logged out successfully!");
                    donor = null;
                    break;
                default:
                    System.out.println("INVALID REQUEST!");
            }

        } while (choice != 4);
    }

    // VIEW PROFILE
    public void viewProfile() {
        System.out.println("\n===== MY PROFILE =====");

        DonorDAO donorDAO = new DonorDAO();
        Donor donorProfile = donorDAO.getDonorById(donor.getDonorId());

        if (donorProfile != null) {
            donor = donorProfile;

            System.out.println("Donor ID: " + donor.getDonorId());
            System.out.println("Name: " + donor.getName());
            System.out.println("Age: " + donor.getAge());
            System.out.println("Gender: " + donor.getGender());
            System.out.println("Blood Group: " + donor.getBloodGroup());
            System.out.println("Phone Number: " + donor.getPhoneNumber());
            System.out.println("Address: " + donor.getAddress());
        } else {
            System.out.println("Unable to retrieve donor profile!");
        }
    }

    // UPDATE PROFILE
    public void updateProfile() {
        System.out.println("\n===== UPDATE PROFILE =====");
        System.out.println("1: Update Name");
        System.out.println("2: Update Age");
        System.out.println("3: Update Gender");
        System.out.println("4: Update Blood Group");
        System.out.println("5: Update Phone Number");
        System.out.println("6: Update Address");
        System.out.println("7: Back to Dashboard");

        int choice = readMenuChoice();

        switch (choice) {
            case 1:
                System.out.println("Enter New Name:");
                String name = in.nextLine().trim();

                while (name.isEmpty()) {
                    System.out.println("Name cannot be empty. Enter again:");
                    name = in.nextLine().trim();
                }

                donor.setName(name);
                break;

            case 2:
                donor.setAge(readValidAge());
                break;

            case 3:
                donor.setGender(readValidGender());
                break;

            case 4:
                donor.setBloodGroup(readValidBloodGroup());
                break;

            case 5:
                donor.setPhoneNumber(readValidPhoneNumber());
                break;

            case 6:
                donor.setAddress(readValidAddress());
                break;

            case 7:
                System.out.println("Returning to Dashboard...");
                return;

            default:
                System.out.println("INVALID REQUEST!");
                return;
        }

        DonorDAO donorDAO = new DonorDAO();

        if (donorDAO.updateDonor(donor)) {
            System.out.println("Profile updated successfully!");
        } else {
            System.out.println("Profile update failed or no changes were made.");

            Donor originalDonor =
                    donorDAO.getDonorById(donor.getDonorId());

            if (originalDonor != null) {
                donor = originalDonor;
            }
        }
    }

    // VIEW DONATION HISTORY
    public void viewDonationHistory() {
        System.out.println("\n===== MY DONATION HISTORY =====");

        DonorDAO donorDAO = new DonorDAO();

        ArrayList<Donation> donations =
                donorDAO.getDonationHistory(donor.getDonorId());

        if (donations.isEmpty()) {
            System.out.println("No donation history found.");
        } else {
            for (Donation donation : donations) {
                System.out.println("------------------------------");
                System.out.println("Donation ID: " + donation.getDonationId());
                System.out.println("Donation Date: " + donation.getDonationDate());
                System.out.println("Blood Group: " + donation.getBloodGroup());
                System.out.println("Units Donated: " + donation.getUnitsDonated());
                System.out.println("------------------------------");
            }
        }
    }
}
