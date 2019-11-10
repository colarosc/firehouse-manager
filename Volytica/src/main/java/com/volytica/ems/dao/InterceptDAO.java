package com.volytica.ems.dao;

import java.util.List;

import com.volytica.model.storedprocedure.EMSGetIntercepts;

public interface InterceptDAO {
	
	public List<EMSGetIntercepts> getIntercepts(Integer interceptId);
}
