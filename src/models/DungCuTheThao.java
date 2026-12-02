package models;

import java.math.BigDecimal;
import java.util.Scanner;

public class DungCuTheThao extends SanPham {
    private String monTheThao;
    private String vatLieu;
    private double khoiLuongKg;


    //không tham số
    public DungCuTheThao() {
        monTheThao = "";
        vatLieu = "";
        khoiLuongKg = 0;
    }

    //có tham số
    public DungCuTheThao(String maSanPham, String tenSanPham, String thuongHieu,
            BigDecimal giaBan, LoaiSP loaiSP, String monTheThao, String vatLieu, double khoiLuongKg) {
        super(maSanPham, tenSanPham, thuongHieu, giaBan, loaiSP);
        setMonTheThao(monTheThao);
        setVatLieu(vatLieu);
        setKhoiLuongKg(khoiLuongKg);
    }

    @Override
    public void nhap(Scanner sc, String ma, LoaiSP loaiSP) {
        super.nhap(sc, ma, loaiSP);
        setMonTheThao(nhapChuoi(sc, "Mon the thao: "));
        setVatLieu(nhapChuoi(sc, "Vat lieu: "));
        setKhoiLuongKg(Double.parseDouble(nhapChuoi(sc, "Khoi luong (kg): ")));
    }

    public String getMonTheThao() {
        return monTheThao;
    }

    public void setMonTheThao(String monTheThao) {
        kiemTraChuoi(monTheThao);
        this.monTheThao = monTheThao;
    }

    public String getVatLieu() {
        return vatLieu;
    }

    public void setVatLieu(String vatLieu) {
        kiemTraChuoi(vatLieu);
        this.vatLieu = vatLieu;
    }

    public double getKhoiLuongKg() {
        return khoiLuongKg;
    }

    public void setKhoiLuongKg(double khoiLuongKg) {
        if (!Double.isFinite(khoiLuongKg) || khoiLuongKg <= 0)
            throw new IllegalArgumentException("Kich co/khoi luong phai > 0.");
        this.khoiLuongKg = khoiLuongKg;
    }

    @Override
    public boolean kiemTraHopLe() {
        return super.kiemTraHopLe() && !monTheThao.isEmpty() && !vatLieu.isEmpty() && khoiLuongKg > 0;
    }

    @Override
    public void capNhatTu(SanPham moi) {
        super.capNhatTu(moi);
        DungCuTheThao sp = (DungCuTheThao) moi;
        setMonTheThao(sp.getMonTheThao());
        setVatLieu(sp.getVatLieu());
        setKhoiLuongKg(sp.getKhoiLuongKg());
    }

    @Override
    public String hienThiThongTin() {
        return "DungCuTheThao | " + thongTinChung()
                + " | " + monTheThao + " | " + vatLieu + " | " + khoiLuongKg;
    }

    @Override
    public SanPham taoBanNhapMoi() {
        return new DungCuTheThao();
    }

    @Override
    public String toDongFile() {
        return "DUNG_CU|" + duLieuChung() + "|" + monTheThao + "|" + vatLieu + "|" + khoiLuongKg;
    }

}
