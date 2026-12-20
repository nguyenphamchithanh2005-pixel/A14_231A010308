package vn.edu.vhu.ltdd.a14test;

import java.util.List;

/**
 * Lớp LOGIC THUẦN: không nhắc tới Context, View, Activity hay bất cứ thứ gì
 * của Android. Nhờ vậy nó chạy được trong unit test trên máy tính (thư mục
 * src/test/java) — nhanh, không cần máy ảo.
 */
public final class DiemUtil {

    private DiemUtil() { }

    public static double trungBinhCoTrongSo(double[] diem, double[] trongSo) {
        if (diem == null || trongSo == null) {
            throw new IllegalArgumentException("Mảng điểm hoặc trọng số null");
        }
        if (diem.length == 0 || diem.length != trongSo.length) {
            throw new IllegalArgumentException("Hai mảng phải khác rỗng và cùng độ dài");
        }
        double tuSo = 0, mauSo = 0;
        for (int i = 0; i < diem.length; i++) {
            tuSo += diem[i] * trongSo[i];
            mauSo += trongSo[i];
        }
        if (mauSo == 0) {
            throw new IllegalArgumentException("Tổng trọng số bằng 0");
        }
        // chia 100.0 (có .0) để KHÔNG bị chia nguyên
        return Math.round(tuSo / mauSo * 100) / 100.0;
    }

    /** Xuất sắc >= 9, Giỏi >= 8, Khá >= 7, Trung bình >= 5, còn lại Yếu. */
    public static String xepLoai(double diem) {
        if (diem < 0 || diem > 10) {
            throw new IllegalArgumentException("Điểm ngoài khoảng 0–10: " + diem);
        }
        if (diem >= 9) return "Xuất sắc";
        if (diem >= 8) return "Giỏi";
        if (diem >= 7) return "Khá";
        if (diem >= 5) return "Trung bình";
        return "Yếu";
    }

    /** Đếm số điểm đạt (>= 5), bỏ qua phần tử null. */
    public static int demDat(List<Double> dsDiem) {
        if (dsDiem == null) return 0;
        int dem = 0;
        for (Double d : dsDiem) {
            if (d != null && d >= 5) dem++;
        }
        return dem;
    }

    /** Tỉ lệ đạt theo %, làm tròn 1 chữ số. Danh sách rỗng trả 0. */
    public static double tiLeDat(List<Double> dsDiem) {
        if (dsDiem == null || dsDiem.isEmpty()) return 0;
        // 100.0 chứ không phải 100, tránh chia nguyên
        double tiLe = demDat(dsDiem) * 100.0 / dsDiem.size();
        return Math.round(tiLe * 10) / 10.0;
    }
}