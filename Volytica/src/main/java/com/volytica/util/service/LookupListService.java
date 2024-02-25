package com.volytica.util.service;

import java.util.List;

import com.volytica.model.storedprocedure.LookupList;
import com.volytica.model.storedprocedure.LookupListGetListValues;

public interface LookupListService {
	
	public List<LookupList> getLookupList(String module, String List);
	public List<LookupListGetListValues> getLookupList(String module, String list, String useDate);
}
