package BAI_KTHP;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.File;

public class DSSACH {
    private ArrayList<SACH> dsSach;

    public DSSACH() {
        dsSach = new ArrayList<>();
    }

    public boolean kiemTraTrungMa(String maSach) {
        for (int i = 0; i < dsSach.size(); i++) {
            if (dsSach.get(i).getMaSach().equalsIgnoreCase(maSach)) {
                return true;
            }
        }
        return false;
    }

    public boolean kiemTraTrungMa(String maSach, SACH sachHienTai) {
        for (int i = 0; i < dsSach.size(); i++) {
            if (dsSach.get(i) != sachHienTai &&
                dsSach.get(i).getMaSach().equalsIgnoreCase(maSach)) {
                return true;
            }
        }
        return false;
    }

    public void themSach(Scanner sc) {
        int loaiSach, n;
        SACH sach;
        boolean trungMa;

        do {
            System.out.printf("1: Sach giao khoa\n2: Sach tham khao\nNhap loai sach can them: ");
            loaiSach = sc.nextInt();

            if (loaiSach != 1 && loaiSach != 2) {
                System.out.println("Loai sach khong hop le. Vui long nhap lai.");
            }
        } while (loaiSach != 1 && loaiSach != 2);

        do {
            System.out.printf("Nhap bao nhieu sach: ");
            n = sc.nextInt();
            sc.nextLine();

            if (n <= 0)
                System.out.println("So luong sach khong hop le. Vui long nhap lai.");
        } while (n <= 0);

        for (int i = 0; i < n; i++) {
            if (loaiSach == 1) {
                sach = new SACHGIAOKHOA();
            } else {
                sach = new SACHTHAMKHAO();
            }

            System.out.println("Sach thu " + (i + 1) + ":");
            do {
                sach.nhapThongTin(sc);

                trungMa = kiemTraTrungMa(sach.getMaSach());

                if (trungMa) {
                    System.out.println("Ma sach da ton tai. Vui long nhap lai!");
                }

            } while (trungMa);
            dsSach.add(sach);
            System.out.printf("\n");
        }
    }

    public void hienThiDanhSach(Scanner sc) {
        int loaiSach;
        int dem = 0;

        if (dsSach.isEmpty()) {
            System.out.println("Danh sach sach rong!");
            return;
        }

        do {
            System.out.println("\n===== HIEN THI SACH =====");
            System.out.println("1. Sach giao khoa");
            System.out.println("2. Sach tham khao");
            System.out.print("Nhap loai sach can hien thi: ");

            loaiSach = sc.nextInt();
            sc.nextLine();

            if (loaiSach != 1 && loaiSach != 2) {
                System.out.println("Loai sach khong hop le. Vui long nhap lai!");
            }
        } while (loaiSach != 1 && loaiSach != 2);

        for (int i = 0; i < dsSach.size(); i++) {
            SACH sach = dsSach.get(i);

            if ((loaiSach == 1 && sach instanceof SACHGIAOKHOA) ||
                (loaiSach == 2 && sach instanceof SACHTHAMKHAO)) {

                dem++;

                System.out.println("\n===== SACH THU " + dem + " =====");
                sach.hienThiThongTin();
                System.out.println("--------------------------");
            }
        }

        if (dem == 0) {
            System.out.println("Khong co sach thuoc loai nay!");
        }
    }

    public void timSachTheoMa(Scanner sc) {
        System.out.print("Nhap ma sach can tim: ");
        String ma = sc.nextLine();

        boolean timThay = false;

        for (int i = 0; i < dsSach.size(); i++) {
            SACH sach = dsSach.get(i);

            if (sach.getMaSach().equalsIgnoreCase(ma)) {
                System.out.println("Tim thay sach:");
                sach.hienThiThongTin();
                timThay = true;
                break;
            }
        }

        if (!timThay) {
            System.out.println("Khong tim thay sach co ma: " + ma);
        }
    }

    public void xoaSachTheoMa(Scanner sc) {
        System.out.print("Nhap ma sach can xoa: ");
        String ma = sc.nextLine();

        boolean timThay = false;

        for (int i = 0; i < dsSach.size(); i++) {
            SACH sach = dsSach.get(i);

            if (sach.getMaSach().equalsIgnoreCase(ma)) {
                dsSach.remove(i);
                System.out.println("Xoa sach thanh cong!");
                timThay = true;
                break;
            }
        }

        if (!timThay) {
            System.out.println("Khong tim thay sach co ma: " + ma);
        }
    }

