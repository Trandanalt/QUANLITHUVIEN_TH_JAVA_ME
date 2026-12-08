package BAI_TAP;

class SACHGIAOKHOA extends SACH implements TongTien {
    private String tinhTrang;

    @Override
    public void nhap() {
        super.nhap();

        System.out.print("Nhap tinh trang (Moi/Cu): ");
        tinhTrang = sc.nextLine();
    }

    @Override
    public double tinhTongTien() {
        if (tinhTrang.equalsIgnoreCase("Moi")) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Tinh trang: " + tinhTrang);
        System.out.println("Tong tien: " + tinhTongTien());
    }
}