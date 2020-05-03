package com.volytica.util.service;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class FormatValueImpl implements FormatValue {

	@Override
	public String formatDate(Date dateIn, Integer formatType) {
		
		if(dateIn != null && formatType != null) {
			String pattern;
			
			switch (formatType) {
			case 1:
				pattern = "MM/dd/yyyy";
				break;
				
			case 2:
				pattern = "MM/dd/yyyy HH:mm";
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

	@Override
	public String formatCurrency(Double doubleIn, Integer formatType) {
		
		if(doubleIn != null && formatType != null) {
			NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
			String formatted = nf.format(doubleIn);
			formatted = "99.999";
			return formatted;
		} else {
			return null;
		}
	}

}