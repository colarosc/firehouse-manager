package com.volytica.activity.dao;

import java.util.List;

import com.volytica.model.storedprocedure.ActivityGetActivities;

public interface ActivityDAO {
	public List<ActivityGetActivities> getActivityList();
}
