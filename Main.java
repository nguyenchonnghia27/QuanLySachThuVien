import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhSach = new ArrayList<>();

        System.out.print("Nhập số lượng sách cần quản lý: ");
        int n = Integer.parseInt(sc.nextLine());

        // 1. Nhập danh sách các loại sách
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhập thông tin sách thứ " + (i + 1) + " ---");
            System.out.print("Chọn loại sách (1 - Sách giáo khoa, 2 - Sách tham khảo): ");
            int chon = Integer.parseInt(sc.nextLine());

            Sach s;
            if (chon == 1) {
                s = new SachGiaoKhoa();
            } else {
                s = new SachThamKhao();
            }
            s.nhap(sc);
            danhSach.add(s);
        }

        // 2. Xuất danh sách các loại sách
        System.out.println("\n=== DANH SÁCH CÁC LOẠI SÁCH ===");
        for (Sach s : danhSach) {
            s.xuat();
        }

        // 3. Tính tổng thành tiền cho từng loại & chuẩn bị dữ liệu tính TBC đơn giá STK
        double tongTienSGK = 0;
        double tongTienSTK = 0;
        double tongDonGiaSTK = 0;
        int demSTK = 0;

        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tongTienSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongTienSTK += s.tinhThanhTien();
                tongDonGiaSTK += s.getDonGia();
                demSTK++;
            }
        }

        System.out.printf("\nTổng thành tiền Sách giáo khoa: %.0f\n", tongTienSGK);
        System.out.printf("Tổng thành tiền Sách tham khảo: %.0f\n", tongTienSTK);

        // 4. Tính trung bình cộng đơn giá của các sách tham khảo
        if (demSTK > 0) {
            System.out.printf("Trung bình cộng đơn giá Sách tham khảo: %.2f\n", (tongDonGiaSTK / demSTK));
        } else {
            System.out.println("Không có sách tham khảo trong danh sách.");
        }

        // 5. Xuất ra các sách giáo khoa của nhà xuất bản X
        System.out.print("\nNhập tên nhà xuất bản X cần tìm: ");
        String nxbCanTim = sc.nextLine();
        System.out.println("=== SÁCH GIÁO KHOA CỦA NXB " + nxbCanTim.toUpperCase() + " ===");
        boolean timThay = false;
        
        for (Sach s : danhSach) {
            // Kiểm tra vừa là Sách giáo khoa, vừa trùng tên NXB (không phân biệt hoa thường)
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxbCanTim)) {
                s.xuat();
                timThay = true;
            }
        }
        
        if (!timThay) {
            System.out.println("Không tìm thấy sách giáo khoa nào của nhà xuất bản này.");
        }
        
        sc.close();
    }
}