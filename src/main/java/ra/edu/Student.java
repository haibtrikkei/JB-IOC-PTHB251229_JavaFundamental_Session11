package ra.edu;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Student extends  Person{
    private String stuId;
    private String className;
    private Float averageMark;

    public Student() {
    }

    public Student(String address, LocalDate birthday, String fullName, Boolean gender, Float averageMark, String className, String stuId) {
        super(address, birthday, fullName, gender);
        this.averageMark = averageMark;
        this.className = className;
        this.stuId = stuId;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getStuId() {
        return stuId;
    }

    public void setStuId(String stuId) {
        this.stuId = stuId;
    }

    public Float getAverageMark() {
        return averageMark;
    }

    public void setAverageMark(Float averageMark) {
        this.averageMark = averageMark;
    }

    @Override
    public double calculateSalary() {
        return 0;
    }

    @Override
    public void infor() {
        System.out.println("=======================");
        System.out.println("Họ tên sinh viên: "+getFullName());
        System.out.println("Giới tính: "+(getGender()?"Nam":"Nữ"));
        System.out.println("Ngày sinh: "+ DateTimeFormatter.ofPattern("dd/MM/yyyy").format(getBirthday()));
        System.out.println("Quê quán: "+getAddress());
        System.out.println("Mã sinh viên: "+stuId);
        System.out.println("Lớp học: "+className);
        System.out.println("Học bổng: "+ NumberFormat.getNumberInstance().format(getAverageMark()));
    }

    @Override
    public double calculateScholaship() {
        if(averageMark>=8){
            return 5000000;
        }else if(averageMark>=7){
            return 3000000;
        }
        return 0;
    }

    @Override
    public void input() {
        super.input();
        System.out.println("Nhập mã sinh viên: ");
        Scanner input = new Scanner(System.in);
        stuId = input.nextLine();
        System.out.println("Nhập vào lớp học: ");
        className = input.nextLine();
        System.out.println("Nhập vào điểm trung bình: ");
        averageMark = input.nextFloat();
    }

}
