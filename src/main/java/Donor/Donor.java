package Donor;

public class Donor {
    private int donorId;
    private String name;
    private int age;
    private String gender;
    private String bloodGroup;
    private String phoneNumber;
    private String address;
    private String password;


    public Donor(int donorId, String name,
                 int age, String gender,
                 String bloodGroup, String phoneNumber,
                 String address, String password
    ){
        this.donorId = donorId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.bloodGroup = bloodGroup;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.password = password;
    }

    public int getDonorId() {
        return donorId;
    }

    public void setDonorId(int donorId) {
        this.donorId = donorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public  String toString(){
        return "Donor ID: " + donorId +
                "\nName: " + name +
                "\nAge: " + age +
                "\nGender: " + gender +
                "\nBlood Group: " + bloodGroup +
                "\nPhone Number: " + phoneNumber +
                "\nAddress: " + address ;
    }
}
