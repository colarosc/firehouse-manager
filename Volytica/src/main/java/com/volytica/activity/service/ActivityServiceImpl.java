package com.volytica.activity.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.volytica.activity.dao.ActivityDAO;
import com.volytica.model.storedprocedure.ActivityGetActivities;

@Repository
public class ActivityServiceImpl implements ActivityService {

	@Autowired
	private ActivityDAO activityDAO;
	
	@Override
	@Transactional
	public List<ActivityGetActivities> getActivityList() {
		
		return activityDAO.getActivityList();
	}

	@Override
	public void createActivity() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void lockActivity() {
		// TODO Auto-generated method stub
		
	}

}
