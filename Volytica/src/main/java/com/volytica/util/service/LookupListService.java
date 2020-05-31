package com.volytica.util.service;

import java.util.List;

import com.volytica.model.storedprocedure.LookupList;

public interface LookupListService {
	
	public List<LookupList> getLookupList(String module, String List);
	
}
