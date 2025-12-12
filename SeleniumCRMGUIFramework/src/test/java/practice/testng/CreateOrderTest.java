package practice.testng;

import org.testng.annotations.Test;

public class CreateOrderTest {
	
	@Test
	public void createOrderTest() {
		System.out.println("Execute create order test");
	}
	
	@Test(dependsOnMethods="createOrderTest")
	public void billingAnOrderTest() {
		System.out.println("Execute Billing An order Test");
	}
	
	@Test(dependsOnMethods="billingAnOrderTest")
	public void cancelOrderTest() {
		System.out.println("Execute Cancel An order Test");
	}
}
