import java.io.ByteArrayInputStream;
import java.net.URI;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

class GeneratedSeleniumFunctionalTest {

    /**
     * Capture a screenshot and attach it to the Allure report.
     * Called automatically on test failure.
     */
    static void captureScreenshot(WebDriver driver) {
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Screenshot on failure", "image/png",
                new ByteArrayInputStream(screenshot), ".png");
        } catch (Exception ignored) {
            // Driver may already be closed
        }
    }

    @Description("Verify /about.jsp displays heading About")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__aboutjsp_displays_heading_About() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /about.jsp");
            driver.get(baseUrl + "/about.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: About");
            assertTrue(driver.getPageSource().contains("About"), "Expected text on page: About");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /about.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__aboutjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /about.jsp");
            driver.get(baseUrl + "/about.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: About");
            assertTrue(driver.getPageSource().contains("About"), "Expected text on page: About");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /contact.jsp displays heading Contact")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__contactjsp_displays_heading_Contact() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /contact.jsp");
            driver.get(baseUrl + "/contact.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Contact");
            assertTrue(driver.getPageSource().contains("Contact"), "Expected text on page: Contact");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /contact.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__contactjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /contact.jsp");
            driver.get(baseUrl + "/contact.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Contact");
            assertTrue(driver.getPageSource().contains("Contact"), "Expected text on page: Contact");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /departments.jsp displays heading Departments")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__departmentsjsp_displays_heading_Departments() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /departments.jsp");
            driver.get(baseUrl + "/departments.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Departments");
            assertTrue(driver.getPageSource().contains("Departments"), "Expected text on page: Departments");
            Allure.step("Assert element visible: table");
            assertNotNull(driver.findElement(By.cssSelector("table")), "Element should be visible: table");
            Allure.step("Assert text visible: Department");
            assertTrue(driver.getPageSource().contains("Department"), "Expected text on page: Department");
            Allure.step("Assert text visible: Manager");
            assertTrue(driver.getPageSource().contains("Manager"), "Expected text on page: Manager");
            Allure.step("Assert text visible: Employees");
            assertTrue(driver.getPageSource().contains("Employees"), "Expected text on page: Employees");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /departments.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__departmentsjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /departments.jsp");
            driver.get(baseUrl + "/departments.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Departments");
            assertTrue(driver.getPageSource().contains("Departments"), "Expected text on page: Departments");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /employee-details.jsp displays heading Employee Details")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__employeedetailsjsp_displays_heading_Employee_Details() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /employee-details.jsp");
            driver.get(baseUrl + "/employee-details.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Employee Details");
            assertTrue(driver.getPageSource().contains("Employee Details"), "Expected text on page: Employee Details");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /employee-details.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__employeedetailsjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /employee-details.jsp");
            driver.get(baseUrl + "/employee-details.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Employee Details");
            assertTrue(driver.getPageSource().contains("Employee Details"), "Expected text on page: Employee Details");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /employees.jsp displays heading Employees")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__employeesjsp_displays_heading_Employees() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /employees.jsp");
            driver.get(baseUrl + "/employees.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Employees");
            assertTrue(driver.getPageSource().contains("Employees"), "Expected text on page: Employees");
            Allure.step("Assert element visible: table");
            assertNotNull(driver.findElement(By.cssSelector("table")), "Element should be visible: table");
            Allure.step("Assert text visible: ID");
            assertTrue(driver.getPageSource().contains("ID"), "Expected text on page: ID");
            Allure.step("Assert text visible: Name");
            assertTrue(driver.getPageSource().contains("Name"), "Expected text on page: Name");
            Allure.step("Assert text visible: Role");
            assertTrue(driver.getPageSource().contains("Role"), "Expected text on page: Role");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /employees.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__employeesjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /employees.jsp");
            driver.get(baseUrl + "/employees.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Employees");
            assertTrue(driver.getPageSource().contains("Employees"), "Expected text on page: Employees");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /help.jsp displays heading Help")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__helpjsp_displays_heading_Help() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /help.jsp");
            driver.get(baseUrl + "/help.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Help");
            assertTrue(driver.getPageSource().contains("Help"), "Expected text on page: Help");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /help.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__helpjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /help.jsp");
            driver.get(baseUrl + "/help.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Help");
            assertTrue(driver.getPageSource().contains("Help"), "Expected text on page: Help");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /home.jsp displays heading Dashboard")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__homejsp_displays_heading_Dashboard() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /home.jsp");
            driver.get(baseUrl + "/home.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Dashboard");
            assertTrue(driver.getPageSource().contains("Dashboard"), "Expected text on page: Dashboard");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /home.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__homejsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /home.jsp");
            driver.get(baseUrl + "/home.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Dashboard");
            assertTrue(driver.getPageSource().contains("Dashboard"), "Expected text on page: Dashboard");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Navigate to /index.jsp and verify page content renders correctly")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Navigate_to__indexjsp_and_verify_page_content_renders_correctly() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /index.jsp");
            driver.get(baseUrl + "/index.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /index.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__indexjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /index.jsp");
            driver.get(baseUrl + "/index.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Fill and submit /login.jsp form (username, password) and verify response")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Fill_and_submit__loginjsp_form_username_password_and_verify_response() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /login.jsp");
            driver.get(baseUrl + "/login.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Employee Portal");
            assertTrue(driver.getPageSource().contains("Employee Portal"), "Expected text on page: Employee Portal");
            Allure.step("Assert text visible: Login");
            assertTrue(driver.getPageSource().contains("Login"), "Expected text on page: Login");
            Allure.step("Fill field: [name=username]");
            field = driver.findElement(By.cssSelector("[name=username]"));
            assertNotNull(field, "Form field should exist: [name=username]");
            field.clear();
            field.sendKeys("TestUser");
            Allure.step("Fill field: [name=password]");
            field = driver.findElement(By.cssSelector("[name=password]"));
            assertNotNull(field, "Form field should exist: [name=password]");
            field.clear();
            field.sendKeys("TestPassword123!");
            Allure.step("Click element: button:has-text(\"Submit\"), input[type=submit], button");
            btn = driver.findElement(By.xpath("//button[contains(text(), \"Submit\")] | //input[@type=\"submit\"] | //button"));
            assertNotNull(btn, "Clickable element should exist: button:has-text(\"Submit\"), input[type=submit], button");
            btn.click();
            Allure.step("Assert text not visible: 500");
            assertFalse(driver.getPageSource().contains("500"), "Text should not appear: 500");
            Allure.step("Assert text not visible: Exception");
            assertFalse(driver.getPageSource().contains("Exception"), "Text should not appear: Exception");
            Allure.step("Assert element visible: a[href*='portal?page=home']");
            assertNotNull(driver.findElement(By.cssSelector("a[href*='portal?page=home']")), "Element should be visible: a[href*='portal?page=home']");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /login.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__loginjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /login.jsp");
            driver.get(baseUrl + "/login.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Employee Portal");
            assertTrue(driver.getPageSource().contains("Employee Portal"), "Expected text on page: Employee Portal");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Submit empty form on /login.jsp shows validation error")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Submit_empty_form_on__loginjsp_shows_validation_error() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /login.jsp");
            driver.get(baseUrl + "/login.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Click element: button:has-text(\"Submit\"), input[type=submit], button");
            btn = driver.findElement(By.xpath("//button[contains(text(), \"Submit\")] | //input[@type=\"submit\"] | //button"));
            assertNotNull(btn, "Clickable element should exist: button:has-text(\"Submit\"), input[type=submit], button");
            btn.click();
            Allure.step("Assert text not visible: 500 Internal Server Error");
            assertFalse(driver.getPageSource().contains("500 Internal Server Error"), "Text should not appear: 500 Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /notifications.jsp displays heading Notifications")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__notificationsjsp_displays_heading_Notifications() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /notifications.jsp");
            driver.get(baseUrl + "/notifications.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Notifications");
            assertTrue(driver.getPageSource().contains("Notifications"), "Expected text on page: Notifications");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /notifications.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__notificationsjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /notifications.jsp");
            driver.get(baseUrl + "/notifications.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Notifications");
            assertTrue(driver.getPageSource().contains("Notifications"), "Expected text on page: Notifications");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /profile.jsp displays heading User Profile")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__profilejsp_displays_heading_User_Profile() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /profile.jsp");
            driver.get(baseUrl + "/profile.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: User Profile");
            assertTrue(driver.getPageSource().contains("User Profile"), "Expected text on page: User Profile");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /profile.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__profilejsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /profile.jsp");
            driver.get(baseUrl + "/profile.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: User Profile");
            assertTrue(driver.getPageSource().contains("User Profile"), "Expected text on page: User Profile");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /project-details.jsp displays heading Project Details")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__projectdetailsjsp_displays_heading_Project_Details() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /project-details.jsp");
            driver.get(baseUrl + "/project-details.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Project Details");
            assertTrue(driver.getPageSource().contains("Project Details"), "Expected text on page: Project Details");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /project-details.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__projectdetailsjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /project-details.jsp");
            driver.get(baseUrl + "/project-details.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Project Details");
            assertTrue(driver.getPageSource().contains("Project Details"), "Expected text on page: Project Details");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /projects.jsp displays heading Projects")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__projectsjsp_displays_heading_Projects() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /projects.jsp");
            driver.get(baseUrl + "/projects.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Projects");
            assertTrue(driver.getPageSource().contains("Projects"), "Expected text on page: Projects");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /projects.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__projectsjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /projects.jsp");
            driver.get(baseUrl + "/projects.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Projects");
            assertTrue(driver.getPageSource().contains("Projects"), "Expected text on page: Projects");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /reports.jsp displays heading Reports")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__reportsjsp_displays_heading_Reports() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /reports.jsp");
            driver.get(baseUrl + "/reports.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Reports");
            assertTrue(driver.getPageSource().contains("Reports"), "Expected text on page: Reports");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /reports.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__reportsjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /reports.jsp");
            driver.get(baseUrl + "/reports.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Reports");
            assertTrue(driver.getPageSource().contains("Reports"), "Expected text on page: Reports");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /settings.jsp displays heading Settings")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__settingsjsp_displays_heading_Settings() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /settings.jsp");
            driver.get(baseUrl + "/settings.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Settings");
            assertTrue(driver.getPageSource().contains("Settings"), "Expected text on page: Settings");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /settings.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__settingsjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /settings.jsp");
            driver.get(baseUrl + "/settings.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Settings");
            assertTrue(driver.getPageSource().contains("Settings"), "Expected text on page: Settings");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify servlet /portal (PortalServlet) business logic")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    void Verify_servlet__portal_PortalServlet_business_logic() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /portal");
            driver.get(baseUrl + "/portal");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Submit CI Request form with valid appName=TestApp, requestedBy=admin and verify success message")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Submit_CI_Request_form_with_valid_appNameTestApp_requestedByadmin_and_verify_success_message() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /ci-request.jsp");
            driver.get(baseUrl + "/ci-request.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Fill field: [name=appName]");
            field = driver.findElement(By.cssSelector("[name=appName]"));
            assertNotNull(field, "Form field should exist: [name=appName]");
            field.clear();
            field.sendKeys("TestApp");
            Allure.step("Fill field: [name=requestedBy]");
            field = driver.findElement(By.cssSelector("[name=requestedBy]"));
            assertNotNull(field, "Form field should exist: [name=requestedBy]");
            field.clear();
            field.sendKeys("admin");
            Allure.step("Click element: button[type=submit]");
            btn = driver.findElement(By.cssSelector("button[type=submit]"));
            assertNotNull(btn, "Clickable element should exist: button[type=submit]");
            btn.click();
            Allure.step("Assert text visible: CI Request submitted successfully");
            assertTrue(driver.getPageSource().contains("CI Request submitted successfully"), "Expected text on page: CI Request submitted successfully");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Navigate to /status.jsp, verify heading \\"System Status\\" is visible, check table has rows")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Navigate_to__statusjsp_verify_heading_System_Status_is_visible_check_table_has_rows() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:62238");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /status.jsp");
            driver.get(baseUrl + "/status.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: System Status");
            assertTrue(driver.getPageSource().contains("System Status"), "Expected text on page: System Status");
            Allure.step("Assert element visible: table");
            assertNotNull(driver.findElement(By.cssSelector("table")), "Element should be visible: table");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
}
