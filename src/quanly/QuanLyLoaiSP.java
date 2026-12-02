package quanly;

import models.LoaiSP;

public class QuanLyLoaiSP extends QuanLyCuaHang {

    @Override
    public void menuChinh() {
        int chon;
        do {
            System.out.println("\n=== QUAN LY LOAI SAN PHAM ===");
            System.out.println("1. Xem danh sach");
            System.out.println("2. Them");
            System.out.println("3. Sua");
            System.out.println("4. Xoa");
            System.out.println("5. Tim kiem");
            System.out.println("0. Quay lai");
            chon = nhapSoNguyen("Chon: ", 0, 5);
            switch (chon) {
                case 1 -> dsLoaiSP.xuat();
                case 2 -> themLoaiSP();
                case 3 -> suaLoaiSP();
                case 4 -> xoaLoaiSP();
                case 5 -> timLoaiSP();
                case 0 -> System.out.println("Quay lai...");
                default -> System.out.println("Lua chon khong hop le.");
            }
        } while (chon != 0);
    }

    private void themLoaiSP() {
        int n = nhapSoNguyen("Nhap so luong can them (1-100): ", 1, 100);
        for (int i = 0; i < n; i++) {
            if (n > 1) System.out.println("\n-- Nhap phan tu thu " + (i + 1) + " --");
            String ma = nhapChuoi("Ma moi: ");
            boolean ok = dsLoaiSP.them(nhapLoaiSP(ma));
            System.out.println(ok ? "Them thanh cong!" : "Them that bai (ma da ton tai).");
        }
    }

    private void suaLoaiSP() {
        String ma = nhapChuoi("Ma can sua: ");
        boolean ok = dsLoaiSP.sua(ma, nhapLoaiSP(ma));
        System.out.println(ok ? "Sua thanh cong!" : "Khong tim thay ma can sua!");
    }

    private LoaiSP nhapLoaiSP(String ma) {
        return new LoaiSP(ma, nhapChuoi("Ten loai: "), nhapChuoi("Mo ta: "));
    }

    private void xoaLoaiSP() {
        String ma = nhapChuoi("Ma can xoa: ");
        boolean ok = dsLoaiSP.xoa(ma);
        System.out.println(ok ? "Xoa thanh cong!" : "Khong tim thay ma can xoa!");
    }

    private void timLoaiSP() {
        LoaiSP[] kq = dsLoaiSP.timKiem(nhapChuoi("Ma/ten loai can tim: "));
        for (LoaiSP x : kq) {
            System.out.println(x.hienThiThongTin());
        }
        System.out.println("Tim thay: " + kq.length);
    }

}
