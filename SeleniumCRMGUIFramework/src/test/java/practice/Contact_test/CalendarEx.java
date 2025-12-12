package practice.Contact_test;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class CalendarEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date dateobj=new Date();
		//System.out.println(dateobj.toString());--> to print system date and time
		SimpleDateFormat sim=new SimpleDateFormat("YYYY-MM-dd");
		String date=sim.format(dateobj);
		System.out.println(date);
		
		Calendar cal=sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,30);
		String dateRequires=sim.format(cal.getTime());
		System.out.println(dateRequires);
		
		

	}

}
