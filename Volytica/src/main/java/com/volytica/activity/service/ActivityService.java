package com.volytica.activity.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.volytica.model.storedprocedure.ActivityGetActivities;

@Service
public interface ActivityService {
	public List<ActivityGetActivities> getActivityList();
	public void createActivity();
	public void lockActivity();
}
