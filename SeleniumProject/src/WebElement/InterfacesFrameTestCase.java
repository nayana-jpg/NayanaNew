package WebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class InterfacesFrameTestCase {
    public static void main(String[] args) {
        interfaceFrameTestCase();
    }

    public static void interfaceFrameTestCase() {


        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();

            // Step 1: Open application
            driver.get("https://docs.oracle.com/javase/8/docs/api/");

            // Step 2: Read title & URL
            System.out.println("Main Page Title: " + driver.getTitle());
            System.out.println("Main Page URL: " + driver.getCurrentUrl());

            // Step 3: Switch using index to "Packages" frame & click java.awt link
            driver.switchTo().frame(0);  // Packages frame
            driver.findElement(By.linkText("java.awt")).click();

            // Step 4: Go back to main page
            driver.switchTo().defaultContent();

            // Step 5: Switch using name/id to "Interfaces" frame
            driver.switchTo().frame("packageFrame"); // name attribute = packageFrame

            // Step 6: Click on "ActiveEvent" link
            driver.findElement(By.linkText("ActiveEvent")).click();

            // Step 7: Go back to main page
            driver.switchTo().defaultContent();

            // Step 8: Switch using WebElement to "Interface ActiveEvent" frame
            WebElement classFrame = driver.findElement(By.name("classFrame"));
            driver.switchTo().frame(classFrame);

            // Step 9: Read page header "Interface ActiveEvent"
            String header = driver.findElement(By.cssSelector("h2.title")).getText();
            System.out.println("Page Header: " + header);

            // Step 10: Go back to main page
            driver.switchTo().defaultContent();

            // Step 11: Close main page
            driver.close();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
