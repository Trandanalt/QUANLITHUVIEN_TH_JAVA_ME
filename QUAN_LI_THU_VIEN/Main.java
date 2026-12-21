package QUAN_LI_THU_VIEN;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSACH ds = new DSSACH();
        ds.docFile();
        int chon;

        do {
            System.out.println("\n========== QUAN LY THU VIEN ==========");
            System.out.println("1. Them sach");
            System.out.println("2. Hien thi danh sach sach");
            System.out.println("3. Tim sach theo ma");
            System.out.println("4. Xoa sach theo ma");
            System.out.println("5. Cap nhat sach theo ma");
            System.out.println("6. Tinh tong thanh tien");
            System.out.println("7. Thong ke so luong sach");
            System.out.println("8. Ghi danh sach sach vao file");
            System.out.println("9. Doc danh sach sach tu file");
            System.out.println("0. Thoat");
            System.out.println("======================================");

            System.out.print("Nhap lua chon: ");
            chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1:
                    ds.themSach(sc);
                    break;

                case 2:
                    ds.hienThiDanhSach(sc);
                    break;

                case 3:
                    ds.timSachTheoMa(sc);
                    break;

                case 4:
                    ds.xoaSachTheoMa(sc);
                    break;

                case 5:
                    ds.capNhatSachTheoMa(sc);
                    break;

                case 6:
                    ds.tinhTongThanhTien();
                    break;

                case 7:
                    ds.thongKeSoLuongSach();
                    break;

                case 8:
                    ds.ghiFile();
                    break;

                case 9:
                    ds.docFile();
                    break;

                case 0:
                    ds.ghiFile();
                    System.out.println("Da thoat chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

            if (chon != 0) {
                System.out.printf("\nNhan Enter de tiep tuc...");
                sc.nextLine();
            }
        } while (chon != 0);

        sc.close();
    }
}