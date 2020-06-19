package com.volytica.util.dao;

import java.util.List;

import org.springframework.stereotype.Service;

import com.volytica.model.storedprocedure.InterceptGetInterceptImportSettings;
import com.volytica.model.storedprocedure.LookupList;

@Service
public interface LookupListDAO {

	public List<LookupList> getLookupList(String module, String list);
	
}
