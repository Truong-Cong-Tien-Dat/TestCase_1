package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CustomizedStatementPage;

public class CustomizedStatementTest extends BaseTest {

    @Test
    public void TC_CSTM_001_SubmitFormSuccessfully() throws InterruptedException {
        bypassLoginToDashboard();

        // đợi 3 giây để trang tải xong hoàn toàn
        Thread.sleep(3000);

        // Mở trang Customized Statement
        CustomizedStatementPage cstmPage = new CustomizedStatementPage(driver);
        cstmPage.clickCustomizedStatementMenu();

        // Dừng 1 giây để  nhìn thấy trang web vừa chuyển
        Thread.sleep(1000);

        String validAccountNumber = "181336";

        cstmPage.enterDetails(validAccountNumber, "01012026", "03032026", "100", "5");

        // Dừng 2 giây để  xem các ô đã được điền chữ
        Thread.sleep(2000);

        cstmPage.clickSubmit();

        // Dừng 3 giây để coi kết quả hiển thị ra sao trước khi tắt
        Thread.sleep(3000);

        //Kiểm tra
        String pageTitle = driver.getTitle();
        Assert.assertTrue(pageTitle.contains("Statement"), "Lỗi: Không chuyển sang trang kết quả Statement được!");
    }
}