package quanly;

import models.NhanVien;

public class QuanLyNhanVien extends QuanLyCuaHang {

    @Override
    public void menuChinh() {
        int chon;
        do {
            System.out.println("\n=== QUAN LY NHAN VIEN ===");
            System.out.println("1. Xem danh sach");
            System.out.println("2. Them");
            System.out.println("3. Sua");
            System.out.println("4. Xoa");
            System.out.println("5. Tim kiem");
            System.out.println("0. Quay lai");
            chon = nhapSoNguyen("Chon: ", 0, 5);
            switch (chon) {
                case 1 -> dsNhanVien.xuat();
                case 2 -> themNhanVien();
                case 3 -> suaNhanVien();
                case 4 -> xoaNhanVien();
                case 5 -> timNhanVien();
                case 0 -> System.out.println("Quay lai...");
                default -> System.out.println("Lua chon khong hop le.");
            }
        } while (chon != 0);
    }

    private void themNhanVien() {
        int n = nhapSoNguyen("Nhap so luong can them (1-100): ", 1, 100);
        for (int i = 0; i < n; i++) {
            if (n > 1) System.out.println("\n-- Nhap phan tu thu " + (i + 1) + " --");
            String ma = nhapChuoi("Ma moi: ");
            boolean ok = dsNhanVien.them(nhapNhanVien(ma));
            System.out.println(ok ? "Them thanh cong!" : "Them that bai (ma da ton tai).");
        }
    }

    private void suaNhanVien() {
        String ma = nhapChuoi("Ma can sua: ");
        boolean ok = dsNhanVien.sua(ma, nhapNhanVien(ma));
        System.out.println(ok ? "Sua thanh cong!" : "Khong tim thay ma can sua!");
    }

    private NhanVien nhapNhanVien(String ma) {
        return new NhanVien(ma, nhapChuoi("Ho ten: "), nhapChuoi("SDT: "), nhapChuoi("Ca lam viec: "));
    }

    private void xoaNhanVien() {
        String ma = nhapChuoi("Ma can xoa: ");
        boolean ok = dsNhanVien.xoa(ma);
        System.out.println(ok ? "Xoa thanh cong!" : "Khong tim thay ma can xoa!");
    }

    private void timNhanVien() {
        NhanVien[] kq = dsNhanVien.timKiem(nhapChuoi("Ma/ten/SDT can tim: "));
        for (NhanVien nv : kq) {
            System.out.println(nv.hienThiThongTin());
        }
        System.out.println("Tim thay: " + kq.length);
    }

}
