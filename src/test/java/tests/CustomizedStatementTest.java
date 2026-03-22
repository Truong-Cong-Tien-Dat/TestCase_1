package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CustomizedStatementPage;

public class CustomizedStatementTest extends BaseTest {

    @Test
    public void TC_CSTM_001_SubmitFormSuccessfully() {
        // 1. Dùng cửa sau để đăng nhập
        bypassLoginToDashboard();

        // 2. Mở trang Customized Statement và điền form
        CustomizedStatementPage cstmPage = new CustomizedStatementPage(driver);
        cstmPage.clickCustomizedStatementMenu();

        // Lưu ý: Phải điền 1 Account No đang tồn tại trong hệ thống (có thể nhờ bạn làm module New Account cung cấp số này)
        cstmPage.enterDetails("123456", "01/01/2026", "03/03/2026", "100", "5");
        cstmPage.clickSubmit();

        // 3. Kiểm tra (Tuỳ thuộc vào việc tài khoản có tồn tại không mà web sẽ báo lỗi hoặc ra bảng)
        // Đoạn này nếu chưa có data thực tế thì để chạy thử xem giao diện sang trang báo gì nhé.
        String pageTitle = driver.getTitle();
        Assert.assertTrue(pageTitle.contains("Statement"), "Lỗi: Không chuyển sang trang kết quả Statement được!");
    }
}