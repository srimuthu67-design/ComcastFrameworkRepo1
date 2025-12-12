package practice_datadriventesting;

import org.testng.annotations.Test;

public class ReadRuntimeMavenParameterTest {

	@Test
	public void runtimeParameterTest() {
		String browser=System.getProperty("browser");
		String url=System.getProperty("url");
		String username=System.getProperty("un");
		String password=System.getProperty("pw");
		
		System.out.println("Env Data==>Browser==>"+browser);
		System.out.println("Env Data==>url==>"+url);
		System.out.println("Env Data==>UserName==>"+username);
		System.out.println("Env Data==>PassWord==>"+password);
	}

}
