package model;

public class student {
    private int rollNo;
    private String name;
    private String clgName;
    private String city;
    private Double percentage;

    public student() {

    }

    public student(int rollNo, String name, String clgName, String city, Double percentage) {
        this.rollNo = rollNo;
        this.name = name;
        this.clgName = clgName;
        this.city = city;
        this.percentage = percentage;
    }

    public student(String name, String clgName, String city, Double percentage) {
        this.name = name;
        this.clgName = clgName;
        this.city = city;
        this.percentage = percentage;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getClgName() {
        return clgName;
    }

    public void setClgName(String clgName) {
        this.clgName = clgName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Double getPercentage() {
        return percentage;
    }

    public void setPercentage(Double percentage) {
        this.percentage = percentage;
    }

    public String toString() {
        return "Roll No: " + rollNo + " Name: " + name + " College Name: " + clgName + " City: " + city
                + " Percentage: " + percentage;
    }

}
