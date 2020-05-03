package com.volytica.activity.service;

import java.util.List;

import com.volytica.model.storedprocedure.ActivityGetActivities;
import com.volytica.model.storedprocedure.ActivityGetActivityDetail;
import com.volytica.model.storedprocedure.ActivityGetIncidentApparatus;
import com.volytica.model.storedprocedure.ActivityGetIncidentPositions;

public interface ActivityService {
	public List<ActivityGetActivities> getActivityList(ActivityGetActivities activity);
	public ActivityGetActivityDetail getActivityDetail(int activityId);
	public void createActivity();
	public void lockActivity();
	public List<ActivityGetIncidentApparatus> getIncidentApparatus(int activityId);
	public List<ActivityGetIncidentPositions> getIncidentPositions(int activityId);
}
