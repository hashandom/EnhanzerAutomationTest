package tests;

import base.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.JobRegistrationFromPage;
import utils.ExcelUtil;
import utils.ScreenshotUtil;

import java.io.IOException;
import java.util.List;

public class JobRegistrationFormTest extends BaseTest {

    @DataProvider(name = "FormData")
    public Object[][] getData() {
        List<Object[]> data = ExcelUtil.getTestData("./testdata/TestData.xlsx", "Sheet1");
        return data.toArray(new Object[0][0]);
    }


    @Test(dataProvider = "FormData")
    public void Valid_form_submission_with_all_correct_inputs(String fname, String lname, String email, String mobile) throws IOException {
        JobRegistrationFromPage page = super.launchApplicaton();
        try {
            page.enterName(fname, lname);
            page.enterEmail(email);
            page.selectGender("male");
            page.enterMobile(mobile);
            page.enterMobile("01 Jan 2000");
            page.enterSubjects("Maths");
            page.Hobbies("Sporting");
            page.enterCurrentAddress("Colombo, Sri Lanka");
            page.selectState("NCR");
            page.selectState("Delhi");
            page.clickSubmit();

            Assert.assertTrue(driver.getPageSource().contains("Thanks for submitting the form"));
        } catch (Exception e) {
            ScreenshotUtil.takeScreenshot(driver, "FormFailure");
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    @Test
    public void testInvalidEmail() throws IOException {
        JobRegistrationFromPage page = super.launchApplicaton();
        page.enterEmail("sam@gmail.com");
        page.clickSubmit();
        Assert.assertTrue(driver.getPageSource().contains("Invalid email"));
    }

    @Test
    public void testMandatoryFieldsBlank() throws IOException {
        JobRegistrationFromPage page = super.launchApplicaton();
        page.clickSubmit();
        Assert.assertTrue(driver.getPageSource().contains("required"));
    }
}

