package BAI_TAP;

import java.util.ArrayList;

interface TongTien {
    double tinhTongTien();
}

public class main {
    public static void main(String[] args) {
        ArrayList<SACH> ds = new ArrayList<>();

        int n;
        System.out.print("Nhap so luong sach: ");
        n = Integer.parseInt(SACH.sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\n1. Sach giao khoa");
            System.out.println("2. Sach tham khao");
            System.out.print("Chon loai sach: ");

            int chon = Integer.parseInt(SACH.sc.nextLine());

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
        }
    }
}
