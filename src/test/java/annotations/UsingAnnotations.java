package annotations;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class UsingAnnotations {
	@BeforeSuite
	void abc() {
		System.out.println("Before Suite method");
	}
	@AfterSuite
	void xyz() {
		System.out.println("After Suite method");
	}
	@BeforeTest
	void pqr() {
		System.out.println("Before test method");
	}
	@AfterTest
	void mno() {
		System.out.println("After test method");
	}
	@BeforeClass
	void lmn() {
		System.out.println("Before class method");
	}
	@AfterClass
	void abcd() {
		System.out.println("After class method");
	}
	@BeforeMethod
	void abcf() {
		System.out.println("Before method");
	}
	@AfterMethod
	void abcq() {
		System.out.println("After method");
	}
	@Test(priority=1)
	void test1() {
		System.out.println("test1 method");
	}
	@Test(priority=2)
	void test2() {
		System.out.println("test2 method");
	}
}
