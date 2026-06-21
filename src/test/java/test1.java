import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class test1 {

    WebDriver driver;


    @BeforeTest
    public void setup() {
        WebDriverManager.chromedriver();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void test1(){
        driver.get("https://www.google.com/");
        String title=driver.getTitle();
        System.out.println("The title is: " + title);
        Assert.assertTrue(title.contains("Google"));
    }

    @Test
    public void test(){
        driver.get("https://www.google.com/");
        String title=driver.getTitle();
        System.out.println("The title is: " + title);
        Assert.assertTrue(title.contains("Google"));
    }

    @AfterTest
    public void close()
    {
       if(driver!=null){
           driver.quit();
       }
    }

}
