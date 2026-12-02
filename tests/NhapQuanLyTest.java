import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import models.*;
import quanly.*;

public class NhapQuanLyTest {
    public static void main(String[] args) {
        String dauVao = String.join("\n",
                "2", "1", "KH01", "An", "0123", "HCM", "0",
                "3", "KH01", "Binh", "0456", "HN", "0",
                "2", "1", "NV01", "An", "0123", "Sang", "0",
                "3", "NV01", "Binh", "0456", "Chieu", "0",
                "2", "1", "NCC01", "Cong ty A", "0123", "HCM", "0",
                "3", "NCC01", "Cong ty B", "0456", "HN", "0",
                "2", "1", "L01", "Loai A", "Mo ta A", "0",
                "3", "L01", "Loai B", "Mo ta B", "0", "");
        System.setIn(new ByteArrayInputStream(dauVao.getBytes(StandardCharsets.UTF_8)));

        QuanLyKhachHang qlKH = new QuanLyKhachHang();
        qlKH.menuChinh();
        KhachHang kh = qlKH.getDanhSachKhachHang().timTheoMa("KH01");
        TestSupport.dung(kh != null && kh.getHoTen().equals("An"));
        qlKH.menuChinh();
        TestSupport.dung(qlKH.getDanhSachKhachHang().timTheoMa("KH01") == kh);
        TestSupport.dung(kh.getHoTen().equals("Binh") && kh.getSoDienThoai().equals("0456") && kh.getDiaChi().equals("HN"));

        QuanLyNhanVien qlNV = new QuanLyNhanVien();
        qlNV.menuChinh();
        NhanVien nv = qlNV.getDanhSachNhanVien().timTheoMa("NV01");
        TestSupport.dung(nv != null && nv.getHoTen().equals("An"));
        qlNV.menuChinh();
        TestSupport.dung(qlNV.getDanhSachNhanVien().timTheoMa("NV01") == nv);
        TestSupport.dung(nv.getHoTen().equals("Binh") && nv.getSoDienThoai().equals("0456") && nv.getCaLamViec().equals("Chieu"));

        QuanLyNhaCungCap qlNCC = new QuanLyNhaCungCap();
        qlNCC.menuChinh();
        NhaCungCap ncc = qlNCC.getDanhSachNhaCungCap().timTheoMa("NCC01");
        TestSupport.dung(ncc != null && ncc.getTenNhaCungCap().equals("Cong ty A"));
        qlNCC.menuChinh();
        TestSupport.dung(qlNCC.getDanhSachNhaCungCap().timTheoMa("NCC01") == ncc);
        TestSupport.dung(ncc.getTenNhaCungCap().equals("Cong ty B") && ncc.getSoDienThoai().equals("0456") && ncc.getDiaChi().equals("HN"));

        QuanLyLoaiSP qlLoai = new QuanLyLoaiSP();
        qlLoai.menuChinh();
        LoaiSP loai = qlLoai.getDanhSachLoaiSP().timTheoMa("L01");
        TestSupport.dung(loai != null && loai.getTenLoaiSP().equals("Loai A"));
        qlLoai.menuChinh();
        TestSupport.dung(qlLoai.getDanhSachLoaiSP().timTheoMa("L01") == loai);
        TestSupport.dung(loai.getTenLoaiSP().equals("Loai B") && loai.getMoTa().equals("Mo ta B"));
        System.out.println("NhapQuanLyTest OK");
    }
}
