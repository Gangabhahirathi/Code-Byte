package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;


// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
        @Test
        public void testCase01() throws InterruptedException
        {
    driver.get("https://www.flipkart.com/");
    Thread.sleep(2000);
    //line
//line22
   //driver.findElement(By.cssSelector(".b3wTlE")).click();
    driver.findElement(By.name("q")).sendKeys("Washing Machine", Keys.ENTER);
     //Happy path
    driver.findElement(By.xpath("//div[text()='Popularity']")).click();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".MKiFS6")));
    List<WebElement> ratings=driver.findElements(By.cssSelector(".MKiFS6"));
            int count =0;

    for(WebElement rating:ratings)
    {
        try{
        String ratingText=rating.getText();

        double ratingValue=Double.parseDouble(ratingText.split(" ")[0]);
        if(ratingValue<=4.0)
        {
            System.out.println("Rating less than 4: "+ratingText);
            count++;
        }
            if(count==0)
        {
            System.out.println("All ratings are above 4");
        }
        System.out.println("Total ratings less than 4: "+count);
        }
        catch(StaleElementReferenceException e)
                {
                            System.out.println("Skipping stale element");

            // Handle any exceptions (e.g., missing elements) gracefully
            continue;
        }
    }

    }
@Test
    public void testCase02() throws InterruptedException
    {
            driver.get("https://www.flipkart.com/");
    //driver.findElement(By.xpath("//button[text()='✕']")).click();
   // Thread.sleep(2000);

      // driver.findElement(By.cssSelector(".b3wTlE")).click();

    driver.findElement(By.name("q")).sendKeys("iphone", Keys.ENTER);
    List<WebElement> iphone=driver.findElements(By.cssSelector(".jIjQ8S"));
    List<WebElement> tiles=driver.findElements(By.cssSelector(".RG5Slk"));
    List<WebElement> offers=driver.findElements(By.cssSelector(".HQe8jr"));

    for(WebElement offer :offers)
    {
        String offerText=offer.getText();
        int offerValue=Integer.parseInt(offerText.split("%")[0]);

    
        if(offerValue>=17)
        {
            int index=offers.indexOf(offer);
            String tileText=tiles.get(index).getText();
            String iphoneText=iphone.get(index).getText();
            System.out.println("Tile: "+tileText);
            System.out.println("Iphone: "+iphoneText);
            System.out.println("Offer: "+offerText);
            System.out.println("-----------------------------");
        }
    }
    }     
    @Test
    public void testCase03() throws InterruptedException
    {
        driver.get("https://www.flipkart.com/");
        Thread.sleep(2000);
    //driver.findElement(By.cssSelector(".b3wTlE")).click();
    driver.findElement(By.name("q")).sendKeys("Coffee Mug", Keys.ENTER);
    Thread.sleep(2000);
        driver.findElement(By.xpath("//div[contains(text(),'4') and contains(text(),'above')]")).click();
         Thread.sleep(3000);
    List<WebElement> products = driver.findElements(By.cssSelector("div[data-id]"));

     int count = 0;

    for (WebElement product : products) {

        try {
            String title = product.findElement(By.cssSelector(".wjcEIp")).getText();

            String price = product.findElement(By.cssSelector(".Nx9bqj")).getText();

            String rating = product.findElement(By.cssSelector(".XQDdHH")).getText();

            String reviewText = product.findElement(By.cssSelector(".Wphh3N")).getText();
                        String reviewCountText = reviewText.split("&")[1]
                    .replaceAll("[^0-9]", "");

            int reviewCount = Integer.parseInt(reviewCountText);

            if (reviewCount >= 1000) {

                String offer = "";

                try {
                    offer = product.findElement(By.cssSelector(".UkUFwK")).getText();
                } catch (Exception e) {
                    offer = "No Offer";
                }

                String imageURL = product.findElement(By.tagName("img"))
                        .getAttribute("src");

                System.out.println("Title      : " + title);
                System.out.println("Price      : " + price);
                System.out.println("Rating     : " + rating);
                System.out.println("Reviews    : " + reviewCount);
                System.out.println("Offer      : " + offer);
                System.out.println("Image URL  : " + imageURL);
                System.out.println("--------------------------------");

                count++;
                                if (count == 5) {
                    break;
                }
            }
        } catch (Exception e) {
            // Handle any exceptions (e.g., missing elements) gracefully
            continue;
        }
    }
        System.out.println("Total Products Printed: " + count);





    }



    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}