package QuanLySachThuVien.BTT10;
import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;
    
    public SachGiaoKhoa() {
    }
    public SachGiaoKhoa(String maSach, double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }
    public String getTinhTrang() {
        return tinhTrang;
    }
    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }
    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return donGia * soLuong;
        } else if (tinhTrang.equalsIgnoreCase("cu")) {
            return donGia * soLuong * 0.5;
        } else {
            return 0;
        }
    }
    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Tinh trang: " + tinhTrang);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}