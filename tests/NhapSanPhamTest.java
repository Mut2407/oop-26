import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import models.*;
import quanly.QuanLySanPham;

public class NhapSanPhamTest {
    public static void main(String[] args) {
        LoaiSP loai = new LoaiSP("L01", "The thao", "Mo ta");
        SanPham giay = new GiayTheThao();
        try (Scanner sc = new Scanner("Giay\nNike\n500000\n42\nDen\nVai\nCao su\n")) {
            giay.nhap(sc, "SP01", loai);
        }
        TestSupport.dung(giay.kiemTraHopLe() && giay.getLoaiSP() == loai);
        TestSupport.dung(((GiayTheThao) giay).getKichCoGiay() == 42);
        TestSupport.dung(((GiayTheThao) giay).getLoaiDeGiay().equals("Cao su"));
        TestSupport.dung(giay.taoBanNhapMoi() instanceof GiayTheThao);
        TestSupport.dung(giay.taoBanNhapMoi() != giay);
        TestSupport.dung(giay.toDongFile().equals("GIAY|SP01|Giay|Nike|500000|0|L01|42.0|Den|Vai|Cao su"));

        SanPham dungCu = new DungCuTheThao();
        try (Scanner sc = new Scanner("Bong\nAdidas\n250000\nBong da\nDa\n0.45\n")) {
            dungCu.nhap(sc, "SP02", loai);
        }
        TestSupport.dung(dungCu.kiemTraHopLe() && dungCu.getMaSanPham().equals("SP02"));
        TestSupport.dung(((DungCuTheThao) dungCu).getMonTheThao().equals("Bong da"));
        TestSupport.dung(((DungCuTheThao) dungCu).getKhoiLuongKg() == 0.45);
        TestSupport.tien("250000", dungCu.getGiaBan());
        TestSupport.dung(dungCu.taoBanNhapMoi() instanceof DungCuTheThao);
        TestSupport.dung(dungCu.toDongFile().equals("DUNG_CU|SP02|Bong|Adidas|250000|0|L01|Bong da|Da|0.45"));

        nhapSai(new GiayTheThao(), loai, "\n");
        nhapSai(new GiayTheThao(), loai, "Giay|loi\n");
        nhapSai(new GiayTheThao(), loai, "Giay\nNike\n-1\n");
        nhapSai(new GiayTheThao(), loai, "Giay\nNike\n0\nNaN\n");
        nhapSai(new GiayTheThao(), loai, "Giay\nNike\n0\n0\n");
        nhapSai(new DungCuTheThao(), loai, "Bong\nAdidas\n0\nBong da\nDa\nInfinity\n");
        nhapSai(new DungCuTheThao(), loai, "Bong\nAdidas\n0\nBong da\nDa\n-1\n");

        String dauVao = String.join("\n",
                "5", "3", "0",
                "2", "1", "LOI", "1", "Giay", "Nike", "-1",
                "2", "3",
                "SP01", "1", "Giay", "Nike", "500000", "42", "Den", "Vai", "Cao su", "10",
                "SP02", "2", "Bong", "Adidas", "250000", "Bong da", "Da", "0.45", "20",
                "SP03", "1", "Giay khac", "Nike", "400000", "40", "Den", "Vai", "Cao su", "0", "0",
                "5", "3", "1", "5", "3", "2", "0",
                "3", "SP01", "Giay moi", "Nike", "600000", "43", "Trang", "Da", "Cao su", "7",
                "3", "SP02", "Bong moi", "Adidas", "300000", "Bong ro", "Cao su", "0.6", "15", "0",
                "3", "SP01", "Giay loi", "Nike", "-1", "");
        System.setIn(new ByteArrayInputStream(dauVao.getBytes(StandardCharsets.UTF_8)));
        QuanLySanPham ql = new QuanLySanPham();
        ql.menuChinh();
        TestSupport.dung(ql.getDanhSachLoaiSP().getSoLuong() == 0);
        boolean themSai = false;
        try {
            ql.menuChinh();
        } catch (IllegalArgumentException e) {
            themSai = true;
        }
        TestSupport.dung(themSai && ql.getDanhSachLoaiSP().getSoLuong() == 0);
        TestSupport.dung(ql.getDanhSachSanPham().getSoLuong() == 0);
        ql.menuChinh();
        giay = ql.getDanhSachSanPham().timTheoMa("SP01");
        dungCu = ql.getDanhSachSanPham().timTheoMa("SP02");
        TestSupport.dung(giay instanceof GiayTheThao && giay.getSoLuongTon() == 10);
        TestSupport.dung(dungCu instanceof DungCuTheThao && dungCu.getSoLuongTon() == 20);
        TestSupport.dung(ql.getDanhSachLoaiSP().getSoLuong() == 2);
        TestSupport.dung(giay.getLoaiSP() == ql.getDanhSachLoaiSP().timTheoMa("GIAY"));
        TestSupport.dung(dungCu.getLoaiSP() == ql.getDanhSachLoaiSP().timTheoMa("DC"));
        TestSupport.dung(ql.getDanhSachSanPham().timTheoMa("SP03").getLoaiSP() == giay.getLoaiSP());
        ByteArrayOutputStream ketQua = new ByteArrayOutputStream();
        PrintStream manHinh = System.out;
        try (PrintStream ghi = new PrintStream(ketQua, true, StandardCharsets.UTF_8)) {
            System.setOut(ghi);
            ql.menuChinh();
        } finally {
            System.setOut(manHinh);
        }
        String hienThi = ketQua.toString(StandardCharsets.UTF_8);
        TestSupport.dung(hienThi.contains("Tim thay: 2 san pham.") && hienThi.contains("Tim thay: 1 san pham."));
        TestSupport.dung(!hienThi.contains("Ma loai SP:") && !hienThi.contains("Chon: Chon:"));
        ql.getDanhSachLoaiSP().them(loai);
        giay.setLoaiSP(loai);
        ql.menuChinh();
        TestSupport.dung(ql.getDanhSachSanPham().timTheoMa("SP01") == giay);
        TestSupport.dung(ql.getDanhSachSanPham().timTheoMa("SP02") == dungCu);
        TestSupport.dung(giay.getTenSanPham().equals("Giay moi") && giay.getSoLuongTon() == 7);
        TestSupport.dung(((GiayTheThao) giay).getKichCoGiay() == 43);
        TestSupport.dung(dungCu.getTenSanPham().equals("Bong moi") && dungCu.getSoLuongTon() == 15);
        TestSupport.dung(((DungCuTheThao) dungCu).getKhoiLuongKg() == 0.6);
        TestSupport.dung(giay.getLoaiSP() == loai);
        TestSupport.dung(dungCu.getLoaiSP() == ql.getDanhSachLoaiSP().timTheoMa("DC"));
        boolean tuChoi = false;
        try {
            ql.menuChinh();
        } catch (IllegalArgumentException e) {
            tuChoi = true;
        }
        TestSupport.dung(tuChoi && giay.getTenSanPham().equals("Giay moi") && giay.getSoLuongTon() == 7);
        System.out.println("NhapSanPhamTest OK");
    }

    private static void nhapSai(SanPham sp, LoaiSP loai, String dauVao) {
        boolean tuChoi = false;
        try (Scanner sc = new Scanner(dauVao)) {
            sp.nhap(sc, "SP01", loai);
        } catch (IllegalArgumentException e) {
            tuChoi = true;
        }
        TestSupport.dung(tuChoi);
    }
}
