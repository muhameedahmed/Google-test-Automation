import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import pages.ResultPage;
import pages.searchPage;

public class testsecondscenario {
    WebDriver driver;
    @BeforeTest
    public void setup() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options=new ChromeOptions();
        options.addArguments("--incognito");
        driver=new ChromeDriver(options);
        driver.get("https://www.google.com/");
        driver.manage().window().maximize();
    }
    @Test
    public void test1(){
        searchPage searchPage=new searchPage(driver);
        ResultPage resultPage=new ResultPage(driver);
        searchPage.enter_anyKeyword("ahly");
        Assert.assertTrue(resultPage.numberOfResults().isDisplayed(),"results not displayed");
        resultPage.validate_different_suggestions();
        searchPage.remove_keyword();
        searchPage.enter_another_keyword("zamalek");
        resultPage.goTo_SecondPage();
        resultPage.goTo_ThirdPage();
        resultPage.validateResults_page2w3();

    }
    @AfterTest
    public void close(){
        driver.close();

    }
}
