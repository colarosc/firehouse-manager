package com.volytica.util.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;

import com.volytica.model.storedprocedure.LookupList;
import com.volytica.util.dao.LookupListDAO;

@Service
public class LookupListServiceImpl implements LookupListService {
	
	@Autowired
	private LookupListDAO lookupListDAO;
	
	@Override
	@Transactional
	public List<LookupList> getLookupList(String module, String list) {
		
		return lookupListDAO.getLookupList(module, list);
	}
	

}
