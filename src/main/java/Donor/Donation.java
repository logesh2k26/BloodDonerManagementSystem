package Donor;

import java.util.Date;

public class Donation {
    private int donationId;
    private int donorId;
    private Date donationDate;
    private String bloodGroup;
    private int unitsDonated;

    public Donation(int donationId, int donorId,
                    Date donationDate, String bloodGroup,
                    int unitsDonated){
        this.donationId = donationId;
        this.donorId = donorId;
        this.donationDate = donationDate;
        this.bloodGroup = bloodGroup;
        this.unitsDonated = unitsDonated;
    }

    public int getDonationId() {
        return donationId;
    }

    public void setDonationId(int donationId) {
        this.donationId = donationId;
    }

    public int getDonorId() {
        return donorId;
    }

    public void setDonorId(int donorId) {
        this.donorId = donorId;
    }

    public Date getDonationDate() {
        return donationDate;
    }

    public void setDonationDate(Date donationDate) {
        this.donationDate = donationDate;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public int getUnitsDonated() {
        return unitsDonated;
    }

    public void setUnitsDonated(int unitsDonated) {
        this.unitsDonated = unitsDonated;
    }
    @Override
    public  String toString(){
        return "Donation ID: " + donationId +
                "\nDonor ID: " + donorId +
                "\nDonation Date: " + donationDate +
                "\nBlood Group: " + bloodGroup +
                "\nUnits Donated: " + unitsDonated;
    }
}
