package SeleniumPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class FirstSeleniumProgram {


    public static void main(String[] args) throws InterruptedException {

        ChromeDriver driver = new ChromeDriver();

        driver.get("https://mvnrepository.com/search?q=selenium+java");
        driver.manage().window().maximize();

        Thread.sleep(5000);

        WebElement ele = driver.findElement(By.xpath("//a[text()='Selenium Java']"));

        ele.click();
        Thread.sleep(5000);

        System.out.println("Title of a page: "+ driver.getTitle());

        System.out.println("Current Url of a page: "+ driver.getCurrentUrl());

        driver.navigate().back();
        Thread.sleep(5000);

        driver.navigate().forward();
        Thread.sleep(5000);

        driver.navigate().refresh();
        Thread.sleep(5000);


        List<WebElement> allLinks = driver.findElements(By.xpath("//a"));

        for(WebElement element : allLinks){
            System.out.println(element.getText());
        }

//        System.out.println("get dom of a page: "+ driver.getPageSource());

        driver.close();



    }






}
