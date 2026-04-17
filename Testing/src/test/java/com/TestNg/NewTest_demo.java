package com.TestNg;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;

public class NewTest_demo {
	WebDriver d;
  @Test
  public void login() {
	 d.findElement(By.xpath("//a[@id='login2']")).click();
	 WebElement username=d.findElement(By.xpath("//input[@id=\"loginusername\"]"));
	 username.sendKeys("TamilKumar");
	 WebElement password=d.findElement(By.xpath("//input[@id=\"loginpassword\"]"));
	 password.sendKeys("Kiot1234");
	 d.findElement(By.xpath("//button[text()='Log in']")).click();
  }
  @BeforeTest
  public void beforeTest() {
	  ChromeOptions option=new ChromeOptions();
	  option.addArguments("--start-maximized");
	  option.addArguments("--headless");
	  d= new ChromeDriver(option);
	  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  d.get("https://www.demoblaze.com/");
	  
  }

  @AfterTest
  public void afterTest() {
	  d.quit();
  }

}
