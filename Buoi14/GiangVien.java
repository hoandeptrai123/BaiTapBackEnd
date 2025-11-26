import java.util.ArrayList;
import java.util.List;

public class GiangVien {
    private String ten;
    private int tuoi;
    private String gioiTinh;
    private double luong;
    private List<SinhVien> danhSachHocVien = new ArrayList<>();

    public GiangVien(String ten, int tuoi, String gioiTinh, double luong) {
        this.ten = ten;
        this.tuoi = tuoi;
        this.gioiTinh = gioiTinh;
        this.luong = luong;
    }

    public void addHocVien(SinhVien sv) {
        danhSachHocVien.add(sv);
    }

    public void printHocVien() {
        for (SinhVien sv : danhSachHocVien) {
            System.out.println(sv);
        }
    }
}
