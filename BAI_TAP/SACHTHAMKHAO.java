package BAI_TAP;

class SACHTHAMKHAO extends SACH implements TongTien {
    private double thue;

    @Override
    public void nhap() {
        super.nhap();

        System.out.print("Nhap thue: ");
        thue = Double.parseDouble(sc.nextLine());
    }

    @Override
    public double tinhTongTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Thue: " + thue);
        System.out.println("Tong tien: " + tinhTongTien());
    }
}
