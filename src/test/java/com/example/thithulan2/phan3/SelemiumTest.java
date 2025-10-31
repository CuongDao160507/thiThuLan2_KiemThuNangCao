package com.example.thithulan2.phan3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SelemiumTest {
    WebDriver driver;

    @BeforeTest
    public void beforeTest() {
        driver = new ChromeDriver();
    }

    @Test
    public void testRegister() {
        driver.get("https://hoctotlamhay.vn/register");
        driver.findElement(By.id("name")).sendKeys("cuongDao1605");
        driver.findElement(By.id("user_email")).sendKeys("cuongDao1605@gmail.com");
        driver.findElement(By.id("password")).sendKeys("cuongDao1605");
        driver.findElement(By.linkText("Đăng ký")).click();
    }

    @Test
    public void testLogin() {
        driver.get("https://hoctotlamhay.vn/login");
        driver.findElement(By.id("user_email")).sendKeys("cuongDao1605");
        driver.findElement(By.id("password")).sendKeys("cuongDao1605@gmail.com");
        driver.findElement(By.linkText("Đăng nhập")).click();
    }

    @AfterTest
    public void afterTest() {
        driver.quit();
    }
}
