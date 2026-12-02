package quanly;

import models.Kho;
import danhsach.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

public class QuanLyCuaHang {
    //static
    protected static DanhSachSanPham dsSanPham = new DanhSachSanPham();
    protected static DanhSachLoaiSP dsLoaiSP = new DanhSachLoaiSP();
    protected static DanhSachKhachHang dsKhachHang = new DanhSachKhachHang();
    protected static DanhSachNhanVien dsNhanVien = new DanhSachNhanVien();
    protected static DanhSachNhaCungCap dsNhaCungCap = new DanhSachNhaCungCap();
    protected static DanhSachHoaDon dsHoaDon = new DanhSachHoaDon();
    protected static DanhSachPhieuNhap dsPhieuNhap = new DanhSachPhieuNhap();
    protected static Kho kho = new Kho(dsSanPham);
    protected static LuuTruFileText luuTru = new LuuTruFileText("data");

    // Scanner chung cho toàn bộ
    @SuppressWarnings("resource")
    public static final Scanner sc = new Scanner(System.in, "UTF-8");

    public QuanLyCuaHang() {
    }

    //Nạp dữ liệu từ file 
    public static void docDuLieu() {
        try {
            luuTru.docDuLieu(new QuanLyCuaHang());
            System.out.println("Nap du lieu tu file thanh cong.");
        } catch (IOException e) {
            System.out.println("Loi khi nap du lieu: " + e.getMessage());
        }
    }

    // Ghi tất cả dữ liệu ra file
    public static void ghiDuLieu() {
        try {
            luuTru.ghiDuLieu(new QuanLyCuaHang());
            System.out.println("Da ghi toan bo du lieu ra file.");
        } catch (IOException e) {
            System.out.println("Loi khi ghi du lieu: " + e.getMessage());
        }
    }

    // Phương thức chung
    public void menuChinh() {
    }

    protected String nhapChuoi(String loiNhac) {
        System.out.print(loiNhac);
        String giaTri = sc.nextLine().trim();
        if (giaTri.isEmpty() || giaTri.contains("|") || giaTri.contains("\n") || giaTri.contains("\r"))
            throw new IllegalArgumentException("Chuoi khong duoc rong, chua dau | hay xuong dong.");
        return giaTri;
    }

    protected int nhapSoNguyen(String loiNhac, int min, int max) {
        int giaTri = Integer.parseInt(nhapChuoi(loiNhac));
        if (giaTri < min || giaTri > max)
            throw new IllegalArgumentException("Nhap so nguyen tu " + min + " den " + max + ".");
        return giaTri;
    }

    protected BigDecimal nhapTien(String loiNhac) {
        BigDecimal giaTri = new BigDecimal(nhapChuoi(loiNhac));
        if (giaTri.signum() < 0)
            throw new IllegalArgumentException("So tien phai >= 0.");
        return giaTri;
    }

    protected LocalDate nhapNgay(String loiNhac) {
        return LocalDate.parse(nhapChuoi(loiNhac + " (yyyy-MM-dd): "));
    }

    // Getter
    public DanhSachSanPham getDanhSachSanPham() { return dsSanPham; }
    public DanhSachLoaiSP getDanhSachLoaiSP() { return dsLoaiSP; }
    public DanhSachKhachHang getDanhSachKhachHang() { return dsKhachHang; }
    public DanhSachNhanVien getDanhSachNhanVien() { return dsNhanVien; }
    public DanhSachNhaCungCap getDanhSachNhaCungCap() { return dsNhaCungCap; }
    public DanhSachHoaDon getDanhSachHoaDon() { return dsHoaDon; }
    public DanhSachPhieuNhap getDanhSachPhieuNhap() { return dsPhieuNhap; }
    public Kho getKho() { return kho; }

    // Thống kê dùng chung
    public static void thongKeTongTien() {
        BigDecimal thu = dsHoaDon.thongKeTongTien();
        BigDecimal chi = dsPhieuNhap.thongKeTongTien();
        BigDecimal loiNhuan = thu.subtract(chi);
        System.out.println("\n===== THONG KE DOANH THU TONG =====");
        System.out.println("Tong Thu (Hoa don):    " + thu.toPlainString());
        System.out.println("Tong Chi (Phieu nhap):  " + chi.toPlainString());
        System.out.println("Loi Nhuan:              " + loiNhuan.toPlainString());
    }

    public static void thongKeTheoKhoang(LocalDate tu, LocalDate den) {
        BigDecimal thu = dsHoaDon.thongKeTongTien(tu, den);
        BigDecimal chi = dsPhieuNhap.thongKeTongTien(tu, den);
        BigDecimal loiNhuan = thu.subtract(chi);
        System.out.println("\n===== THONG KE DOANH THU TU " + tu + " DEN " + den + " =====");
        System.out.println("Tong Thu (Hoa don):    " + thu.toPlainString());
        System.out.println("Tong Chi (Phieu nhap):  " + chi.toPlainString());
        System.out.println("Loi Nhuan:              " + loiNhuan.toPlainString());
    }

    public static void traCuuTonKho(String maSP) {
        int ton = kho.traCuuTon(maSP);
        if (ton < 0) {
            System.out.println("Khong tim thay san pham co ma: " + maSP);
        } else {
            System.out.println("So luong ton hien tai cua " + maSP + ": " + ton);
        }
    }
}
