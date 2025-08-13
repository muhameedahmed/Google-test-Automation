import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.util.List;


public class test {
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
        txt.sendKeys("test");
        txt.sendKeys(Keys.ENTER);
    }
    @Test(priority = 1)
    public void validateResults_page2w3() throws InterruptedException {
      //  Thread.sleep(2000);
        List<WebElement> links=driver.findElements(By.xpath("//a[@class='k8XOCe R0xfCb VCOFK s8bAkb']"));
        System.out.println("Number of suggestions :" +links.size());
        for (WebElement ele:links){
            System.out.println(ele.getText()+"\n");
        }




    }
}
