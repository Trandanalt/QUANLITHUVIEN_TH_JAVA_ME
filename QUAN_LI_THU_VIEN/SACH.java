package QUAN_LI_THU_VIEN;

import java.text.SimpleDateFormat;
import java.util.Scanner;

public abstract class SACH implements IThanhTien {
    protected String maSach;
    protected String tenSach;
    protected String nhaXuatBan;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;

    public SACH() {
    }

    public SACH(String maSach, String tenSach, String nhaXuatBan, String ngayNhap, double donGia, int soLuong) {
        setMaSach(maSach);
        setTenSach(tenSach);
        setNhaXuatBan(nhaXuatBan);
        setNgayNhap(ngayNhap);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    //Ma sach
    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    //Ten sach
    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    //Nha xuat ban
    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    //Ngay nhap
    public String getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(String ngayNhap) {
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    sdf.setLenient(false);

    try {
        java.util.Date ngay = sdf.parse(ngayNhap);

        if (sdf.format(ngay).equals(ngayNhap)) {
            this.ngayNhap = ngayNhap;
        }
    } catch (Exception e) {
        System.out.println("Ngay nhap khong hop le!");
    }
}

    //Don gia
    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia >= 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Don gia phai >= 0!");
        }
    }
    //So luong
    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong >= 0) {
            this.soLuong = soLuong;
        } else {
            System.out.println("So luong phai >= 0!");
        }
    }
        
    public abstract void nhapThongTin(Scanner sc);

    public void Nhap(Scanner sc) {
        System.out.printf("- Ma sach: ");
        setMaSach(sc.nextLine());
        System.out.printf("- Ten sach: ");
        setTenSach(sc.nextLine());
        System.out.printf("- Nha xuat ban: ");
        setNhaXuatBan(sc.nextLine());

        String ngay;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        do {
            System.out.printf("- Ngay nhap (dd/MM/yyyy): ");
            ngay = sc.nextLine();

            try {
                sdf.parse(ngay);
                break;
            } catch (Exception e) {
                System.out.println("Ngay nhap khong hop le. Vui long nhap lai!");
            }
        } while (true);
        setNgayNhap(ngay);

        double gia;
        do {
            System.out.printf("- Don gia: ");
            gia = sc.nextDouble();
            sc.nextLine();

            if (gia < 0) {
                System.out.println("Don gia phai >= 0. Nhap lai!");
            }
        } while (gia < 0);
        setDonGia(gia);

        int sl;
        do {
            System.out.printf("- So luong: ");
            sl = sc.nextInt();
            sc.nextLine();

            if (sl < 0) {
                System.out.println("So luong phai >= 0. Nhap lai!");
            }
        } while (sl < 0);
        setSoLuong(sl);
    }
    
    public void hienThiThongTin() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ten sach: " + tenSach);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
        System.out.println("Ngay nhap: " + ngayNhap);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong: " + soLuong);
    }
}
