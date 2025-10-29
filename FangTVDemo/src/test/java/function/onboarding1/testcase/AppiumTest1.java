package function.onboarding1.testcase;

import config.AppiumDriverSetup;
import function.onboarding1.common.TestUtils;
import function.onboarding1.pages.Screen1Page;
import function.onboarding1.pages.Screen2Page;
import function.onboarding1.pages.Screen3Page;
import org.testng.annotations.Test;

public class AppiumTest1 extends AppiumDriverSetup {

    @Test(priority = 1)
    public void testScreen1UI() {
        Screen1Page screen1 = new Screen1Page(driver);
        TestUtils.verifyScreenUI(screen1, "màn hình 1", "[TC_1]");
    }

    @Test(priority = 2)
    public void testScreen1ToScreen2() {
        Screen1Page screen1 = new Screen1Page(driver);
        Screen2Page screen2 = new Screen2Page(driver);
        TestUtils.verifyScreenNavigation(screen1, screen2, "[TC_2]", "màn hình 2");
    }

    @Test(priority = 3, dependsOnMethods = {"testScreen1ToScreen2"})
    public void testScreen2UI() {
        Screen2Page screen2 = new Screen2Page(driver);
        TestUtils.verifyScreenUI(screen2, "màn hình 2", "[TC_3]");
    }

    @Test(priority = 4)
    public void testScreen2ToScreen3() {
        Screen2Page screen2 = new Screen2Page(driver);
        Screen3Page screen3 = new Screen3Page(driver);
        TestUtils.verifyScreenNavigation(screen2, screen3, "[TC_4]", "màn hình 3");
    }

    @Test(priority = 5, dependsOnMethods = {"testScreen2ToScreen3"})
    public void testScreen3UI() {
        Screen3Page screen3 = new Screen3Page(driver);
        TestUtils.verifyScreenUI(screen3, "màn hình 3", "[TC_5]");
    }
}