    public void capNhatSachTheoMa(Scanner sc) {
        System.out.print("Nhap ma sach can cap nhat: ");
        String ma = sc.nextLine();

        boolean timThay = false;

        for (int i = 0; i < dsSach.size(); i++) {
            SACH sach = dsSach.get(i);

            if (sach.getMaSach().equalsIgnoreCase(ma)) {
                System.out.println("Nhap thong tin moi cho sach:");

                boolean trungMa;
                do {
                    sach.nhapThongTin(sc);

                    trungMa = kiemTraTrungMa(sach.getMaSach(), sach);

                    if (trungMa) {
                        System.out.println("Ma sach da ton tai. Vui long nhap lai!");
                    }

                } while (trungMa);

                System.out.println("Cap nhat sach thanh cong!");
                timThay = true;
                break;
            }
        }

        if (!timThay) {
            System.out.println("Khong tim thay sach co ma: " + ma);
        }
    }

    public void tinhTongThanhTien() {
        double tong = 0;

        for (int i = 0; i < dsSach.size(); i++) {
            SACH sach = dsSach.get(i);
            tong += sach.tinhThanhTien();
        }

        System.out.println("Tong thanh tien cua tat ca sach: " + tong);
    }

    public void thongKeSoLuongSach() {
        int demSachGiaoKhoa = 0;
        int demSachThamKhao = 0;

        for (int i = 0; i < dsSach.size(); i++) {
            SACH sach = dsSach.get(i);

            if (sach instanceof SACHGIAOKHOA) {
                demSachGiaoKhoa++;
            } else if (sach instanceof SACHTHAMKHAO) {
                demSachThamKhao++;
            }
        }

        System.out.println("===== THONG KE SACH =====");
        System.out.println("So luong sach giao khoa: " + demSachGiaoKhoa);
        System.out.println("So luong sach tham khao: " + demSachThamKhao);
        System.out.println("Tong so sach: " + dsSach.size());
    }   

    public void ghiFile() {
        try {
            FileWriter fw = new FileWriter("DanhSachSach.txt");
            PrintWriter pw = new PrintWriter(fw);

            for (int i = 0; i < dsSach.size(); i++) {
                SACH sach = dsSach.get(i);

                if (sach instanceof SACHGIAOKHOA) {
                    SACHGIAOKHOA sgk = (SACHGIAOKHOA) sach;

                    pw.println("SGK|" + sach.getMaSach() + "|"
                            + sach.getTenSach() + "|"
                            + sach.getNhaXuatBan() + "|"
                            + sach.getNgayNhap() + "|"
                            + sach.getDonGia() + "|"
                            + sach.getSoLuong() + "|"
                            + sgk.getTinhTrang());

                } else if (sach instanceof SACHTHAMKHAO) {
                    SACHTHAMKHAO stk = (SACHTHAMKHAO) sach;

                    pw.println("STK|" + sach.getMaSach() + "|"
                            + sach.getTenSach() + "|"
                            + sach.getNhaXuatBan() + "|"
                            + sach.getNgayNhap() + "|"
                            + sach.getDonGia() + "|"
                            + sach.getSoLuong() + "|"
                            + stk.getThue());
                }
            }

            pw.close();
            System.out.println("Ghi file thanh cong!");

        } catch (Exception e) {
            System.out.println("Loi ghi file!");
        }
    }

    public void docFile() {
        try {
            Scanner sc = new Scanner(new File("DanhSachSach.txt"));

            dsSach.clear();

            while (sc.hasNextLine()) {
                String dong = sc.nextLine();

                String[] data = dong.split("\\|");

                SACH sach;

                if (data[0].equals("SGK")) {
                    sach = new SACHGIAOKHOA();

                    sach.setMaSach(data[1]);
                    sach.setTenSach(data[2]);
                    sach.setNhaXuatBan(data[3]);
                    sach.setNgayNhap(data[4]);
                    sach.setDonGia(Double.parseDouble(data[5]));
                    sach.setSoLuong(Integer.parseInt(data[6]));

                    ((SACHGIAOKHOA) sach).setTinhTrang(data[7]);

                } else {
                    sach = new SACHTHAMKHAO();

                    sach.setMaSach(data[1]);
                    sach.setTenSach(data[2]);
                    sach.setNhaXuatBan(data[3]);
                    sach.setNgayNhap(data[4]);
                    sach.setDonGia(Double.parseDouble(data[5]));
                    sach.setSoLuong(Integer.parseInt(data[6]));

                    ((SACHTHAMKHAO) sach).setThue(Double.parseDouble(data[7]));
                }

                dsSach.add(sach);
            }
            sc.close();

            System.out.println("Doc file thanh cong!");

        } catch (Exception e) {
            System.out.println("Loi doc file!");
        }
    }
}
