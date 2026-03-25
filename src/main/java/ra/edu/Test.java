package ra.edu;

import java.util.List;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Person[] list;
        int n;
        int choose;

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số người: ");
        n = Integer.parseInt(sc.nextLine());
        list = new Person[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Nhập vào thông tin nhân viên hay sinh viên (1-nhân viên|2-sinh viên):");
            choose = Integer.parseInt(sc.nextLine());
            switch (choose) {
                case 1:
                    Employee e = new Employee();
                    e.input();
                    list[i] = e;
                    break;
                case 2:
                    Student s = new Student();
                    s.input();
                    list[i] = s;
                    break;
                default:
                    System.out.println("Bạn chọn sai!");
                    i--;
            }
        }

        System.out.println("\nThông tin các nhân viên: ");
        for(Person p : list){
            if(p instanceof Employee){
                Employee e = (Employee) p;
                e.infor();
            }
        }
        System.out.println("\nThông tin các sinh viên: ");
        for(Person p : list){
            if(p instanceof Student){
                Student s = (Student) p;
                s.infor();
            }
        }

    }
}
