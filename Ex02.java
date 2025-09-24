package bai2;
//        Viết chương trình Java Console quản lý việc nhập điểm số của các học viên
//        và cung cấp một số chức năng thống kê cơ bản:

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//        Khai báo tổng Sv, tổng điểm, điểm cao nhất, điểm thấp nhất
        int cntStudents = 0;
        float sumMark = 0;
        float minMark = 10; //min thì gán giá trị lớn nhất có thể đạt or float minMark = Float.MAX
        float maxMark = 0;  //max thì gán giá trị nhỏ nhất có thể đạt

//        Hiển thị menu lựa chọn với 3 chức năng chính:
        do {
            System.out.println("**********MENU NHẬP ĐIỂM**********");
            System.out.println("1. Nhập điểm học viên");
            System.out.println("2. Hiện thị thống kê");
            System.out.println("3. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    do {
                        System.out.println("Nhập vào điểm học viên: ");
                        float mark = Float.parseFloat(scanner.nextLine());
                        if (mark == -1) {
                            break;
                        } else if (mark >= 0 && mark <= 10) {
//                            Mỗi điểm nhập xong, in ra xếp loại học lực
                            if (mark < 5) {
                                System.out.println("Xếp loại học lực yếu");
                            } else if (mark < 7) {
                                System.out.println("Xếp loại học lực trung bình");
                            } else if (mark < 8) {
                                System.out.println("Xếp loại học lực khá");
                            } else if (mark < 9) {
                                System.out.println("Xếp loại học lực giỏi");
                            } else {
                                System.out.println("Xếp loại học lực xuất sắc");
                            }
                            cntStudents++;
                            sumMark += mark;
                            if (minMark > mark) {
                                minMark = mark;
                            }
                            if (maxMark < mark) {
                                maxMark = mark;
                            }
                        } else {
                            System.out.println("điểm sinh viên có giá trị từ 0-10, vui lòng nhập lại");
                        }
                    } while (true);
                    break;
                case 2:
                    if (cntStudents == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        System.out.printf("Tổng sinh viên: %d, Điểm trung bình: %.1f, Điểm cao nhất: %.1f, Điểm thấp nhất: %.1f",
                                cntStudents, sumMark/cntStudents, maxMark, minMark);
                    }
                        break;
                case 3:
                    System.exit(0);
                default:
                    System.err.println("Vui lòng chọn từ 1 - 3");
            }
        } while (true);

    }
}
