package vn.edu.vhu.ltdd.a14test;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withSubstring;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Espresso test (phần nâng cao của A14): chạy trên máy ảo / máy thật.
 * Lệnh: ./gradlew connectedDebugAndroidTest
 */
@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> rule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void nhapDiemHopLe_hienKetQuaDung() {
        onView(withId(R.id.edtDiem))
                .perform(typeText("8.5 7 9.25 4"), closeSoftKeyboard());
        onView(withId(R.id.btnTinh)).perform(click());
        // (8.5 + 7 + 9.25 + 4) / 4 = 7.1875 → 7.19 ; Khá ; 3/4 đạt = 75.0%
        onView(withId(R.id.tvKetQua)).check(matches(withSubstring("7.19")));
        onView(withId(R.id.tvKetQua)).check(matches(withSubstring("Khá")));
        onView(withId(R.id.tvKetQua)).check(matches(withSubstring("75.0%")));
        onView(withId(R.id.tvKetQua)).check(matches(withSubstring("3/4")));
    }

    @Test
    public void boTrong_hienThongBaoChuaNhap() {
        onView(withId(R.id.btnTinh)).perform(click());
        onView(withId(R.id.tvKetQua)).check(matches(withSubstring("Bạn chưa nhập điểm nào")));
    }

    @Test
    public void chuoiKhongPhaiSo_hienThongBaoKhongDocDuoc() {
        onView(withId(R.id.edtDiem))
                .perform(typeText("abc"), closeSoftKeyboard());
        onView(withId(R.id.btnTinh)).perform(click());
        onView(withId(R.id.tvKetQua)).check(matches(withSubstring("Không đọc được số nào")));
    }

    @Test
    public void tronSoVaChu_boQuaPhanTuKhongPhaiSo() {
        onView(withId(R.id.edtDiem))
                .perform(typeText("8.5 abc 7"), closeSoftKeyboard());
        onView(withId(R.id.btnTinh)).perform(click());
        // Bỏ qua "abc": (8.5 + 7) / 2 = 7.75 ; Khá ; 2/2 đạt = 100.0%
        onView(withId(R.id.tvKetQua)).check(matches(withSubstring("7.75")));
        onView(withId(R.id.tvKetQua)).check(matches(withSubstring("Khá")));
        onView(withId(R.id.tvKetQua)).check(matches(withSubstring("100.0%")));
    }
}
