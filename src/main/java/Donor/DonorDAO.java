
package Donor;

import com.bloodblank.connections.bdconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DonorDAO {

    // REGISTER DONOR
    public boolean registerDonor(Donor donor) {

        String sql = "INSERT INTO Donor " +
                "(name, age, gender, blood_group, phone_number, address, password) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = bdconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, donor.getName());
            ps.setInt(2, donor.getAge());
            ps.setString(3, donor.getGender());
            ps.setString(4, donor.getBloodGroup());
            ps.setString(5, donor.getPhoneNumber());
            ps.setString(6, donor.getAddress());
            ps.setString(7, donor.getPassword());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {
                System.out.println(
                        "Phone number already registered. Please use another number."
                );
            } else {
                System.out.println("Error during donor registration!");
                e.printStackTrace();
            }

            return false;
        }
    }

    // DONOR LOGIN
    public Donor loginDonor(String phoneNumber, String password) {

        String sql = "SELECT * FROM Donor WHERE phone_number = ? AND password = ?";

        try (Connection con = bdconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, phoneNumber);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Donor(
                            rs.getInt("donor_id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("gender"),
                            rs.getString("blood_group"),
                            rs.getString("phone_number"),
                            rs.getString("address"),
                            rs.getString("password")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error during donor login!");
            e.printStackTrace();
        }

        return null;
    }

    // GET DONOR BY ID
    public Donor getDonorById(int donorId) {

        String sql = "SELECT * FROM Donor WHERE donor_id = ?";

        try (Connection con = bdconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, donorId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Donor(
                            rs.getInt("donor_id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("gender"),
                            rs.getString("blood_group"),
                            rs.getString("phone_number"),
                            rs.getString("address"),
                            rs.getString("password")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving donor details!");
            e.printStackTrace();
        }

        return null;
    }

    // UPDATE DONOR
    public boolean updateDonor(Donor donor) {

        String sql = "UPDATE Donor SET name = ?, age = ?, gender = ?, " +
                "blood_group = ?, phone_number = ?, address = ? " +
                "WHERE donor_id = ?";

        try (Connection con = bdconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, donor.getName());
            ps.setInt(2, donor.getAge());
            ps.setString(3, donor.getGender());
            ps.setString(4, donor.getBloodGroup());
            ps.setString(5, donor.getPhoneNumber());
            ps.setString(6, donor.getAddress());
            ps.setInt(7, donor.getDonorId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {
                System.out.println("This phone number is already registered.");
            } else {
                System.out.println("Error updating donor profile!");
                e.printStackTrace();
            }

            return false;
        }
    }

    // GET DONATION HISTORY
    public ArrayList<Donation> getDonationHistory(int donorId) {

        ArrayList<Donation> donations = new ArrayList<>();

        String sql = "SELECT * FROM Donation " +
                "WHERE donor_id = ? ORDER BY donation_date DESC";

        try (Connection con = bdconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, donorId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Donation donation = new Donation(
                            rs.getInt("donation_id"),
                            rs.getInt("donor_id"),
                            rs.getDate("donation_date"),
                            rs.getString("blood_group"),
                            rs.getInt("units_donated")
                    );

                    donations.add(donation);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving donation history!");
            e.printStackTrace();
        }

        return donations;
    }
}
