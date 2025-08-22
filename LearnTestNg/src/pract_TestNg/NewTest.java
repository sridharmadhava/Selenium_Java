package pract_TestNg;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class NewTest {
  @Test
  public void f() {
	  System.out.println("I am From test cases");
  }
//  public void second() {
//	  System.out.println("I am From second test cases");
//  }
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("I am before test method");
	  
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("I am after test");
  }

  @BeforeClass
  public void beforeClass() {
	  System.out.println("I am before test");
  }

  @AfterClass
  public void afterClass() {
	  System.out.println("I am afterclass test");
  }

  @BeforeTest
  public void beforeTest() {
	  System.out.println("I am beforeTest test");
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("I am from aftertest");
  }

  @BeforeSuite
  public void beforeSuite() {
	  System.out.println("I am Before Suite");
  }

  @AfterSuite
  public void afterSuite() {
	  System.out.println("I am after Suite");
  }

}
