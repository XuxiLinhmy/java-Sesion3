package bai1;

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        /* Bước 1: Viết chương trình Java Console cho phép người dùng nhập:
·        Tên khách hàng
·        Tên sản phẩm
·        Giá sản phẩm
·        Số lượng mua
·        Khách có thẻ thành viên hay không (true/false)
         */
        System.out.println("Nhập vào tên khách hàng");
        String customenrNama = scanner.nextLine();
        System.out.println("Nhập vào tên sản phẩm");
        String productName = scanner.nextLine();
        System.out.println("Nhập vào giá sản phẩm");
        float price = scanner.nextFloat();
//        float price = Float.parseFloat(scanner.nextLine());
        System.out.println("Nhập vào số lượng mua");
        int quantity = scanner.nextInt();
//        int quantity = Integer.parseInt(scanner.nextLine());
        System.out.println("Bạn có thẻ thành viên hay không (true|false");
        boolean isMember = scanner.nextBoolean();
//        boolean isMember = Boolean.parseBoolean(scanner.nextLine());
        scanner.nextLine();
        /*ví dụ về nhập kiểu dữ liệu khác sang nhập chuỗi string thì:

         System.out.println("Nhập địa chỉ khách hàng");
        String address = scanner.nextLine();

        Khi chuyển từ các kiểu dữ liệu khác sang nhập chuỗi thì sẽ lưu phím enter trong bộ nhớ đệm
        nên nó sẽ bị ăn phím enter và bỏ qua phần nhập sang chuỗi string tiếp theo
        Có 2 Giải pháp :
        1. Scanner.nextLine(),
        2. Biến dữ liệu đầu vào là String
         */


        /* Bước 2: Chương trình thực hiện tính:
·        Thành tiền = giá * số lượng mua
·        Nếu là thành viên giảm 10%
·        Tính tiền VAT 8%
·        Tổng tiền thanh toán = Thành tiền – Giám giá + VAT
         */
        float totalAmount = price * quantity;
        /*
        nếu in %f thì là in mặc định 6 số thập phân  khi là số thực thi là double
        0.08 là số thực mà khi khai báo số thực chương trình sẽ tự hiểu là đang sử dụng kiểu dữ liêu double.
        vậy nên ta cần ép kiểu sàn float:
        C1: ép kiểu tường minh: (float)0.08
        C2: ép chỉ định: 0.08F
         */
        float vat = totalAmount * 0.08F;
        float discont = isMember?totalAmount*0.1F:0;
        float paymentAmaunt = totalAmount - discont + vat;
//         In thông tin khách hàng gồm các thông tin:
//         Khách hàng, sản phẩm, Đơn giá, số lượng, thành tiền, giảm giá, tiền VAT,
//         tổng thanh toán theo định dạng yêu cầu
        System.out.println("Tên khách hàng: " + customenrNama);
        System.out.println("Tên sản phẩm: " + productName);
        System.out.println("Đơn giá: " + price);
        System.out.println("Số lượng: " + quantity);
        System.out.printf("Thành tiền: %,.0f", totalAmount);
//        dùng dấu , trong %,.f để phân tách ra kiểu tiền tệ
        System.out.printf("Giảm giá: %,.0f", discont);
        System.out.printf("VAT: %,.0f", vat);
        System.out.printf("Tổng thanh toán: %,.0f", paymentAmaunt);
    }
}
