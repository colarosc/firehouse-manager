package com.volytica.util.service;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class FormatValue<T> {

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
}