import java.util.*;

public class QuanliSinhVien {
    static List<SinhVien> dsSV = new ArrayList<>();
    static List<GiangVien> dsGV = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Phân học viên vào giảng viên");
            System.out.println("3. Hiển thị danh sách sinh viên");
            System.out.println("4. Tìm sinh viên theo mã");
            System.out.println("5. Xóa sinh viên theo mã");
            System.out.println("6. Tính điểm trung bình sinh viên");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            int ch = Integer.parseInt(sc.nextLine());

            switch (ch) {
                case 1: themSinhVien(); break;
                case 2: phanHocVien(); break;
                case 3: hienThiSV(); break;
                case 4: timSV(); break;
                case 5: xoaSV(); break;
                case 6: tinhDiemTB(); break;
                case 0: return;
            }
        }
    }

    static void themSinhVien() {
        System.out.print("Mã SV: ");
        String ma = sc.nextLine();
        System.out.print("Tên: ");
        String ten = sc.nextLine();
        System.out.print("Tuổi: ");
        int tuoi = Integer.parseInt(sc.nextLine());
        System.out.print("Giới tính: ");
        String gt = sc.nextLine();

        SinhVien sv = new SinhVien(ma, ten, tuoi, gt);
        dsSV.add(sv);

        System.out.println("Thêm thành công!");
    }

    static void phanHocVien() {
        System.out.print("Tên giảng viên: ");
        String ten = sc.nextLine();

        GiangVien gv = new GiangVien(ten, 35, "Nam", 15000000);
        dsGV.add(gv);

        System.out.print("Nhập mã SV cần phân: ");
        String ma = sc.nextLine();

        for (SinhVien sv : dsSV) {
            if (sv.getMaSV().equals(ma)) {
                gv.addHocVien(sv);
                System.out.println("Phân thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy sinh viên!");
    }

    static void hienThiSV() {
        for (SinhVien sv : dsSV) {
            System.out.println(sv);
        }
    }

    static void timSV() {
        System.out.print("Nhập mã SV: ");
        String ma = sc.nextLine();

        for (SinhVien sv : dsSV) {
            if (sv.getMaSV().equals(ma)) {
                System.out.println(sv);
                return;
            }
        }
        System.out.println("Không tìm thấy!");
    }

    static void xoaSV() {
        System.out.print("Nhập mã SV: ");
        String ma = sc.nextLine();

        dsSV.removeIf(sv -> sv.getMaSV().equals(ma));
        System.out.println("Đã xóa (nếu tồn tại).");
    }

    static void tinhDiemTB() {
        System.out.print("Nhập mã SV: ");
        String ma = sc.nextLine();

        for (SinhVien sv : dsSV) {
            if (sv.getMaSV().equals(ma)) {
                System.out.print("Nhập số lượng điểm: ");
                int n = Integer.parseInt(sc.nextLine());

                for (int i = 0; i < n; i++) {
                    System.out.print("Điểm " + (i + 1) + ": ");
                    double d = Double.parseDouble(sc.nextLine());
                    sv.addDiem(d);
                }

                System.out.println("Điểm TB = " + sv.tinhDiemTB());
                return;
            }
        }
        System.out.println("Không tìm thấy SV!");
    }
}
