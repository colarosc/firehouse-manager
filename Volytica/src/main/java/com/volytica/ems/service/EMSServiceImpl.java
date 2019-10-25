package com.volytica.ems.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.model.storedprocedure.EMSGetDashboardTotals;

@Service
public class EMSServiceImpl implements EMSService {

	@Override
	@Transactional
	public EMSGetDashboardTotals getDashboardTotals() {
		// TODO Auto-generated method stub
		return null;
	}
	
}
