package BAI_TAP;

import java.util.ArrayList;

public class main {
    public static void main(String[] args) {
        ArrayList<SACH> ds = new ArrayList<>();
        int n;
        int chon;

        System.out.printf("1. Sach giao khoa\n");
        System.out.printf("2. Sach tham khao\n");
        System.out.print("Chon loai sach: ");
        chon = Integer.parseInt(SACH.sc.nextLine());

        System.out.print("Nhap so luong sach: ");
        n = Integer.parseInt(SACH.sc.nextLine());

        for (int i = 0; i < n; i++) {
            SACH s;

            if (chon == 1) {
                s = new SACHGIAOKHOA();
            } else {
                s = new SACHTHAMKHAO();
            }

            System.out.println("\nNhap sach thu " + (i + 1));
            s.nhap();
            ds.add(s);
        }

        System.out.println("\n========== DANH SACH SACH ==========");

        double tong = 0;

        for (int i = 0; i < ds.size(); i++) {
            System.out.println("\nSach thu " + (i + 1));

            SACH s = ds.get(i);
            s.xuat();

            tong += s.tinhThanhTien();
        }

        System.out.println("\n--------------------------------");
        System.out.printf("Tong tien tat ca sach: %.0f VND\n", tong);
    }
}
