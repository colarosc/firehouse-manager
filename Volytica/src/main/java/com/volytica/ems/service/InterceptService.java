package com.volytica.ems.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.volytica.model.storedprocedure.EMSGetIntercepts;

@Service
public interface InterceptService {
	public List<EMSGetIntercepts> getIntercepts(Integer interceptId);
}
