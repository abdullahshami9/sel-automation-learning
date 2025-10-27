package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws InterruptedException {
        System.setProperty("webdriver.chrome.driver","C:\\Browser drivers\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.shaadi.com");
//        System.out.println("hellow shamoOo");
        
        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.close();
    }
}
