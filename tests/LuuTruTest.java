import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;
import models.*;
import danhsach.LuuTruFileText;
import quanly.QuanLyCuaHang;

public class LuuTruTest {
    public static void main(String[] args) throws Exception {
        KiemThu.kiemThuLuuTruFile();
        QuanLyCuaHang ql = new QuanLyCuaHang();
        LoaiSP loai = new LoaiSP("TESTLOAI", "The thao", "Kiem thu");
        TestSupport.dung(ql.getDanhSachLoaiSP().them(loai));
        SanPham giay = new GiayTheThao("TESTGIAY", "Giay", "Nike", new BigDecimal("500000.50"), loai,
                42, "Den", "Vai", "Cao su");
        SanPham dungCu = new DungCuTheThao("TESTDC", "Bong", "Adidas", new BigDecimal("250000"), loai,
                "Bong da", "Da", 0.45);
        giay.capNhatTon(7);
        dungCu.capNhatTon(15);
        TestSupport.dung(ql.getDanhSachSanPham().them(giay));
        TestSupport.dung(ql.getDanhSachSanPham().them(dungCu));
        Path thuMuc = Files.createTempDirectory(Files.createDirectories(Path.of("out")), "luutru-test-");
        try {
            LuuTruFileText luuTru = new LuuTruFileText(thuMuc.toString());
            luuTru.ghiDuLieu(ql);
            List<String> cacDong = Files.readAllLines(thuMuc.resolve("sanpham.txt"), StandardCharsets.UTF_8);
            TestSupport.dung(cacDong.contains(giay.toDongFile()) && cacDong.contains(dungCu.toDongFile()));
            TestSupport.dung(ql.getDanhSachSanPham().xoa("TESTGIAY"));
            TestSupport.dung(ql.getDanhSachSanPham().xoa("TESTDC"));
            TestSupport.dung(ql.getDanhSachLoaiSP().xoa("TESTLOAI"));
            luuTru.docDuLieu(ql);
            SanPham giayDoc = ql.getDanhSachSanPham().timTheoMa("TESTGIAY");
            SanPham dungCuDoc = ql.getDanhSachSanPham().timTheoMa("TESTDC");
            TestSupport.dung(giayDoc instanceof GiayTheThao && giayDoc != giay);
            TestSupport.dung(dungCuDoc instanceof DungCuTheThao && dungCuDoc != dungCu);
            TestSupport.dung(giayDoc.toDongFile().equals(giay.toDongFile()));
            TestSupport.dung(dungCuDoc.toDongFile().equals(dungCu.toDongFile()));
            TestSupport.dung(giayDoc.getLoaiSP() == ql.getDanhSachLoaiSP().timTheoMa("TESTLOAI"));
        } finally {
            try (DirectoryStream<Path> cacFile = Files.newDirectoryStream(thuMuc)) {
                for (Path file : cacFile) Files.delete(file);
            }
            Files.delete(thuMuc);
        }
        System.out.println("LuuTruTest OK");
    }
}
