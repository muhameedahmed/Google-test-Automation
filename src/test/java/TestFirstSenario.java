import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.util.List;

public class TestFirstSenario {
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
    @Test(priority = 0)
    public void search(){
        WebElement txt =driver.findElement(By.name("q"));
        txt.sendKeys("instagram");
        txt.sendKeys(Keys.ENTER);
    }
    @Test(priority = 1)
    public void Assertion(){
        WebElement actual_result =driver.findElement(By.xpath("//div[@id='result-stats']"));
        String actual=actual_result.getText();
        System.out.println(actual);
        Assert.assertTrue(actual_result.isDisplayed(),"results not displayed");
    }
    @Test(priority = 2)
    public void different_suggestions(){
        List<WebElement> links=driver.findElements(By.xpath("//a[@class='k8XOCe R0xfCb VCOFK s8bAkb']"));
        System.out.println("Number of suggestions :" +links.size());
        for (WebElement ele:links){
            System.out.println(ele.getText()+"\n");
        }

    }
    @Test(priority = 3)
    public void Remove_search(){
        WebElement txt =driver.findElement(By.xpath("//*[@id=\"APjFqb\"]"));
        txt.clear();
        txt.sendKeys("AlAhly");
        txt.sendKeys(Keys.ENTER);
    }

    @Test(priority = 4)
    public void nextpage(){
        WebElement n=driver.findElement(By.xpath("//*[@id='pnnext']/span[2]/span"));
        Actions actions = new Actions(driver);
        actions.moveToElement(n).perform();
        n.click();
    }
    @Test(priority = 5)
    public void validateResults_page2w3()  {
        int page2Results=driver.findElements(By.xpath("//div[@class='v7W49e']//div[@class=\"MjjYud\"]")).size();
        System.out.println("number of results on page 2 :" +page2Results);

        WebElement page3=driver.findElement(By.xpath("//*[@id=\"botstuff\"]/div/div[3]/table/tbody/tr/td[4]/a"));
        page3.click();

        int page3Results=driver.findElements(By.xpath("//div[@class='v7W49e']//div[@class=\"MjjYud\"]")).size();
        System.out.println("number of results on page 3 :" +page3Results);

        if(page2Results==page3Results){
            System.out.println("results on page 2 is equal to page 3 ");
        }else {
            System.out.println("results on page 2 is not equal to page 3 ");
        }


    }


   @AfterTest
    public void close(){
        driver.close();

    }

}
