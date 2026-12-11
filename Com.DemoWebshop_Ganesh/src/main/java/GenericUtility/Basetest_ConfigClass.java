package GenericUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Com.DemoWebShop_POM.Home_Page;
import Com.DemoWebShop_POM.Login_Page;
import Com.DemoWebShop_POM.Welcome_Page;

public class Basetest_ConfigClass {

	// create global variables -spark,reports,test

	public ExtentSparkReporter spark;
	public ExtentReports reports;
	public ExtentTest test;

	// Global varaible for beforeclass
	public File_Utility fileUtil = new File_Utility(); // same name generic utility saved class--> (File_utility)
														// -mention here
	public WebDriver driver;
	public static WebDriver sDriver;

	// Global Varaible for Before Methods
	public Welcome_Page welcomepage;
	public Login_Page loginpage;
	public Home_Page homepage;

	public WebDriver_Utility webDriverUtil = new WebDriver_Utility(); // create when writing test script(src/main/java)

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("Before Suite DataBase");
	}

	@BeforeTest
	public void beforeTest() {

		System.out.println("Before Test");
		spark = new ExtentSparkReporter(FrameWorkConstants.reportsPath);
		reports = new ExtentReports();
		reports.attachReporter(spark);
		test = reports.createTest("DemoWebShop");
	}

	@AfterTest
	public void afterTest() {
		reports.flush();
	}

	@BeforeClass
	public void beforeClass() throws IOException {
		System.out.println("Before Class");
		//below 2 lines run on ecplise software and also cmd ....mvn test
		
		String browser = fileUtil.readDataFromPropertyFile("browserName");
		String url = fileUtil.readDataFromPropertyFile("url");

		// //if we want to run these scripts execution in comment prompet..add below 2 lines....
		// //it will execute only in cmd..or uncomment above 2 lines and execute in ecplise
		// //In CMD promt (enter  mvntest -DbrowserName=edge -DbaseUrl=https://demowebshop.tricentis.com/)
		
		//String browser = System.getProperty("browserName");
		//String url = System.getProperty("baseurl");
		
		if (browser.equalsIgnoreCase("chrome")) { // copy from crossbrowser
			System.out.println("Chrome Browser");
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			System.out.println("Edge Browser");
			driver = new EdgeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			System.out.println("Firefox Browser");
			driver = new FirefoxDriver();
		} else {
			System.out.println("Please pass the correct browser name");
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
	}

	@BeforeMethod
	public void beforeMethod() throws IOException {
		System.out.println("Before Method");
		welcomepage = new Welcome_Page(driver);
		welcomepage.getLoginBtn().click();
		
		loginpage = new Login_Page(driver);
		loginpage.getEmailTextField().sendKeys(fileUtil.readDataFromPropertyFile("username")); // fetching data from
																								// propertyFile
		loginpage.getPasswordTextField().sendKeys(fileUtil.readDataFromPropertyFile("password")); // fetching data from
																									// propertyFile
		loginpage.getLoginBtn().click();

		homepage = new Home_Page(driver);
	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("After Method");
		homepage.getLogoutBtn().click();
	}

	@AfterClass
	public void afterclass() throws InterruptedException {
		System.out.println("After class");
		Thread.sleep(3000);
		driver.quit();
	}

	@AfterSuite
	public void afterSuite() {
		System.out.println("After Suite Disconnect DataBase");
	}
}
