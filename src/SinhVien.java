import java.util.ArrayList;
import java.util.List;

public class SinhVien {
    private String maSV;
    private String ten;
    private int tuoi;
    private String gioiTinh;
    private List<Double> diem = new ArrayList<>();

    public SinhVien(String maSV, String ten, int tuoi, String gioiTinh) {
        this.maSV = maSV;
        this.ten = ten;
        this.tuoi = tuoi;
        this.gioiTinh = gioiTinh;
    }

    public String getMaSV() { return maSV; }
    public String getTen() { return ten; }
    public int getTuoi() { return tuoi; }

    public void addDiem(double d) { diem.add(d); }

    public double tinhDiemTB() {
        if (diem.isEmpty()) return 0;
        double sum = 0;
        for (double x : diem) sum += x;
        return sum / diem.size();
    }

    @Override
    public String toString() {
        return maSV + " - " + ten + " - " + tuoi + " - " + gioiTinh + " - DTB: " + tinhDiemTB();
    }
}
