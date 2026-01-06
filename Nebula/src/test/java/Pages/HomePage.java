package Pages;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.support.ui.Select;
import java.util.Set;


public class HomePage {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);

    }

    // ===== Home Page Locators =====
    // ===== Top Bar Locators =====
    By homeButton = By.id("nav-home");
    By aboutButton = By.id("nav-about");
    By logoutButton = By.id("btn-logout");
    By title = By.id("site-title");
    By description = By.xpath("//span[text()='Testing Club Automation Practice']");
    By loginButton = By.id("btn-login");

    // ===== Global Controls Locators =====
    By Chaosmode = By.id("toggle-chaos-mode");
    By sessiontimeoutdemo = By.id("btn-start-session-timeout");

    // ===== Practice Menu Locators =====
    By sendAndGetData = By.id("link-1");
    By clicking = By.id("link-2");
    By CheckboxesandRadio = By.id("link-3");
    By ShowTable = By.id("link-4");
    By DragDrop = By.id("link-5");
    By Scrolling = By.id("link-6");
    By UploadFiles = By.id("link-7");
    By MouseActions = By.id("link-8");
    By DropDown = By.id("link-9");
    By KeyboardActions = By.id("link-10");
    By DynamicWaits = By.id("link-11");
    By AlertsConfirmPrompt = By.id("link-12");
    By iFrame = By.id("link-13");
    By ShadowDOM = By.id("link-14");
    By LoginLogout = By.id("link-15");
    By CalendarDatePicker = By.id("link-16");
    By WindowsTabs = By.id("link-17");
    By BackendStatusSimulator = By.id("link-18");
    By VisibilityisDisplayed = By.id("link-19");
    By SearchPagination = By.id("link-20");
    By RealAPISearch = By.id("link-21");
    By InteractiveMapDrawArea = By.id("link-22");

    // ===== Send and Get Data Locators =====
    By Yourname = By.id("name");
    By Youremail = By.id("email");
    By Submitbutton = By.id("btn-submit-echo");
    By responseText = By.cssSelector("pre.rounded-xl.bg-slate-100.p-3.overflow-auto");

    // ===== Clicking  Locators =====
    By increment = By.id("btn-increment");
    By turnoff = By.id("btn-toggle");
    By doubleclickme = By.id("btn-double");
    By clickcount = By.id("click-count");
    By togglestate = By.id("toggle-state");

    // ===== Checkboxes & Radio  Locators =====
    By Java = By.id("chk-java");
    By Selenium = By.id("chk-selenium");
    By API = By.id("chk-api");
    By Junior = By.id("rdo-junior");
    By Mid = By.id("rdo-mid");
    By Senior = By.id("rdo-senior");
    By checkssummary = By.id("checks-summary");
    By responseData2 = By.id("checks-summary");

    // ===== Show Table Locators =====
    By showtable = By.id("btn-sort");

    // ===== Drag & Drop Locators =====
    By itemA = By.id("draggable-Item-A");
    By itemB = By.id("draggable-Item-B");
    By itemC = By.id("draggable-Item-C");
    By rightBox = By.id("drop-right");

    // ===== Scrolling Locators =====
    By Scrolltobuttom = By.id("btn-scroll-bottom");
    By Backtotop = By.id("btn-scroll-top");
    By Scrollbar = By.id("scroll-container");

    // ===== Upload Files Locators =====
    By uploadFileInput = By.id("file-input");

    // ===== Mouse Actions Locators =====
    By Hoverme = By.id("hover-btn");
    By mouseclick = By.id("mouse-click-target"); //
    By mouseholdarea = By.id("mouse-hold-area");
    By contextmenuarea = By.id("context-menu-area");

    // ===== Drop Down Locators =====
    By singleSelectDropdown = By.id("single-select");
    By chromeOption = By.xpath("//select[@id='single-select']/option[@value='chrome']");
    By firefoxOption = By.xpath("//select[@id='single-select']/option[@value='firefox']");
    By edgeOption = By.xpath("//select[@id='single-select']/option[@value='edge']");
    By multiSelectDropdown = By.id("multi-select");
    By apiOption = By.xpath("//select[@id='multi-select']/option[@value='api']");
    By uiOption = By.xpath("//select[@id='multi-select']/option[@value='ui']");
    By dbOption = By.xpath("//select[@id='multi-select']/option[@value='db']");
    By perfOption = By.xpath("//select[@id='multi-select']/option[@value='perf']");
    // Select Country
    By countryDropdown = By.id("country");
    By saudiOption = By.xpath("//select[@id='country']/option[@value='Saudi Arabia']");
    By jordanOption = By.xpath("//select[@id='country']/option[@value='Jordan']");
    By egyptOption = By.xpath("//select[@id='country']/option[@value='Egypt']");

    // Select City (اعتماداً على اختيار الدولة)
    By cityDropdown = By.id("city");

    // Cities of Jordan
    By ammanOption = By.xpath("//select[@id='city']/option[@value='Amman']");
    By irbidOption = By.xpath("//select[@id='city']/option[@value='Irbid']");
    By zarqaOption = By.xpath("//select[@id='city']/option[@value='Zarqa']");

    // Cities of Egypt
    By cairoOption = By.xpath("//select[@id='city']/option[@value='Cairo']");
    By gizaOption = By.xpath("//select[@id='city']/option[@value='Giza']");
    By alexOption = By.xpath("//select[@id='city']/option[@value='Alex']");

    // Cities of Saudi Arabia
    By riyadhOption = By.xpath("//select[@id='city']/option[@value='Riyadh']");
    By jeddahOption = By.xpath("//select[@id='city']/option[@value='Jeddah']");
    By dammamOption = By.xpath("//select[@id='city']/option[@value='Dammam']");

    // ===== Keyboard Actions Locators =====
    By keyboardinput =  By.id("keyboard-input");
    By FocusButton1 =  By.id("kbd-btn-1");
    By FocusButton2 =  By.id("kbd-btn-2");
    By FocusButton3 =  By.id("kbd-btn-3");

    // ===== Synchronization Locators =====
    By startdelayed =  By.id("btn-start-delayed-text");
    By startenable =  By.id("btn-start-enable");
    By delayed =  By.id("btn-delayed");
    By loadasync =  By.id("btn-load-async");
    By showoverlay =  By.id("btn-show-overlay");

    // ===== Alerts / Confirm / Prompt Locators =====
    By Alert =   By.id("btn-alert");
    By Confirm =   By.id("btn-confirm");
    By Prompt =   By.id("btn-prompt");

    // =====  iFrame Locators =====
    By frameinput = By.id("frame-input");
    By framebutton = By.id("frame-button");
    By frame = By.id("demo-iframe");

    // =====  Shadow DOM Locators =====
    By shadowinput  = By.id("shadow-input");
    By shadowbtn  = By.id("shadow-btn");
    By shadowhost = By.id("shadow-host");

    // ===== Login / Logout Locators =====
    By autharea = By.id("auth-area");
    By username = By.id("username");

    // ===== Calendar & Date Picker Locators =====
    By singleDateInput = By.id("date-single");
    By fromDateInput   = By.id("date-range-start");
    By toDateInput     = By.id("date-range-end");
    By visitDateInput  = By.id("visit-date");
    By confirmVisitBtn = By.id("btn-visit-confirm");
    By singledatesummary = By.id("single-date-summary");
    By daterangesummary = By.id("date-range-summary");
    By calendarmessage = By.id("calendar-message");

    // ===== Windows & Tabs Locators =====
    By opentrainingtab = By.id("btn-open-training-tab");
    By openpopupwindow = By.id("btn-open-popup-window");
    By linkexternaltab = By.id("link-external-tab");
    By popupclose = By.id("popup-close-btn");

    // ===== Backend Status Locators =====
    By backendstatusselect = By.id("backend-status-select");
    By status200 = By.xpath("//select[@id='backend-status-select']/option[@value='200']");
    By status201 = By.xpath("//select[@id='backend-status-select']/option[@value='201']");
    By status400 = By.xpath("//select[@id='backend-status-select']/option[@value='400']");
    By status401 = By.xpath("//select[@id='backend-status-select']/option[@value='401']");
    By status403 = By.xpath("//select[@id='backend-status-select']/option[@value='403']");
    By status404 = By.xpath("//select[@id='backend-status-select']/option[@value='404']");
    By status500 = By.xpath("//select[@id='backend-status-select']/option[@value='500']");
    By runbackendsim = By.id("btn-run-backend-sim");
    By backendMessage = By.id("backend-message");

    // ===== Visibility & isDisplayed Locators =====
    By toggledisplaybox = By.id("btn-toggle-display-box");
    By togglevisibilitybox = By.id("btn-toggle-visibility-box");
    By toggleoffscreenbox = By.id("btn-toggle-offscreen-box");
    By removedombox = By.id("btn-remove-dom-box");
    By resetdombox = By.id("btn-reset-dom-box");

    // =====  Search & Pagination Training Locators =====
    By searchtext = By.id("search-text");
    By searchstatusfilter = By.id("search-status-filter");
    By allStatusOption = By.xpath("//select[@id='search-status-filter']/option[@value='all']");
    By openStatusOption = By.xpath("//select[@id='search-status-filter']/option[@value='Open']");
    By inProgressStatusOption = By.xpath("//select[@id='search-status-filter']/option[@value='In Progress']");
    By blockedStatusOption = By.xpath("//select[@id='search-status-filter']/option[@value='Blocked']");
    By resolvedStatusOption = By.xpath("//select[@id='search-status-filter']/option[@value='Resolved']");
    By closedStatusOption = By.xpath("//select[@id='search-status-filter']/option[@value='Closed']");
    By searchenvfilter = By.id("search-env-filter");
    By allOption = By.xpath("//select[@id='search-env-filter']/option[@value='all']");
    By devOption = By.xpath("//select[@id='search-env-filter']/option[@value='DEV']");
    By stgOption = By.xpath("//select[@id='search-env-filter']/option[@value='STG']");
    By uatOption = By.xpath("//select[@id='search-env-filter']/option[@value='UAT']");
    By prodOption = By.xpath("//select[@id='search-env-filter']/option[@value='PROD']");

    // ===== Real API Search Locators =====
    By realapiquery = By.id("real-api-query");
    By realapisearchalapiquery = By.id("btn-real-api-search");

    // ===== Interactive Map Locators =====
    By mapsearchinput = By.id("map-search-input");
    By searchBtn = By.xpath("//button[normalize-space()='Search & Center']");
    By startDrawingBtn = By.xpath("//button[normalize-space()='Start drawing area']");
    By finishAreaBtn = By.xpath("//button[normalize-space()='Finish area']");
    By clearMarkerBtn = By.xpath("//button[normalize-space()='Clear marker & polygon']");


    public void clickHome() {
        WebElement home = wait.until(
                ExpectedConditions.elementToBeClickable(homeButton)
        );
        assert homeButton != null;
        home.click();
    }

    public void clickAbout() {
        WebElement about = wait.until(
                ExpectedConditions.elementToBeClickable(aboutButton)
        );
        wait.until(ExpectedConditions.elementToBeClickable(homeButton)).click();
        assert homeButton != null;
        about.click();
    }

    public void clickLogout() {
        WebElement logout = wait.until(
                ExpectedConditions.elementToBeClickable(logoutButton)
        );
        assert logout != null;
        logout.click();
    }

    public String getTitleText() {
        WebElement titleElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(title)
        );
        return titleElement.getText().trim();
    }

    public String getDescriptionText() {
        WebElement descElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(description)
        );
        return descElement.getText().trim();
    }

    public boolean isLogoutButtonVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton))
                .isDisplayed();
    }
    public boolean isLoginButtonVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton))
                .isDisplayed();
    }
    public boolean isAboutSectionVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(aboutButton))
                .isDisplayed();
    }

    public void clickChaosmode() {
        WebElement chaosmode = wait.until(
                ExpectedConditions.elementToBeClickable(Chaosmode)
        );
        assert chaosmode != null;
        chaosmode.click();
    }
    public boolean isChaosCheckboxSelected() {
        return driver.findElement(Chaosmode).isSelected();
    }

    public void clickSessiontimeoutdemo() {
        WebElement Sessiontimeoutdemo = wait.until(
                ExpectedConditions.elementToBeClickable(sessiontimeoutdemo)
        );
        assert Sessiontimeoutdemo != null;
        Sessiontimeoutdemo.click();


    }

