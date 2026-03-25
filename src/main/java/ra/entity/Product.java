package ra.entity;

import java.text.NumberFormat;
import java.util.Scanner;

public class Product {
    private String productId;
    private String productName;
    private double price;
    private ShoppingStatus status;

    public Product() {
    }

    public Product(double price, String productId, String productName, ShoppingStatus status) {
        this.price = price;
        this.productId = productId;
        this.productName = productName;
        this.status = status;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public ShoppingStatus getShoppingStatus() {
        return status;
    }

    public void setShoppingStatus(ShoppingStatus status) {
        this.status = status;
    }

    public void inputData(Scanner scanner, Product[] arrProd, int index) {
        productId = inputProductId(scanner, arrProd, index);
        productName = inputProductName(scanner, arrProd, index);
        price = inputPrice(scanner);
        status = inputStatus(scanner);
    }

    private ShoppingStatus inputStatus(Scanner scanner) {
        String status;
        while (true) {
            System.out.println("Nhập vào trạng thái bán hàng: ");
            status = scanner.nextLine();
            if(!checkStatusWithEnum(status)){
                System.out.println("Nhập vào trạng thái bán hàng không đúng");
            }else{
                return ShoppingStatus.valueOf(status);
            }
        }
    }

    private boolean checkStatusWithEnum(String status) {
        if(ShoppingStatus.AVAILABLE.toString().equals(status)){
            return true;
        }
        if(ShoppingStatus.OUT_OF_STOCK.toString().equals(status)){
            return true;
        }
        if(ShoppingStatus.STOP_SELLING.toString().equals(status)){
            return true;
        }
        return false;
    }

    private double inputPrice(Scanner scanner) {
        double price = 0;
        do{
            System.out.println("Nhập vào giá sản phẩm: ");
            price = Double.parseDouble(scanner.nextLine());
            if(price<0){
                System.out.println("Giá sản phẩm không được âm");
            }else{
                return price;
            }
        }while (true);
    }

    private String inputProductName(Scanner scanner, Product[] arrProd, int index) {
        String proName = "";
        do{
            System.out.println("Nhập vào tên sản phẩm: ");
            proName = scanner.nextLine();
            if(proName.length()<10 || proName.length()>50){
                System.out.println("Tên sản phẩm phải từ 10 đến 50 kí tự");
            }else if(existedProName(proName,arrProd,index)){
                System.out.println("Tên sản phẩm đã tồn tại!");
            }else{
                return proName;
            }
        }while (true);
    }

    private boolean existedProName(String proName, Product[] arrProd, int index) {
        for(int i=0;i<index;i++){
            if(arrProd[i].getProductName().equals(proName)){
                return true;
            }
        }
        return false;
    }

    private String inputProductId(Scanner scanner, Product[] arrProd, int index) {
        String id = null;
        do {
            System.out.println("Nhập mã sản phẩm: ");
            id = scanner.nextLine();

            if (id.isEmpty()) {
                System.out.println("Bạn phải nhập vào mã sản phẩm");
            } else if (id.length() != 4) {
                System.out.println("Mã sản phẩm phải có chính xác 4 kí tự");
            } else if (!id.startsWith("A") && !id.startsWith("C") && !id.startsWith("S")) {
                System.out.println("Mã sản phẩm bắt đầu bằng các chức cái A,Choặc S");
            } else if (existedProductId(id, arrProd, index)) {
                System.out.println("Mã sản phẩm đã tồn tại");
            }else{
                return id;
            }
        } while (true);
    }

    private boolean existedProductId(String id, Product[] arrProd, int index) {
        for(int i=0;i<index;i++){
            if(arrProd[i].getProductId().equals(id)){
                return true;
            }
        }
        return false;
    }

    public void displayData(){
        System.out.println("==========================");
        System.out.println("Mã sản phẩm: " + productId);
        System.out.println("Tên sản phẩm: "+productName);
        System.out.println("Giá bán: "+ NumberFormat.getNumberInstance().format(price));
        System.out.println("Trạng thái: "+status.toString());
    }
}

/*
productName – String: tên sản phẩm (10–50 ký tự, duy nhất)
price – double: giá bán > 0
status – Enum {AVAILABLE, OUT_OF_STOCK, STOP_SELLING}
 */