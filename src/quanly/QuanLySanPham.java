package quanly;

import models.DungCuTheThao;
import models.GiayTheThao;
import models.LoaiSP;
import models.SanPham;

public class QuanLySanPham extends QuanLyCuaHang {

    @Override
    public void menuChinh() {
        int chon;
        do {
            System.out.println("\n=== QUAN LY SAN PHAM ===");
            System.out.println("1. Xem danh sach");
            System.out.println("2. Them");
            System.out.println("3. Sua");
            System.out.println("4. Xoa");
            System.out.println("5. Tim kiem");
            System.out.println("0. Quay lai");
            chon = nhapSoNguyen("Chon: ", 0, 5);
            switch (chon) {
                case 1 -> dsSanPham.xuat();
                case 2 -> themSanPham();
                case 3 -> suaSanPham();
                case 4 -> xoaSanPham();
                case 5 -> timSanPham();
                case 0 -> System.out.println("Quay lai...");
                default -> System.out.println("Lua chon khong hop le.");
            }
        } while (chon != 0);
    }

    private void themSanPham() {
        int n = nhapSoNguyen("Nhap so luong can them (1-100): ", 1, 100);
        for (int i = 0; i < n; i++) {
            if (n > 1) System.out.println("\n-- Nhap phan tu thu " + (i + 1) + " --");
            String ma = nhapChuoi("Ma moi: ");
            SanPham sp = nhapSanPham(ma, null);
            boolean ok = dsSanPham.them(sp);
            if (ok) dsLoaiSP.them(sp.getLoaiSP());
            System.out.println(ok ? "Them san pham thanh cong!" : "Them that bai (ma da ton tai hoac sai du lieu).");
        }
    }

    private void suaSanPham() {
        String ma = nhapChuoi("Ma can sua: ");
        SanPham cu = dsSanPham.timTheoMa(ma);
        if (cu == null) {
            System.out.println("Khong tim thay san pham!");
            return;
        }
        SanPham moi = nhapSanPham(cu.getMaSanPham(), cu);
        boolean ok = dsSanPham.sua(ma, moi);
        if (ok) {
            cu.capNhatTon(moi.getSoLuongTon() - cu.getSoLuongTon());
            System.out.println("Sua san pham thanh cong!");
        } else {
            System.out.println("Sua that bai!");
        }
    }

    private void xoaSanPham() {
        String ma = nhapChuoi("Ma can xoa: ");
        boolean ok = dsSanPham.xoa(ma);
        System.out.println(ok ? "Xoa thanh cong!" : "Khong tim thay ma can xoa!");
    }

    private void timSanPham() {
        System.out.println("1. Tim theo ma hoac ten");
        System.out.println("2. Tim theo khoang gia");
        System.out.println("3. Loc theo loai san pham");
        int chon = nhapSoNguyen("Chon: ", 1, 3);
        SanPham[] kq;
        if (chon == 1) {
            kq = dsSanPham.timKiem(nhapChuoi("Nhap tu khoa ma/ten: "));
        } else if (chon == 2) {
            kq = dsSanPham.timKiem(nhapTien("Gia tu: "), nhapTien("Gia den: "));
        } else {
            LoaiSP[] cacLoai = dsLoaiSP.getTatCa();
            if (cacLoai.length == 0) {
                System.out.println("Chua co loai san pham.");
                return;
            }
            for (int i = 0; i < cacLoai.length; i++) {
                System.out.println((i + 1) + ". " + cacLoai[i].getTenLoaiSP());
            }
            int loai = nhapSoNguyen("Chon loai san pham: ", 1, cacLoai.length);
            kq = dsSanPham.locTheoLoaiSP(cacLoai[loai - 1].getMaLoaiSP());
        }
        for (SanPham sp : kq) {
            System.out.println(sp.hienThiThongTin());
        }
        System.out.println("Tim thay: " + kq.length + " san pham.");
    }

    private SanPham nhapSanPham(String ma, SanPham cu) {
        SanPham sp;
        LoaiSP loaiSP;
        if (cu == null) {
            int loai = nhapSoNguyen("1. Giay the thao  2. Dung cu the thao: ", 1, 2);
            sp = loai == 1 ? new GiayTheThao() : new DungCuTheThao();
            loaiSP = layLoaiSP(loai);
        } else {
            sp = cu.taoBanNhapMoi();
            loaiSP = cu.getLoaiSP();
        }
        sp.nhap(sc, ma, loaiSP);
        sp.capNhatTon(nhapSoNguyen("So luong ton kho: ", 0, Integer.MAX_VALUE));
        return sp;
    }

    private LoaiSP layLoaiSP(int loai) {
        String ma = loai == 1 ? "GIAY" : "DC";
        LoaiSP x = dsLoaiSP.timTheoMa(ma);
        if (x == null) {
            String ten = loai == 1 ? "Giay the thao" : "Dung cu the thao";
            x = new LoaiSP(ma, ten, ten);
        }
        return x;
    }

}
