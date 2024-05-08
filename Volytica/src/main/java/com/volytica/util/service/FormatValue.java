package com.volytica.util.service;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class FormatValue<T> {

	/**
	 * Will return NULL if invalid parsing occurs.
	 * 
	 * 1 - MM/dd/yyyy
	 * 2 - MM/dd/yyyy HH:mm
	 * 3 - HH:mm
	 * 4 - HH:mm:ss
	 * 5 - yyyy-MM-dd HH:mm:ss
	 * DEFAULT - MM/dd/yyyy HH:mm:ss
	 */
	public static String formatDate(Date dateIn, Integer formatType) {
		
		if(dateIn != null && formatType != null) {
			String pattern;
			
			switch (formatType) {
			case 1:
				pattern = "MM/dd/yyyy";
				break;
				
			case 2:
				pattern = "MM/dd/yyyy HH:mm";
				break;
				
			case 3:
				pattern = "HH:mm";
				break;
				
			case 4:
				pattern = "HH:mm:ss";
				break;
	
			case 5:
				pattern = "yyyy-MM-dd HH:mm:ss";
				break;
				
			default:
				pattern = "MM/dd/yyyy HH:mm:ss";
				break;
			}
			
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
			String date = simpleDateFormat.format(dateIn);
			
			return date;
		} else {
			return null;
		}
	}
	
	/**
	 * Will return NULL if invalid parsing occurs.
	 * MM - Month
	 * dd - Day
	 * yyyy - Year
	 * HH - Hour
	 * mm - minute
	 * ss - Second
	 */
	public static String formatDate(Date dateIn, String pattern) {
		
		String date = null;
	
		try {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
			date = simpleDateFormat.format(dateIn);
		} catch(Exception e) {
			date = null;
		}
		
		return date;
	}

	public static String formatCurrency(Double doubleIn, Integer formatType) {
		
		if(doubleIn != null && formatType != null) {
			NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
			String formatted = nf.format(doubleIn);
			
			return formatted;
		} else {
			return null;
		}
	}

	public static String emptyToNull(String string) {
		
		if(string.isEmpty()) {
			string = null;
		}
		
		return string;
	}
	
	public static String formatNumberWithSeperator(Integer numberToFormat) {
		double number = numberToFormat;
        DecimalFormat decimalFormat = new DecimalFormat("#,###");
        String formattedNumber = decimalFormat.format(number);
        
        return formattedNumber;
	}
}