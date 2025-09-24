package bai3;
//Viết chương trình Java Console quản lý lương nhân viên:

import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Khai báo lương, tổng lương, tổng nhân viên, lương cao nhất,lương thấp nhất;
        int sumNv = 0;
        float sumLuong = 0;
        float maxLuong = 0;
        float minLuong = 500000000;

        //Hiển thị menu lựa chọn với 4 chức năng chính
        do {
            System.out.println("**********MENU NHẬP LƯƠNG**********");
            System.out.println("1. Nhập lương nhân viên");
            System.out.println("2. Hiện thị thống kê");
            System.out.println("3. Tính tổng tiền thưởng cho nhân viên");
            System.out.println("4. Thoát");
            System.out.println("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    do {
                        System.out.println("Mời nhập lương nhân viên: ");
                        float luong = Float.parseFloat(scanner.nextLine());
                        if (luong == -1) {
                            break;
                        } else if (luong >= 0 && luong <= 500000000) {
                            if (luong < 5000000) {
                                System.out.println("Thu nhập thấp");
                            } else if (luong < 15000000) {
                                System.out.println("Thu nhập trung bình");
                            } else if (luong < 50000000) {
                                System.out.println("Thu nhập khá");
                            } else {
                                System.out.println("Thu nhập cao");
                            }
                            sumNv++;
                            sumLuong += luong;
                            if (minLuong > luong) {
                                minLuong = luong;
                            }
                            if (maxLuong < luong) {
                                maxLuong = luong;
                            }
                        } else {
                            System.out.println("Lương nhân viên có giá trị từ 0-500 ,xin vui lòng nhập lại");
                        }
                    } while (true);
                    break;
                case 2:
                    System.out.println("-----Thống kê-----");
                    if (sumNv == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        System.out.printf("Số nhân viên đã nhập: %d, Lương trung bình: %f,.1f, Lương cao nhất: %,.1f, " +
                                "Luong thấp nhất: %,.1f, Tổng lương: %,.1f", sumNv, sumLuong / sumNv, maxLuong, minLuong, sumLuong);
                    }
                    break;
                case 3:
                    System.out.println("-----Tính tổng số tiền thưởng nhân viên-----");
                    float luong = Float.parseFloat(scanner.nextLine());

                    if (luong >= 0 && luong < 5000000) {
                        System.out.printf("Tổng tiền thưởng nhân viên: %,.1f", luong * 0.05);
                    } else if (luong < 15000000) {
                        System.out.printf("Tổng tiền thưởng nhân viên: %,.1f", luong * 0.1);
                    } else if (luong < 50000000) {
                        System.out.printf("Tổng tiền thưởng nhân viên: %,.1f", luong * 0.15);
                    } else if (luong < 100000000) {
                        System.out.printf("Tổng tiền thưởng nhân viên: %,.1f", luong *0.2);
                    } else {
                        System.out.printf("Tổng tiền thưởng nhân viên: %,.1f", luong * 0.25);
                    }
                    break;
                case 4:
                    System.out.println("Kết thúc chương trình");
                    System.exit(0);
                default:
                    System.err.println("Xin vui lòng chọn từ 1 đến 4");
            }
        } while (true);
    }
}
