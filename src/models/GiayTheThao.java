package models;

import java.math.BigDecimal;
import java.util.Scanner;

public class GiayTheThao extends SanPham {
    private double kichCoGiay;
    private String mauSac;
    private String chatLieu;
    private String loaiDeGiay;

    //không tham số
    public GiayTheThao() {
        kichCoGiay = 0;
        mauSac = "";
        chatLieu = "";
        loaiDeGiay = "";
    }

    //có tham số
    public GiayTheThao(String maSanPham, String tenSanPham, String thuongHieu,
            BigDecimal giaBan, LoaiSP loaiSP, double kichCoGiay, String mauSac, String chatLieu, String loaiDeGiay) {
        super(maSanPham, tenSanPham, thuongHieu, giaBan, loaiSP);
        setKichCoGiay(kichCoGiay);
        setMauSac(mauSac);
        setChatLieu(chatLieu);
        setLoaiDeGiay(loaiDeGiay);
    }

    @Override
    public void nhap(Scanner sc, String ma, LoaiSP loaiSP) {
        super.nhap(sc, ma, loaiSP);
        setKichCoGiay(Double.parseDouble(nhapChuoi(sc, "Co giay: ")));
        setMauSac(nhapChuoi(sc, "Mau: "));
        setChatLieu(nhapChuoi(sc, "Chat lieu: "));
        setLoaiDeGiay(nhapChuoi(sc, "Loai de: "));
    }

    public double getKichCoGiay() {
        return kichCoGiay;
    }

    public void setKichCoGiay(double kichCoGiay) {
        if (!Double.isFinite(kichCoGiay) || kichCoGiay <= 0)
            throw new IllegalArgumentException("Kich co/khoi luong phai > 0.");
        this.kichCoGiay = kichCoGiay;
    }

    public String getMauSac() {
        return mauSac;
    }

    public void setMauSac(String mauSac) {
        kiemTraChuoi(mauSac);
        this.mauSac = mauSac;
    }

    public String getChatLieu() {
        return chatLieu;
    }

    public void setChatLieu(String chatLieu) {
        kiemTraChuoi(chatLieu);
        this.chatLieu = chatLieu;
    }

    public String getLoaiDeGiay() {
        return loaiDeGiay;
    }

    public void setLoaiDeGiay(String loaiDeGiay) {
        kiemTraChuoi(loaiDeGiay);
        this.loaiDeGiay = loaiDeGiay;
    }

    @Override
    public boolean kiemTraHopLe() {
        return super.kiemTraHopLe() && kichCoGiay > 0 && !mauSac.isEmpty() && !chatLieu.isEmpty() && !loaiDeGiay.isEmpty();
    }

    @Override
    public void capNhatTu(SanPham moi) {
        super.capNhatTu(moi);
        GiayTheThao sp = (GiayTheThao) moi;
        setKichCoGiay(sp.getKichCoGiay());
        setMauSac(sp.getMauSac());
        setChatLieu(sp.getChatLieu());
        setLoaiDeGiay(sp.getLoaiDeGiay());
    }

    @Override
    public String hienThiThongTin() {
        return "GiayTheThao | " + thongTinChung()
                + " | " + kichCoGiay + " | " + mauSac + " | " + chatLieu + " | " + loaiDeGiay;
    }

    @Override
    public SanPham taoBanNhapMoi() {
        return new GiayTheThao();
    }

    @Override
    public String toDongFile() {
        return "GIAY|" + duLieuChung() + "|" + kichCoGiay + "|" + mauSac + "|" + chatLieu + "|" + loaiDeGiay;
    }

}
