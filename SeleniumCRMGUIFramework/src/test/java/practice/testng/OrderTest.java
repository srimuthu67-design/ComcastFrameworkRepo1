package practice.testng;

import org.testng.annotations.Test;

public class OrderTest {
	
	@Test(invocationCount=10)
	public void orderTest() {
		System.out.println("Execute order test");
	}
	
	@Test(enabled=false)
	public void cancelOrder() {
		System.out.println("Execute cancel order");
	}
}
