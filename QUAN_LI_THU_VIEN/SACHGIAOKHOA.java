package QUAN_LI_THU_VIEN;

import java.util.Scanner;

public class SACHGIAOKHOA extends SACH {
    private String tinhTrang;

    public SACHGIAOKHOA() {
        super();
    }

    public SACHGIAOKHOA(String maSach, String tenSach, String nhaXuatBan, String ngayNhap, double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach, nhaXuatBan, ngayNhap, donGia, soLuong);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang.equalsIgnoreCase("Moi") ||
            tinhTrang.equalsIgnoreCase("Cu")) {
            this.tinhTrang = tinhTrang;
        } else {
            System.out.print("Tinh trang chi duoc nhap Moi hoac Cu");
        }
    }

    @Override
    public void nhapThongTin(Scanner sc) {
        super.Nhap(sc);

        String tinhtrang;
        do {
            System.out.printf("- Tinh trang (Moi/Cu): ");
            tinhtrang = sc.nextLine();

            if (tinhtrang.equalsIgnoreCase("Moi") ||
                tinhtrang.equalsIgnoreCase("Cu")) {
                setTinhTrang(tinhtrang);
                break;
            }
            System.out.println("Tinh trang chi duoc nhap Moi hoac Cu. Vui long nhap lai!");
        } while (true);
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Tinh trang: " + tinhTrang);
    }
}
