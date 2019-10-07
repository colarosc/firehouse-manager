package com.volytica.util.service;

import java.util.Date;

public interface FormatValue {
	public String formatDate(Date dateIn, int formatType);
	public String formatCurrency(Double doubleIn, int formatType);
}
