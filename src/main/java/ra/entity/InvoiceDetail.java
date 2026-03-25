package ra.entity;

import java.util.Scanner;

public class InvoiceDetail {
    private Product product;
    private int quantity;
    private double subTotal;

    public InvoiceDetail() {
    }

    public InvoiceDetail(Product product, int quantity, double subTotal) {
        this.product = product;
        this.quantity = quantity;
        this.subTotal = subTotal;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }

    public void inputData(Scanner scanner, Product[] arrProd, int prodIndex){
        product = inputProductFromList(scanner, arrProd, prodIndex);
        quantity = inputQuantity(scanner);
        subTotal = calculateSubTotal(quantity,product);
    }

    private double calculateSubTotal(int quantity, Product product) {
        return quantity * product.getPrice();
    }

    private int inputQuantity(Scanner scanner) {
        int quantity;
        while(true){
            System.out.println("Nhập vào số lượng cần mua: ");
            quantity = Integer.parseInt(scanner.nextLine());
            if(quantity<1){
                System.out.println("Số lượng mua phải >1");
            }else{
                return quantity;
            }
        }
    }

    private Product inputProductFromList(Scanner scanner, Product[] arrProd, int prodIndex) {
        while(true){
            System.out.println("Chọn thứ tự của sản phẩm trong danh sách cần mua: ");
            int index = Integer.parseInt(scanner.nextLine());
            if(index<0 || index>prodIndex){
                System.out.println("Bạn chọn sai vị trí sản phẩm cần mua");
            }else{
                return arrProd[index];
            }
        }
    }

    public void displayData(){
        System.out.println("=====================");
        System.out.println("Sản phẩm: "+product.getProductName());
        System.out.println("Số lượng: "+quantity);
        System.out.println("Tổng tiền: "+subTotal);
    }
}
