package Automation;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleStaticAlert {
    public static void main(String[] args) {
        handleStaticAlert();
    }

    public static void handleStaticAlert() {
        WebDriver oBrowser = null;
        try {
            oBrowser = new ChromeDriver();
            oBrowser.manage().window().maximize();

            oBrowser.
                    navigate().to("file:///C:/Users/Nithin%20R/Documents/Alert.html");
            Thread.sleep(2000);

            //Click the 'alertBtn'
            oBrowser.findElement(By.xpath("//input[@id='btn_id1']")).click();
            Thread.sleep(1000);
            Alert oAlert = oBrowser.switchTo().alert();
            System.out.println(oAlert.getText());
            oAlert.accept();

            Thread.sleep(2000);
            oBrowser.close();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            oBrowser = null;
        }
    }


}
