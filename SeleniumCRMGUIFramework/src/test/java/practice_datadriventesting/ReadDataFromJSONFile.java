package practice_datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
public class ReadDataFromJSONFile {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
		//Step1: Parse JSON physical file into java object using JSON Parse class
		JSONParser parser=new JSONParser();
		Object obj=parser.parse(new FileReader("./TestData/appCommondata.json"));
		
		//Step2: Convert java object into JSON object using down casting
		JSONObject map = (JSONObject) obj;
		
		//Step3:Get the value from JSON file
		System.out.println(map.get("browser"));
		System.out.println(map.get("url"));
		System.out.println(map.get("username"));
		System.out.println(map.get("password"));
	}

}