// ===== Practice Menu Clicks =====

    public void clickSendAndGetData() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(sendAndGetData));
        assert el != null;
        el.click();
    }

    public void clickClicking() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(clicking));
        el.click();
        assert el != null;
        el.click();
    }

    public void clickCheckboxesAndRadio() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(CheckboxesandRadio));
        assert el != null;
        el.click();
    }

    public void clickShowTable() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(ShowTable));
        assert el != null;
        el.click();
    }

    public void clickDragDrop() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(DragDrop));
        assert el != null;
        el.click();
    }

    public void clickScrolling() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(Scrolling));
        assert el != null;
        el.click();
    }

    public void clickUploadFiles() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(UploadFiles));
        assert el != null;
        el.click();
    }

    public void clickMouseActions() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(MouseActions));
        assert el != null;
        el.click();
    }

    public void clickDropDown() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(DropDown));
        assert el != null;
        el.click();
    }

    public void clickKeyboardActions() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(KeyboardActions));
        assert el != null;
        el.click();
    }

    public void clickDynamicWaits() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(DynamicWaits));
        assert el != null;
        el.click();
    }

    public void clickAlertsConfirmPrompt() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(AlertsConfirmPrompt));
        assert el != null;
        el.click();
    }

    public void clickIFrame() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(iFrame));
        assert el != null;
        el.click();
    }

    public void clickShadowDOM() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(ShadowDOM));
        assert el != null;
        el.click();
    }

    public void clickLoginLogout() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(LoginLogout));
        assert el != null;
        el.click();
    }

    public void clickCalendarDatePicker() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(CalendarDatePicker));
        assert el != null;
        el.click();
    }

    public void clickWindowsTabs() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(WindowsTabs));
        assert el != null;
        el.click();
    }

    public void clickBackendStatusSimulator() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(BackendStatusSimulator));
        assert el != null;
        el.click();
    }

    public void clickVisibilityIsDisplayed() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(VisibilityisDisplayed));
        assert el != null;
        el.click();
    }

    public void clickSearchPagination() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(SearchPagination));
        assert el != null;
        el.click();
    }

    public void clickRealAPISearch() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(RealAPISearch));
        el.click();
    }

    public void clickInteractiveMapDrawArea() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(InteractiveMapDrawArea));
        el.click();
    }

    public void Sendandgetdata(String name, String email) {

        WebElement nameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(Yourname)
        );
        nameField.clear();
        nameField.sendKeys(name);

        WebElement emailField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(Youremail)
        );
        emailField.clear();
        emailField.sendKeys(email);

        WebElement submit = wait.until(
                ExpectedConditions.elementToBeClickable(Submitbutton)
        );
        submit.click();
    }
    public String getResponseText() {
        WebElement response = wait.until(
                ExpectedConditions.visibilityOfElementLocated(responseText)
        );

        wait.until(driver ->
                !response.getText().trim().isEmpty()
        );

        return response.getText().trim();
    }


    public void ClickingIncrement() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(turnoff));
        el.click();
    }

    public void TurnonClicking() {
        WebElement ele = wait.until(ExpectedConditions.elementToBeClickable(increment));
        ele.click();
    }
    public void DoubleClick() {
        WebElement doubleBtn = wait.until(
                ExpectedConditions.elementToBeClickable(doubleclickme)
        );

        Actions actions = new Actions(driver);
        actions.doubleClick(doubleBtn).perform();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        alert.accept();
    }

    public String getclickingCount() {
        WebElement clickingCount = wait.until(
                ExpectedConditions.visibilityOfElementLocated(clickcount)
        );

        return clickingCount.getText().trim();
    }
    public String getclickingstatus() {
        WebElement clickingstatus = wait.until(
                ExpectedConditions.visibilityOfElementLocated(togglestate)
        );

        return clickingstatus.getText().trim();
    }

    public void Skills() {
        driver.findElement(Java).click();
        driver.findElement(Selenium).click();
        driver.findElement(API).click();
    }

    public void Levels() {
        driver.findElement(Junior).click();
        driver.findElement(Mid).click();
        driver.findElement(Senior).click();
    }
    public String getResponseText2() {
        WebElement response = wait.until(
                ExpectedConditions.visibilityOfElementLocated(checkssummary)
        );


        wait.until(driver ->
                !response.getText().trim().isEmpty()
        );

        return response.getText().trim();
    }

    public String waitForLevel(String expectedLevel) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                responseData2,
                expectedLevel
        ));

        return driver.findElement(responseData2).getText().trim();
    }

    public void goToHome() {
        driver.navigate().to("https://nebula-test-lab-lv1.vercel.app/#home");
        wait.until(ExpectedConditions.elementToBeClickable(homeButton));
    }


    public void SortByYears() {
        driver.findElement(showtable).click();
    }

    public void dragAndDropItems() {

        WebElement sourceA = wait.until(
                ExpectedConditions.visibilityOfElementLocated(itemA)
        );

        WebElement sourceB = wait.until(
                ExpectedConditions.visibilityOfElementLocated(itemB)
        );

        WebElement sourceC = wait.until(
                ExpectedConditions.visibilityOfElementLocated(itemC)
        );

        WebElement target = wait.until(
                ExpectedConditions.visibilityOfElementLocated(rightBox)
        );

        actions.clickAndHold(sourceA)
                .moveToElement(target)
                .release()
                .perform();

        actions.clickAndHold(sourceB)
                .moveToElement(target)
                .release()
                .perform();

        actions.clickAndHold(sourceC)
                .moveToElement(target)
                .release()
                .perform();
    }


    public void scrollToBottomByButton() {
        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(Scrolltobuttom)
        );
        btn.click();
    }

    public void backToTopByButton() {
        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(Backtotop)
        );
        btn.click();
    }

    public void scrollInsideContainerToBottom() {

        WebElement container = wait.until(
                ExpectedConditions.visibilityOfElementLocated(Scrollbar)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollTop = arguments[0].scrollHeight",
                container
        );
    }

    public void scrollInsideContainerToTop() {

        WebElement container = wait.until(
                ExpectedConditions.visibilityOfElementLocated(Scrollbar)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollTop = 0",
                container
        );
    }

    public void uploadFile(String filePath) {
        driver.findElement(uploadFileInput).sendKeys(filePath);
    }
    public void hoverOnButton() {
        WebElement element = driver.findElement(Hoverme);
        actions.moveToElement(element).perform();
    }

    // ===== Single Click =====
    public void singleClick() {
        WebElement element = driver.findElement(mouseclick);
        actions.click(element).perform();
    }

    // ===== Double Click =====
    public void doubleClick() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(mouseclick)
        );

        Actions actions = new Actions(driver);
        actions.doubleClick(element).perform();

    }

    // ===== Click and Hold =====
    public void clickAndHold() {
        WebElement element = driver.findElement(mouseholdarea);
        actions.clickAndHold(element)
                .pause(2000)
                .release()
                .perform();
    }

    // ===== Right Click (Context Menu) =====
    public void rightClick() {

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(contextmenuarea)
        );

        actions.contextClick(element).perform();
    }


    public void Singleselect() {
        driver.findElement(singleSelectDropdown).click();
        driver.findElement(firefoxOption).click();
        driver.findElement(chromeOption).click();
        driver.findElement(edgeOption).click();
    }

    public void Multiselect() {
        driver.findElement(apiOption).click();
        driver.findElement(uiOption).click();
        driver.findElement(dbOption).click();
        driver.findElement(perfOption).click();

    }

    public void Saudiselect() {

        Select country = new Select(driver.findElement(countryDropdown));
        country.selectByVisibleText("Saudi Arabia");


        Select city = new Select(driver.findElement(cityDropdown ));
        city.selectByVisibleText("Dammam");
        city.selectByVisibleText("Riyadh");
        city.selectByVisibleText("Jeddah");
    }

    public void Jordanselect() {

        Select country = new Select(driver.findElement(countryDropdown));
        country.selectByVisibleText("Jordan");

        Select city = new Select(driver.findElement(cityDropdown ));
        city.selectByVisibleText("Amman");
        city.selectByVisibleText("Irbid");
        city.selectByVisibleText("Zarqa");
    }
    public void Egyptselect() {

        Select country = new Select(driver.findElement(countryDropdown));
        country.selectByVisibleText("Egypt");


        Select city = new Select(driver.findElement(cityDropdown ));
        city.selectByVisibleText("Cairo");
        city.selectByVisibleText("Giza");
        city.selectByVisibleText("Alex");
    }


    public void KeyboardActions() {

        driver.findElement(keyboardinput).sendKeys("Osama Alkesbah");

        WebElement keyboardinput1 = wait.until(
                ExpectedConditions.elementToBeClickable(FocusButton1)
        );
        keyboardinput1.click();

        WebElement keyboardinput2 = wait.until(
                ExpectedConditions.elementToBeClickable(FocusButton2)
        );
        keyboardinput2.click();

                WebElement keyboardinput3 = wait.until(
                ExpectedConditions.elementToBeClickable(FocusButton3)
        );
        keyboardinput3.click();

    }

    public void Synchronization() {

        WebElement Button1 = wait.until(
                ExpectedConditions.elementToBeClickable(startdelayed)
        );
        Button1.click();

        WebElement Button2 = wait.until(
                ExpectedConditions.elementToBeClickable(startenable)
        );
        Button2.click();

        WebElement Button3 = wait.until(
                ExpectedConditions.elementToBeClickable(delayed)
        );
        Button3.click();
        Alert alertt = wait.until(ExpectedConditions.alertIsPresent());
        alertt.accept();

        WebElement Button4 = wait.until(
                ExpectedConditions.elementToBeClickable(loadasync)
        );
        Button4.click();

        WebElement Button5 = wait.until(
                ExpectedConditions.elementToBeClickable(showoverlay)
        );

        Button5.click();

    }


    public void handleSimpleAlert() {
        driver.findElement(Alert).click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }


    public void handleConfirmAlert(boolean accept) {
        driver.findElement(Confirm).click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        if (accept) {
            alert.accept();   // OK
        } else {
            alert.dismiss();  // Cancel
        }
    }

    public void handlePromptAlert(String text, boolean accept) {
        driver.findElement(Prompt).click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);

        if (accept) {
            alert.accept();   // OK
        } else {
            alert.dismiss();  // Cancel
        }

    }

    public void Iframe() {


        WebElement iframeElement = wait.until(
                ExpectedConditions.presenceOfElementLocated(frame)
        );
        driver.switchTo().frame(iframeElement);


        driver.findElement(frameinput).sendKeys("Test");
        driver.findElement(framebutton).click();

        driver.switchTo().defaultContent();
    }

    public void ShadowDOM() {


        WebElement shadowHostElement = wait.until(
                ExpectedConditions.presenceOfElementLocated(shadowhost)
        );

        SearchContext shadowRoot = shadowHostElement.getShadowRoot();

        shadowRoot.findElement(shadowinput).sendKeys("Test");
        shadowRoot.findElement(shadowbtn).click();
    }
    public String AuthareinLoginandLogout() {
        return driver.findElement(autharea).getText().trim();
    }
    public String UsernameinLoginandLogout() {
        return driver.findElement(username).getText().trim();
    }


    public void selectSingleDate(String date) {
        WebElement singleDate = wait.until(
                ExpectedConditions.elementToBeClickable(singleDateInput)
        );
        singleDate.clear();
        singleDate.sendKeys(date);
    }

    public void selectDateRange(String fromDate, String toDate) {

        WebElement from = wait.until(
                ExpectedConditions.elementToBeClickable(fromDateInput)
        );
        from.clear();
        from.sendKeys(fromDate);

        WebElement to = wait.until(
                ExpectedConditions.elementToBeClickable(toDateInput)
        );
        to.clear();
        to.sendKeys(toDate);
    }

    public void selectVisitDate(String visitDate) {

        WebElement visit = wait.until(
                ExpectedConditions.elementToBeClickable(visitDateInput)
        );
        visit.clear();
        visit.sendKeys(visitDate);

        wait.until(
                ExpectedConditions.elementToBeClickable(confirmVisitBtn)
        ).click();
    }

    public String Singledatesummary() {
        WebElement response = wait.until(
                ExpectedConditions.visibilityOfElementLocated(singledatesummary)
        );

        wait.until(driver ->
                !response.getText().trim().isEmpty()
        );

        return response.getText().trim();
    }
    public String Daterangesummary() {
        WebElement response = wait.until(
                ExpectedConditions.visibilityOfElementLocated(daterangesummary)
        );

        wait.until(driver ->
                !response.getText().trim().isEmpty()
        );

        return response.getText().trim();
    }

    public String Calendarmessage() {
        WebElement response = wait.until(
                ExpectedConditions.visibilityOfElementLocated(calendarmessage)
        );

        wait.until(driver ->
                !response.getText().trim().isEmpty()
        );

        return response.getText().trim();
    }


    public void openTrainingTab() {

        String mainWindow = driver.getWindowHandle();

        driver.findElement(opentrainingtab).click();

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
                driver.close(); // هنا الإغلاق يدوي
                break;
            }
        }

        driver.switchTo().window(mainWindow);
    }


    public void openPopupWindow() {

        String mainWindow = driver.getWindowHandle();

        driver.findElement(openpopupwindow).click();

        Set<String> windows = driver.getWindowHandles();

        for (String window : windows) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);

                wait.until(ExpectedConditions.elementToBeClickable(popupclose)).click();

                break;
            }
        }

        driver.switchTo().window(mainWindow);
    }


    public void openExternalSite() {

        String mainWindow = driver.getWindowHandle();

        driver.findElement(linkexternaltab).click();

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
                driver.close();
                break;
            }
        }

        driver.switchTo().window(mainWindow);
    }

    public void BackendStatus() {
        driver.findElement(backendstatusselect).click();
        driver.findElement(status200).click();
        driver.findElement(status201).click();
        driver.findElement(status400).click();
        driver.findElement(status401).click();
        driver.findElement(status403).click();
        driver.findElement(status404).click();
        driver.findElement(status500).click();
        driver.findElement(runbackendsim).click();
    }
    public String BackendMessage() {
        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(backendMessage)
        );
        wait.until(driver ->
                !message.getText().trim().isEmpty()
        );

        return message.getText().trim();
    }

    public void Toggledisplay (){
        driver.findElement(toggledisplaybox).click();

    }

    public void Togglevisibility (){
        driver.findElement(togglevisibilitybox).click();

    }

    public void Togglescreenposition (){
        driver.findElement(toggleoffscreenbox).click();

    }

    public void ElementremovedfromDOM (){
        driver.findElement(removedombox).click();
        driver.findElement(resetdombox).click();
    }

    public void SearchPaginationTraining (){

        driver.findElement(searchtext).clear();
        driver.findElement(searchtext).sendKeys("12");

        driver.findElement(searchstatusfilter).click();
        driver.findElement(allStatusOption).click();

        driver.findElement(searchstatusfilter).click();
        driver.findElement(openStatusOption).click();

        driver.findElement(searchstatusfilter).click();
        driver.findElement(inProgressStatusOption).click();

        driver.findElement(searchstatusfilter).click();
        driver.findElement(blockedStatusOption).click();

        driver.findElement(searchstatusfilter).click();
        driver.findElement(resolvedStatusOption).click();

        driver.findElement(searchstatusfilter).click();
        driver.findElement(closedStatusOption).click();

        driver.findElement(searchenvfilter).click();
        driver.findElement(devOption).click();

        driver.findElement(searchenvfilter).click();
        driver.findElement(allOption).click();

        driver.findElement(searchenvfilter).click();
        driver.findElement(devOption).click();

        driver.findElement(searchenvfilter).click();
        driver.findElement(stgOption).click();

        driver.findElement(searchenvfilter).click();
        driver.findElement(uatOption).click();

        driver.findElement(searchenvfilter).click();
        driver.findElement(prodOption).click();

    }

    public void SearchrealAPI() {

        driver.findElement(realapiquery).clear();

        driver.findElement(realapiquery).sendKeys("Laptop");

        driver.findElement(realapisearchalapiquery).click();
    }


    public void Serachlocation() {

        driver.findElement(mapsearchinput).sendKeys("Amman");

        driver.findElement(searchBtn).click();
    }

    public void Startdrawingarea() {
        driver.findElement(startDrawingBtn).click();
    }

    public void Finisharea() {
        driver.findElement(finishAreaBtn).click();
    }

    public void Clearmarker() {
        driver.findElement(clearMarkerBtn).click();

    }
}


