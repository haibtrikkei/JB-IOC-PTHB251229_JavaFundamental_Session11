package ra.entity.serivce;

import ra.entity.Product;

import java.util.Scanner;

public class ProductBusiness {
    Product[] listProduct = new Product[100];
    int totalProduct = 0;

    public void menuProduct(Scanner scanner) {
        boolean flag = true;
        int chooseProduct;

        while (flag) {
            System.out.println("============= QUẢN LÝ SẢN PHẨM ============");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Cập nhật thông tin sản phẩm");
            System.out.println("4. Xoá sản phẩm (nếu chưa có trong hoá đơn nào)");
            System.out.println("5. Tìm kiếm sản phẩm theo tên");
            System.out.println("6. Thoát");
            System.out.println("========================");
            System.out.println("Lựa chọn của bạn: ");
            chooseProduct = Integer.parseInt(scanner.nextLine());
            switch (chooseProduct) {
                case 1:
                    addProduct(scanner, listProduct, totalProduct);
                    break;
                case 2:
                    displayListProduct(listProduct, totalProduct);
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    flag = false;
                    break;
            }
        }
    }

    public void addProduct(Scanner scanner, Product[] list, int total){
        Product product = new Product();
        product.inputData(scanner, list, total);
        list[total] = product;
        this.totalProduct++;
    }

    public void displayListProduct(Product[] list, int total){
        if(list==null || total ==0){
            System.err.println("Chưa có sản phẩm nào");
            return;
        }
        System.out.println("Danh sách sản phẩm: ");
        for(int i=0;i<total;i++){
            list[i].displayData();
        }
    }
}
