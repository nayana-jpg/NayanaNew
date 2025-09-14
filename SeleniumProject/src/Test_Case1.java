import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test_Case1 {

        public static void main(String[] args) {
            testScript();
        }

        public static void testScript() {
            WebDriver oBrowser = null;
            try {
                //1. open the browser
                oBrowser = new ChromeDriver();
                oBrowser.manage().window().maximize();

                //2. navigate the URL
                oBrowser.navigate().to("http://localhost/login.do");
                Thread.sleep(2000);

                //3. Login with valid credentials & click on "Login" button
                oBrowser.findElement(By.id("username")).sendKeys("admin");
                oBrowser.findElement(By.name("pwd")).sendKeys("manager");
                oBrowser.findElement(By.id("loginButton")).click();
                Thread.sleep(2000);

                //4. verify login is successful
                String strText = oBrowser.findElement(By.xpath("//td[@class='pagetitle']")).getText();
                if (strText.equalsIgnoreCase("Enter Time-Track")) {
                    System.out.println("Login to actiTime was successful");
                } else {
                    System.out.println("Failed to login to ActiTime");
                    return;
                }


            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                oBrowser = null;
            }
        }
    }

