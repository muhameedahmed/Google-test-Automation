package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;


public class ResultPage {
    WebDriver driver;
    By actual_result= By.xpath("//div[@id='result-stats']");
    By suggestion=By.xpath("//a[@class='k8XOCe R0xfCb VCOFK s8bAkb']");
    By nextPage=By.xpath("//*[@id='pnnext']/span[2]/span");
    By resultsOfPage=By.xpath("//div[@class='v7W49e']//div[@class=\"MjjYud\"]");
    By page3=By.xpath("//*[@id=\"botstuff\"]/div/div[3]/table/tbody/tr/td[4]/a");
    public ResultPage(WebDriver driver){
        this.driver=driver;
    }
    public WebElement numberOfResults(){
       return driver.findElement(actual_result);
    }
    public void validate_different_suggestions(){
        for (WebElement ele:driver.findElements(suggestion)){
            System.out.println(ele.getText()+"\n");
        }
    }
    public void goTo_SecondPage(){
        Actions actions=new Actions(driver);
        actions.moveToElement(driver.findElement(nextPage)).perform();
        driver.findElement(nextPage).click();
    }
    public int resOfPage2(){return driver.findElements(resultsOfPage).size();}
    public void goTo_ThirdPage(){
        driver.findElement(page3).click();
    }
    public int resOfPage3(){return driver.findElements(resultsOfPage).size();}
    public void validateResults_page2w3(){
        if(resOfPage2()==resOfPage3()){
            System.out.println("results on page 2 is equal to page 3 ");
        }else {
            System.out.println("results on page 2 is not equal to page 3 ");
        }
    }
}
