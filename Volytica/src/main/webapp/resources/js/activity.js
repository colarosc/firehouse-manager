class activity {
	
	constructor(activityId){
		this.activityId = activityId;
	}

	getActivityId(){
		return this.activityId;
	}
	
	setActivityId(activityId){
		this.activityId = activityId;
	}
	
	lockActivity(activityId){
		
		var returnCode;
		
		$.ajax({
			url: "/FHM/Activity/LockActivity",
			method: "POST",
			async: false,
			data: {
				activityId: this.activityId
			},
			success: function(data){
				if(data.returnCode == 0){
					location.reload();
				} else {
					alertToast("warning",data.returnMessage,10);	
				}
				
				returnCode = data.returnCode;
			},
			error: function(data){
				alertToast("danger","Error locking activity.");
				
				returnCode = data.returnCode;
			}
		});
		
		return returnCode;
	}
	
	unlockActivity(){
		
		var returnCode;
		
		$.ajax({
			url: "/FHM/Activity/UnlockActivity",
			method: "POST",
			async: false,
			data: {
				activityId: this.activityId
			},
			success: function(data){
				if(data.returnCode == 0){
					location.reload();
				} else {
					alertToast("warning",data.returnMessage)
				}
				
				returnCode = data.returnCode;
			},
			error: function(data){
				alertToast("danger","Error unlocking activity.");
				
				returnCode = data.returnCode;
			}
		});
		
		return returnCode;
	}
	
	deleteActivity(){

		var returnCode;
		
		$.ajax({
			url: "/FHM/Activity/DeleteActivity",
			method: "POST",
			async: false,
			data: {
				activityId: this.activityId
			},
			success: function(data){
				if(data.returnCode != 0){
					alertToast("warning",data.returnMessage);
				} else {
					returnCode = data.returnCode;
				}
			},
			error: function(data){
				alertToast("danger","Error deleting activity.");
				returnCode = 1;
			}
		});
		
		return returnCode;
	}
	
	saveActivity(activityObj){
		
		var x = 1;
			
		$.ajax({
			url: "/FHM/Activity/SaveActivity",
			method: "POST",
			async: false,
			data: {
				activityId: activityObj.activityId,
				activityDate: activityObj.activityDate,
				activityTypeId: activityObj.activityTypeId,
				fireIncidentNumber: activityObj.fireIncidentNumber,
				emsIncidentNumber: activityObj.emsIncidentNumber,
				incidentLocation: activityObj.incidentLocation,
				city: activityObj.city,
				outcome: activityObj.outcome,
				destination: activityObj.destination,
				als: activityObj.als,
				comment: activityObj.comment,
				pointHours: activityObj.pointHours
			},
			success: function(data){
				if(data.returnCode != 0){
					alertToast("warning",data.returnMessage);
				} else {
					alertToast("success",data.returnMessage);
				}
				
				x = data.returnCode;
			},
			error: function(data){
				alertToast("danger","Error saving activity. Scripting call failed.",10);
				
				x = data.returnCode;
			}
		});
		
		return x;
	}
	
	saveStaffAssignment(staffId, assignmentPositionId, prevStaffId, override){
		
		var returnId = staffId; 
		
		$.ajax({
			url: "/FHM/Activity/AssignStaffToActivity",
			method: "POST",
			data: {
				activityId: this.activityId,
				assignmentPositionId: assignmentPositionId,
				staffId: staffId,
				override: override
			},
			async: false,
			success: function(data){
				if(data.returnCode == 1){
					// Set staff ID to previous staff ID to restore drop down value
					returnId = prevStaffId;
					
					alert(data.returnMessage);
				} else if(data.returnCode == 2){
					// Set staff ID to previous staff ID to restore drop down value
					returnId = prevStaffId;
					
					// Display alert modal
					$("#alreadyAssignedMessage").text(data.returnMessage);
					$("#alreadyAssignedModal").modal("show");
					alertToast("warning",data.returnMessage, 10);
				} else {
					returnId = staffId;
					
					alertToast("success",data.returnMessage);
				}
			},
			error: function(data){
				// Set staff ID to previous staff ID to restore drop down value
				returnId = prevStaffId;
				
				alert("Error assigning staff to activity.");
			}
		});
		
		return returnId;
	}
	
	removeStaffAssignment(staffId){
		
		$.ajax({
			url: "/FHM/Activity/UnassignStaffFromActivity",
			method: "POST",
			data: {
				activityId: $("#activityId").val(),
				staffId: staffId
			},
			async: false,
			success: function(data){
				if(data.returnCode == 1){
					alertToast("warning",data.returnMessage);
				} else {
					alertToast("success",data.returnMessage);
				}
			},
			error: function(data){
				alertToast("danger","Error removing staff from activity.");
			}
		});
	}
	
	assignStaffToRole(staffId, roleId){
		
		$.ajax({
			url: "/FHM/Activity/AssignStaffToRole",
			method: "POST",
			async: false,
			data: {
				activityId: this.activityId,
				roleId: roleId,
				staffId: staffId
			},
			success: function(data){
				if(data.returnCode == 1){
					alertToast("warning",data.returnMessage);
				} else {
					alertToast("success",data.returnMessage);
				}
			},
			error: function(data){
				alertToast("danger","Error updating role.");
			}
		});
	}
}

/*
function lockActivity(activityId){
	$.ajax({
		url: "/FHM/Activity/LockActivity",
		method: "POST",
		async: true,
		data: {
			activityId: activityId
		},
		success: function(data){
			if(data.returnCode == 0){
				location.reload();
			} else {
				alert(data.returnMessage);	
			}
		},
		error: function(data){
			alert("Error locking activity.");
		}
	});
}

function unlockActivity(activityId){
	$.ajax({
		url: "/FHM/Activity/UnlockActivity",
		method: "POST",
		data: {
			activityId: activityId
		},
		success: function(data){
			if(data.returnCode == 0){
				location.reload();
			} else {
				alert(data.returnMessage);	
			}
		},
		error: function(data){
			alert("Error unlocking activity.");
		}
	});
}

function assignStaffToRole(activityId, staffId, roleId){
	
	$.ajax({
		url: "/FHM/Activity/AssignStaffToRole",
		method: "POST",
		data: {
			activityId: activityId,
			roleId: roleId,
			staffId: staffId
		},
		success: function(data){
			if(data.returnCode == 1){
				alert(data.returnMessage);
			}
		},
		error: function(data){
			alert("Error updating role.");
		}
	});
}
*/
