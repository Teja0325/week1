package oops;

public class Student {

    private int id;
    private String name;
    private String dob;
    private String dept;

    public Student(int id, String name, String dob, String dept) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.dept = dept;
    }

    public void showdetails() {
        System.out.println("Student ID: " + id + " Name: " + name + " DOB: " + dob + " Dept: " + dept);
    }

}
