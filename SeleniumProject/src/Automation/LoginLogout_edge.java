package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;


public class LoginLogout_edge {
    public static void main(String[] args) {
        loginTestCase();
    }
    public static void loginTestCase() {
        ChromeDriver edge = null;
        try {
            //1. Open chrome browser
            edge = new ChromeDriver();
            edge.manage().window().maximize();


            //2. navigate the actiTime URL (wait for page to load)
            edge.get("http://www.naukri.com");
            Thread.sleep(2000);


            //3. enter user name



            //4. enter password
            edge.findElement(By.xpath("//a[@id='login_Layer']")).click();
            Thread.sleep(1500);


            edge.findElement(By.xpath("//input[@placeholder='Enter your active Email ID / Username']")).sendKeys("veereshveeru7829@gmail.com");
            Thread.sleep(1000);
            edge.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("7353@Veeru");
            Thread.sleep(1000);
            edge.findElement(By.xpath("//button[normalize-space()='Login']")).click();


            //6. Verify login is successful
            String text = edge.findElement(By.xpath("//td[@class='pagetitle']")).getText();
            if(text.equalsIgnoreCase("Enter Time-Track")) {
                System.out.println("Login to ActiTime is successful");
            }else {
                System.out.println("Failed to login to actiTime");
                return;
            }


            //7. Logout from actiTime (wait for page to load)
            edge.findElement(By.xpath("//a[@id='logoutLink']")).click();
            Thread.sleep(2000);


            //8. Verify logout successful
            if(edge.findElement(By.xpath("//tbody/tr/td[@id='logoContainer']/div/img[1]")).isDisplayed()) {
                System.out.println("Logout from actiTime is succesful");
            }else {
                System.out.println("FAiled to logout from actiTime");
                return;
            }


            //9. close the browser
            edge.close();
        }catch(Exception e) {
            e.printStackTrace();
        }
        finally {
            edge = null;
        }
    }

    }


