package Tests;
import Pages.HomePage;
import Pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class mainuser {

    WebDriver driver;
    LoginPage loginPage;
    HomePage homePage;


    @BeforeClass
    public void setUp() {
        if (driver == null) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }
        driver.get("https://nebula-test-lab-lv1.vercel.app/#home");

        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
    }


    @Test(priority = 1)
    public void verifyLoginPageTitle() {
        Assert.assertEquals(
                loginPage.getTitleText(),
                "Nebula TestLab",
                "Login page title is incorrect"
        );
    }

    @Test(priority = 2)
    public void verifyLoginPageDescription() {
        Assert.assertEquals(
                loginPage.getDescriptionText(),
                "Please login to start practicing automation scenarios",
                "Login page description is incorrect"
        );
    }

    @Test(priority = 3)
    public void loginWithEmptyCredentials() {
        loginPage.loginAsUser("", "");
        Assert.assertEquals(loginPage.getErrorMessage(), "Invalid credentials");
    }

    @Test(priority = 4)
    public void loginWithInvalidCredentials() {
        loginPage.loginAsUser("osama@dryclean.com", "123456");
        Assert.assertEquals(loginPage.getErrorMessage(), "Invalid credentials");
    }

    @Test(priority = 5)
    public void verifyPasswordVisibilityToggle() {
        loginPage.enterPassword("test123");

        // قبل الضغط
        Assert.assertEquals(
                loginPage.getPasswordFieldType(),
                "password",
                "Password field should be hidden by default"
        );

        // بعد الضغط
        loginPage.togglePasswordVisibility();
        Assert.assertEquals(
                loginPage.getPasswordFieldType(),
                "text",
                "Password field should be visible after toggle"
        );
    }

    @Test(priority = 6, groups = "login")
    public void loginWithValidCredentials() {
        loginPage.loginAsUser("trainer", "selenium123");

        Assert.assertTrue(
                loginPage.isLogoutButtonVisible(),
                "Login failed: Logout button not visible"
        );
    }

    @Test(priority = 7)
    public void testHomepageHeader() {

        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        Assert.assertEquals(
                homePage.getTitleText(),
                "Nebula TestLab",
                "Title text is incorrect"
        );

        Assert.assertEquals(
                homePage.getDescriptionText(),
                "Testing Club Automation Practice",
                "Description text is incorrect"
        );

        homePage.clickAbout();
        Assert.assertTrue(
                homePage.isAboutSectionVisible(),
                "About page is not displayed"
        );

        homePage.clickHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.clickLogout();
        Assert.assertTrue(
                homePage.isLoginButtonVisible(),
                "User is not on Login: Login button not visible"
        );


    }

    @Test(priority = 8)
    public void testGlobalControls() {
        homePage.clickChaosmode();
        Assert.assertTrue(
                homePage.isChaosCheckboxSelected(),
                "Checkbox was not selected after click"
        );

        homePage.clickSessiontimeoutdemo();
        Assert.assertTrue(
                homePage.isLoginButtonVisible(),
                "User is not on Login: Login button not visible"
        );


    }

    @Test(priority = 9)
    public void testPracticeMenuNavigation() {

        // التأكد أن المستخدم على الصفحة الرئيسية
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        // Send & Get Data
        homePage.clickSendAndGetData();
        Assert.assertTrue(driver.getCurrentUrl().contains("send-get"),
                "URL does not contain 'send-get' after clicking Send & Get Data");

        // Clicking
        homePage.clickClicking();
        Assert.assertTrue(driver.getCurrentUrl().contains("clicking"),
                "URL does not contain 'clicking' after clicking Clicking feature");

        // Checkboxes & Radio
        homePage.clickCheckboxesAndRadio();
        Assert.assertTrue(driver.getCurrentUrl().contains("checks"),
                "URL does not contain 'checkboxes-radio' after clicking Checkboxes & Radio");

        // Show Table
        homePage.clickShowTable();
        Assert.assertTrue(driver.getCurrentUrl().contains("table"),
                "URL does not contain 'show-table' after clicking Show Table");

        // Drag & Drop
        homePage.clickDragDrop();
        Assert.assertTrue(driver.getCurrentUrl().contains("drag-drop"),
                "URL does not contain 'drag-drop' after clicking Drag & Drop");

        // Scrolling
        homePage.clickScrolling();
        Assert.assertTrue(driver.getCurrentUrl().contains("scroll"),
                "URL does not contain 'scrolling' after clicking Scrolling");

        // Upload Files
        homePage.clickUploadFiles();
        Assert.assertTrue(driver.getCurrentUrl().contains("upload"),
                "URL does not contain 'upload-files' after clicking Upload Files");

        // Mouse Actions
        homePage.clickMouseActions();
        Assert.assertTrue(driver.getCurrentUrl().contains("mouse"),
                "URL does not contain 'mouse-actions' after clicking Mouse Actions");

        // Drop Down
        homePage.clickDropDown();
        Assert.assertTrue(driver.getCurrentUrl().contains("dropdown"),
                "URL does not contain 'drop-down' after clicking Drop Down");

        // Keyboard Actions
        homePage.clickKeyboardActions();
        Assert.assertTrue(driver.getCurrentUrl().contains("keyboard"),
                "URL does not contain 'keyboard-actions' after clicking Keyboard Actions");

        // Dynamic Waits
        homePage.clickDynamicWaits();
        Assert.assertTrue(driver.getCurrentUrl().contains("dynamic"),
                "URL does not contain 'dynamic-waits' after clicking Dynamic Waits");

        // Alerts, Confirm, Prompt
        homePage.clickAlertsConfirmPrompt();
        Assert.assertTrue(driver.getCurrentUrl().contains("alerts"),
                "URL does not contain 'alerts' after clicking Alerts, Confirm & Prompt");

        // IFrame
        homePage.clickIFrame();
        Assert.assertTrue(driver.getCurrentUrl().contains("iframe"),
                "URL does not contain 'iframe' after clicking IFrame");

        // Shadow DOM
        homePage.clickShadowDOM();
        Assert.assertTrue(driver.getCurrentUrl().contains("shadow"),
                "URL does not contain 'shadow-dom' after clicking Shadow DOM");

        // Login & Logout
        homePage.clickLoginLogout();
        Assert.assertTrue(driver.getCurrentUrl().contains("auth"),
                "URL does not contain 'login-logout' after clicking Login & Logout");

        // Calendar Date Picker
        homePage.clickCalendarDatePicker();
        Assert.assertTrue(driver.getCurrentUrl().contains("calendar"),
                "URL does not contain 'calendar' after clicking Calendar Date Picker");

        // Windows / Tabs
        homePage.clickWindowsTabs();
        Assert.assertTrue(driver.getCurrentUrl().contains("windows"),
                "URL does not contain 'windows-tabs' after clicking Windows / Tabs");

        // Backend Status Simulator
        homePage.clickBackendStatusSimulator();
        Assert.assertTrue(driver.getCurrentUrl().contains("backend-sim"),
                "URL does not contain 'backend-status' after clicking Backend Status Simulator");

        // Visibility / Is Displayed
        homePage.clickVisibilityIsDisplayed();
        Assert.assertTrue(driver.getCurrentUrl().contains("visibility-demo"),
                "URL does not contain 'visibility' after clicking Visibility / Is Displayed");

        // Search & Pagination
        homePage.clickSearchPagination();
        Assert.assertTrue(driver.getCurrentUrl().contains("search-training"),
                "URL does not contain 'search-pagination' after clicking Search & Pagination");

        // Real API Search
        homePage.clickRealAPISearch();
        Assert.assertTrue(driver.getCurrentUrl().contains("real-api-search"),
                "URL does not contain 'real-api' after clicking Real API Search");

        // Interactive Map / Draw Area
        homePage.clickInteractiveMapDrawArea();
        Assert.assertTrue(driver.getCurrentUrl().contains("interactive-map"),
                "URL does not contain 'interactive-map' after clicking Interactive Map / Draw Area");
    }

    // Sendandgetdata
    @Test(priority = 10)
    public void testsendandgetdata() {
        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.Sendandgetdata("Osama", "osamaalkesbah2003@gmail.com");

        String responseText = homePage.getResponseText();
        System.out.println("Response text: " + responseText);

        Assert.assertTrue(
                responseText.contains("Osama"),
                "Response does not contain the correct name"
        );

        Assert.assertTrue(
                responseText.contains("osamaalkesbah2003@gmail.com"),
                "Response does not contain the correct email"
        );
    }


    @Test(priority = 11)
    public void testclicking() {

        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );


        homePage.clickClicking();


        homePage.ClickingIncrement();
        homePage.TurnonClicking();
        homePage.DoubleClick();

        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );
    }

    @Test(priority = 12)
    public void testSkillsandlevels() {

        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.Skills();

        String skillsResponse = homePage.getResponseText2();
        System.out.println("Skills response: " + skillsResponse);

        Assert.assertTrue(
                skillsResponse.contains("\"java\": true") &&
                        skillsResponse.contains("\"selenium\": true") &&
                        skillsResponse.contains("\"api\": true"),
                "Skills response is incorrect"
        );


        homePage.Levels();

        String levelResponse = homePage.waitForLevel("senior");

        Assert.assertTrue(
                levelResponse.contains("senior"),
                "Level was not changed to senior"
        );
    }

    @Test(priority = 13)
    public void testSort() {

        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );
        homePage.SortByYears();
    }

    @Test(priority = 14)
    public void testDragAndDrop() {
        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.dragAndDropItems();
    }

    @Test(priority = 15)
    public void testScrolling() {


        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.clickScrolling();

        homePage.scrollToBottomByButton();
        homePage.backToTopByButton();

        homePage.scrollInsideContainerToBottom();
        homePage.scrollInsideContainerToTop();


    }

    @Test(priority = 16)
    public void testUploadFile() {

        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.clickUploadFiles();

        String filePath = "C:\\Users\\USER\\Desktop\\CV\\Osama Alkesbah Resume.pdf";

        homePage.uploadFile(filePath);
        homePage.goToHome();
    }

    @Test(priority = 17)
    public void testMouseActions() {

        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.clickMouseActions();

        homePage.hoverOnButton();

        homePage.singleClick();

        homePage.doubleClick();

        homePage.clickAndHold();

        homePage.rightClick();

    }


    @Test(priority = 18)
    public void Singleselect() {

        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.Singleselect();
    }

    @Test(priority = 19)
    public void Multiselect() {
        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );
        homePage.Multiselect();
        homePage.Saudiselect();
        homePage.Jordanselect();
        homePage.Egyptselect();
    }

    @Test(priority = 20)
    public void Keyboardaction() {
        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.KeyboardActions(); // لازم اضيفلها assert
    }

    @Test(priority = 21)
    public void Synchronizationn() {
        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.Synchronization();
    }

    @Test(priority = 22)
    public void testalert() {
        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        //  Simple Alert
        homePage.handleSimpleAlert();

        // Confirm Alert - OK
        homePage.handleConfirmAlert(true);

        //  Confirm Alert - Cancel
        homePage.handleConfirmAlert(false);

        // Prompt Alert - OK مع نص
        homePage.handlePromptAlert("Hello Selenium", true);

        // Prompt Alert - Cancel
        homePage.handlePromptAlert("This will be cancelled", false);
    }

    @Test(priority = 21)
    public void IframeSelect() {
        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.Iframe();
    }


    @Test(priority = 22)
    public void testShadowDOM() {
        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.ShadowDOM();
    }

    @Test(priority = 23)
    public void verifyAuthTitle() {
        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        Assert.assertEquals(
                homePage.AuthareinLoginandLogout(),
                "Welcome, ",
                "auth title is incorrect"
        );
    }

    @Test(priority = 24)
    public void verifyUsername() {
        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        Assert.assertEquals(
                homePage.UsernameinLoginandLogout(),
                "trainer",
                "Username is incorrect"
        );
    }

    @Test(priority = 25)
    public void testCalendarAndDatePicker() {

        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );
        homePage.selectSingleDate("01/14/2026");

        String responseText1 = homePage.Singledatesummary();
        System.out.println("Response text: " + responseText1);

        Assert.assertTrue(
                responseText1.contains("2026-01-14"),
                "Response does not contain the correct name"
        );

        homePage.selectDateRange("12/15/2025", "12/16/2025");

        String responseText2 = homePage.Daterangesummary();
        System.out.println("Response text: " + responseText2);

        Assert.assertTrue(
                responseText2.contains("2025-12-15") &&
                        responseText2.contains("2025-12-16"),
                "Response does not contain the correct name"
        );

        homePage.selectVisitDate("12/20/2025");

        String responseText3 = homePage.Calendarmessage();
        System.out.println("Response text: " + responseText3);

        Assert.assertTrue(
                responseText3.contains("2025-20-12"),
                "Response does not contain the correct name"
        );
        // There is a bug here due to the date button.
    }

    @Test(priority = 26)
    public void testWindowsandTabs() {

        homePage.goToHome();
        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );


        homePage.openTrainingTab();

        homePage.openPopupWindow();

        homePage.openExternalSite();

    }

    @Test(priority = 27)
    public void testBackendStatusSimulator() {
        homePage.goToHome();

        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.BackendStatus();

        String BackendMessage1 = homePage.BackendMessage();
        System.out.println("Response text: " + BackendMessage1);

        Assert.assertTrue(
                BackendMessage1.contains("500 Internal Server Error – Something went wrong on the server side."),
                "Response does not contain the correct name"
        );

    }

    @Test(priority = 28)
    public void VisibilityisDisplayed() {

        homePage.goToHome();

        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.Toggledisplay();

        homePage.Togglevisibility();

        homePage.Togglescreenposition();

        homePage.ElementremovedfromDOM();
    }

    @Test(priority = 29)
    public void testSearchandpaganitiontraining() {

        homePage.goToHome();

        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.SearchPaginationTraining();

    }


    @Test(priority = 30)
    public void testRealAPISearch() {

        homePage.goToHome();

        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.Serachlocation();


    }

    @Test(priority = 31)
    public void testGooglemap() {

        homePage.goToHome();

        Assert.assertTrue(
                homePage.isLogoutButtonVisible(),
                "User is not on Home page: Logout button not visible"
        );

        homePage.SearchrealAPI();
        homePage.Startdrawingarea();
        homePage.Finisharea();
        homePage.Clearmarker();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}



