package ra.edu;

import ra.edu.demo_interface.IPerson;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public abstract class Person implements IPerson {
    private String fullName;
    private Boolean gender;
    private LocalDate birthday;
    private String address;

    public Person() {
    }

    public Person(String address, LocalDate birthday, String fullName, Boolean gender) {
        this.address = address;
        this.birthday = birthday;
        this.fullName = fullName;
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Boolean getGender() {
        return gender;
    }

    public void setGender(Boolean gender) {
        this.gender = gender;
    }

    public void input(){
        Scanner input = new Scanner(System.in);
        System.out.println("Nhập vào họ tên: ");
        fullName = input.nextLine();
        System.out.println("Nhập vào giới tính: ");
        gender = Boolean.parseBoolean(input.nextLine());
        System.out.println("Nhập vào ngày sinh: ");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        birthday = LocalDate.parse(input.nextLine(), formatter);
        System.out.println("Nhập vào quê quán: ");
        address =  input.nextLine();
    }

   // public abstract void info();
    public abstract double calculateSalary();
    public abstract double calculateScholaship();
}
