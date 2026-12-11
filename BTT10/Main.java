package QuanLySachThuVien.BTT10;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhSachSach = new ArrayList<>();

        System.out.print("Nhap so luong sach trong thu vien: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhap thong tin cuon sach thu " + (i + 1) + " ---");
            System.out.print("Chon loai sach (1 - Sach giao khoa, 2 - Sach tham khao): ");
            int loai = Integer.parseInt(sc.nextLine());

            System.out.print("Nhap ma sach: ");
            String maSach = sc.nextLine();
            System.out.print("Nhap don gia: ");
            double donGia = Double.parseDouble(sc.nextLine());
            System.out.print("Nhap so luong: ");
            int soLuong = Integer.parseInt(sc.nextLine());
            System.out.print("Nhap nha xuat ban: ");
            String nhaXuatBan = sc.nextLine();

            if (loai == 1) {
                System.out.print("Nhap tinh trang (moi/cu): ");
                String tinhTrang = sc.nextLine();
                danhSachSach.add(new SachGiaoKhoa(maSach, donGia, soLuong, nhaXuatBan, tinhTrang));
            } else {
                System.out.print("Nhap thue: ");
                double thue = Double.parseDouble(sc.nextLine());
                danhSachSach.add(new SachThamKhao(maSach, donGia, soLuong, nhaXuatBan, thue));
            }
        }

        // Xuất thông tin và tính tổng tiền tất cả cuốn sách
        System.out.println("\n=== DANH SACH SACH TRONG THU VIEN ===");
        double tongTien = 0;
        for (Sach s : danhSachSach) {
            s.xuat();
            System.out.println("--------------------");
            tongTien += s.tinhThanhTien();
        }

        System.out.printf("=> Tong tien cua tat ca cac cuon sach trong thu vien: %.2f\n", tongTien);
        sc.close();
    }
}