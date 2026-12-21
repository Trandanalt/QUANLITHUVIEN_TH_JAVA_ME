package QUAN_LI_THU_VIEN;

import java.util.Scanner;

public class SACHTHAMKHAO extends SACH {
    private double thue;

    public SACHTHAMKHAO() {
        super();
    }

    public SACHTHAMKHAO(String maSach, String tenSach, String nhaXuatBan, String ngayNhap, double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach, nhaXuatBan, ngayNhap, donGia, soLuong);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue >= 0) {
            this.thue = thue;
        } else {
            System.out.println("Thue phai >= 0!");
        }
    }

    @Override
    public void nhapThongTin(Scanner sc) {
        super.Nhap(sc);
        
        double thue;
        do {
            System.out.printf("- Thue: ");
            thue = sc.nextDouble();
            sc.nextLine();

            if (thue >= 0) {
                setThue(thue);
                break;
            }
            System.out.println("Thue phai >= 0. Vui long nhap lai!");
        } while (true);
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Thue: " + thue);
        System.out.println("Tong tien: " + tinhThanhTien());
    }
}
