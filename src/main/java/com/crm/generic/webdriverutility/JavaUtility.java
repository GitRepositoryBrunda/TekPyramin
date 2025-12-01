package com.crm.generic.webdriverutility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
/**
 * This a generic method to access system date and time
 * @param bound
 * @return
 */
public class JavaUtility{
/**
 * This is a generic class to access all java library related methods	
 * @param pattern
 * @return
 */
	public String getCalendarCurrentDate(String pattern) {
	Calendar cal=Calendar.getInstance();
	Date d=cal.getTime();
	SimpleDateFormat sdf= new SimpleDateFormat(pattern);
	String value=sdf.format(d);
	return value;
}
	/**
	 * This a function to fetch required date from system calendar
	 * @param pattern
	 * @param reqDate
	 * @return
	 */
	public String getCalendarRequiredDate(String pattern, int reqDate) {
		Calendar cal=Calendar.getInstance();
		cal.add(Calendar.DATE, reqDate);
		Date d=cal.getTime();
		SimpleDateFormat sdf= new SimpleDateFormat(pattern);
		String value=sdf.format(d);
		return value;
	}
	
	/**
	 * This is a generic method to generate random number
	 * @param bound
	 * @return
	 */
	public int generateRandomNumbers(int bound) {
		Random r=new Random();
		int value=r.nextInt(bound);
		return value;

	}

}