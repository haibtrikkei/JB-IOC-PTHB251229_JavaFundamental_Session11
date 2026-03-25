package ra.entity;

import ra.entity.serivce.ProductBusiness;

import java.util.Scanner;

public class InvoiceManagement {
    public static void main(String[] args) {
        InvoiceDetail[] listInvoiceDetail = new InvoiceDetail[100];
        int totalInvoice = 0;

        int choose, chooseProduct, chooseInvoice;
        Scanner sc = new Scanner(System.in);
        ProductBusiness productBusiness = new ProductBusiness();

        while (true) {
            System.out.println("==================== QUẢN LÝ HOÁ ĐƠN =================");
            System.out.println("1. Quản lý sản phẩm");
            System.out.println("2. Quản lý hoá đơn");
            System.out.println("3. Báo cáo 1doanh thu");
            System.out.println("4. Thoát");
            System.out.println("==============================================");
            System.out.println("Lựa chọn của bạn: ");
            choose = Integer.parseInt(sc.nextLine());
            switch (choose) {
                case 1:
                    productBusiness.menuProduct(sc);
                    break;
                case 2:

                    break;
                case 3:

                    break;
                case 4:
                    System.exit(0);
            }
        }
    }
}
