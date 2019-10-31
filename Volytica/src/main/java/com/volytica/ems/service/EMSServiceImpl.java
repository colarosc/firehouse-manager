package com.volytica.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.ems.dao.EMSDAO;
import com.volytica.model.storedprocedure.EMSGetActivity;
import com.volytica.model.storedprocedure.EMSGetDashboardTotals;

@Service
public class EMSServiceImpl implements EMSService {
	
	@Autowired
	private EMSDAO emsDAO;

	@Override
	@Transactional
	public EMSGetDashboardTotals getDashboardTotals() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	@Transactional
	public List<EMSGetActivity> getActivity(int activityId) {
		
		return emsDAO.getActivity(activityId);
	}
	
}
