package model;

public class Student {
    private int id;
    private String lastName;
    private String firstName;
    private String middleName;
    private String birthDate;
    private String address;
    private String phone;
    private String facultet;
    private int course;
    private String group;

    public Student(int id, String lastName, String firstName, String middleName,
                   String birthDate, String address, String phone,
                   String facultet, int course, String group) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.birthDate = birthDate;
        this.address = address;
        this.phone = phone;
        this.facultet = facultet;
        this.course = course;
        this.group = group;
    }

    public String getFacultet() {
        return facultet;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public String getGroup() {
        return group;
    }

    public String toString() {
        return id + " " + lastName + " " + firstName + " " + middleName +
                ", " + birthDate + ", " + facultet + ", курс " + course + ", група " + group;
    }
}
