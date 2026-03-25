package ra.edu;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Employee extends Person{
    private String empId;
    private String company;
    private Double basicSalary;
    private Float salaryRate;
    private Double bonus;

    public Employee() {
    }

    public Employee(String address, LocalDate birthday, String fullName, Boolean gender, Double basicSalary, Double bonus, String company, String empId, Float salaryRate) {
        super(address, birthday, fullName, gender);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
        this.company = company;
        this.empId = empId;
        this.salaryRate = salaryRate;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public Double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(Double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public Double getBonus() {
        return bonus;
    }

    public void setBonus(Double bonus) {
        this.bonus = bonus;
    }

    public Float getSalaryRate() {
        return salaryRate;
    }

    public void setSalaryRate(Float salaryRate) {
        this.salaryRate = salaryRate;
    }

    @Override
    public double calculateSalary() {
        return basicSalary*salaryRate+bonus;
    }

    @Override
    public void infor() {
        System.out.println("=======================");
        System.out.println("Họ tên nhân viên: "+getFullName());
        System.out.println("Giới tính: "+(getGender()?"Nam":"Nữ"));
        System.out.println("Ngày sinh: "+ DateTimeFormatter.ofPattern("dd/MM/yyyy").format(getBirthday()));
        System.out.println("Quê quán: "+getAddress());
        System.out.println("Mã nhân viên: "+empId);
        System.out.println("Công ty: "+company);
        System.out.println("Lương: "+ NumberFormat.getNumberInstance().format(calculateSalary()));
    }

    @Override
    public double calculateScholaship() {
        return 0;
    }

    @Override
    public void input() {
        super.input();
        System.out.println("Nhập mã nhân viên: ");
        Scanner input = new Scanner(System.in);
        empId = input.nextLine();
        System.out.println("Nhập vào tên công ty: ");
        company = input.nextLine();
        System.out.println("Nhập vào lương cơ bản: ");
        basicSalary = input.nextDouble();
        System.out.println("Nhập vào hệ số lương: ");
        salaryRate = input.nextFloat();
        System.out.println("Nhập vào thưởng: ");
        bonus = input.nextDouble();
    }

}
