package QuanLySachThuVien.BTT10;
import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;
    
    public SachThamKhao() {
    }
    public SachThamKhao(String maSach, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }
    public double getThue() {
        return thue;
    }
    public void setThue(double thue) {
        this.thue = thue;
    }
    @Override
    public double tinhThanhTien() {
        return donGia * soLuong + thue;
    }
    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}