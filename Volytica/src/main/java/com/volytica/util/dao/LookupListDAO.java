package com.volytica.util.dao;

import java.util.List;

import org.springframework.stereotype.Service;

import com.volytica.model.storedprocedure.LookupList;
import com.volytica.model.storedprocedure.LookupListGetListValues;

@Service
public interface LookupListDAO {

	public List<LookupList> getLookupList(String module, String list);
	public List<LookupListGetListValues> getLookupList(String module, String list, String useDate);
}
