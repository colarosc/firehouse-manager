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
					alertToast("warning",data.returnMessage,30);	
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
		
		$(".overlay").show();
		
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
		
		$(".overlay").hide();
		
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
					alertToast("danger",data.returnMessage,5);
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
					
					alertToast("danger",data.returnMessage,10);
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
					alertToast("danger",data.returnMessage,10);
				} else {
					alertToast("success",data.returnMessage);
				}
			},
			error: function(data){
				alertToast("danger","Error updating role.",10);
			}
		});
	}
	
	addNewActivity(activityDate, activityTimeHour, activityTimeMinute, isIncident){
		var isValid = 0;
		var activityDateTime = activityDate + " " + this.formatTime(activityTimeHour + ":" + activityTimeMinute)
		
		isValid = this.newActivityFormValidation(activityDate, activityTimeHour, activityTimeMinute);
		
		if (isValid == 1) {
			$.ajax({
				url: "/FHM/Activity/CreateNewActivity",
				method: "POST",
				data: {
					activityDate: activityDateTime,
					isIncident: isIncident
				},
				success: function(data){
					if(data.returnCode == 0){
						location.reload();
					} else {
						alert(data.returnMessage);	
					}
				},
				error: function(data){
					alert("Error creating new activity.");
				}
			});
		}
	}

	newActivityFormValidation(activityDate, activityTimeHour, activityTimeMinute){
		var isValid = 1;
		
		if(activityDate == ''){
			isValid = 0;
			$("#newActivityDate").addClass("is-invalid");
		} else {
			$("#newActivityDate").removeClass("is-invalid");
		}
		
		if(activityTimeHour == ''){
			isValid = 0;
			$("#newActivityTimeHour").addClass("is-invalid");
		} else {
			$("#newActivityTimeHour").removeClass("is-invalid");
		}
		
		if(activityTimeMinute == ''){
			isValid = 0;
			$("#newActivityTimeMinute").addClass("is-invalid");
		} else {
			$("#newActivityTimeMinute").removeClass("is-invalid");
		}
		
		return isValid;
	}
	
	formatTime(time){
		time = time.replace(":","").replace(" ","");
		
		if(time.match(/^[0-9][0-9][0-9][0-9]$/)){
			time = time.substring(0,2) + ":" + time.substring(2,4) + ":00";
		} else if(time.match(/^[0-9][0-9][0-9][0-9][0-9][0-9]$/)){
			time = time.substring(0,2) + ":" + time.substring(2,4) + time.substring(6,8);
		}
		
		if(!time.match(/^([0-1]?[0-9]|2[0-4]):([0-5][0-9])(:[0-5][0-9])?$/)){
			time = null;
		}
		
		return time;
	}

	getActivityImportDetail(activityImportId){
		
		var messageText = "";
		
		$.ajax({
			url: "/FHM/Activity/GetActivityImportDetail",
			method: "GET",
			async: false,
			data: {
				activityImportId: activityImportId
			},
			success: function(data){
				if(data.returnCode == 1){
					alertToast("warning",data.messageText,5);
				} else {
					messageText = data.messageText;
					$("#activityImportIncidentLocation").val(data.incidentLocation).change();
					$("#activityImportIncidentIdentifier").val(data.incidentIdentifier).change();
					$("#activityImportId").val(data.activityImportId).change();
					$("#activityImportIncidentDate").val(data.incidentDate).change();
					$("#activityImportIncidentType").val(data.incidentType).change();
					$("#activityImportFireIncidentNumber").val(data.fireIncidentNumber).change();
					$("#activityImportEMSIncidentNumber").val(data.emsIncidentNumber).change();
					$("#activityImportAssignedUnits").val(data.assignedUnits).change();
					$("#activityImportProcessed").val(data.proccessed).change();
					$("#activityImportNarrative").val(data.narrative).change();
					$("#activityImportActivityId").val(data.activityId).change();
					$("#activityImportCreated").val(data.created).change();
					$("#activityImportCreatedBy").val(data.createdBy).change();
					$("#activityImportUpdated").val(data.updated).change();
					$("#activityImportUpdatedBy").val(data.updatedBy).change();
				}
			},
			error: function(data){
				alertToast("danger","Error retrieving import data.",10);
			}
		});
		
		return messageText;
	}
	
	applyActivityImportDetail(activityImportId){
		
		var messageText = "";
		
		$.ajax({
			url: "/FHM/Activity/GetActivityImportDetail",
			method: "GET",
			async: false,
			data: {
				activityImportId: activityImportId
			},
			success: function(data){
				if(data.returnCode == 1){
					alertToast("warning",data.messageText,5);
				} else {
					$("#incidentLocation").val(data.incidentLocation).change();
					$("#fireIncidentNumber").val(data.fireIncidentNumber).change();
					$("#emsIncidentNumber").val(data.emsIncidentNumber).change();
					
					alertToast("success","Import data changes applied.",3);
				}
			},
			error: function(data){
				alertToast("danger","Error retrieving import data.",10);
			}
		});
	}
	
	checkRequiredFields(fields){
		
		var isValid = 1;
		
		for(let i = 0; i < fields.length; i++){
			if($(fields[i]).val() == ''){
				$(fields[i]).addClass('is-invalid');
				isValid = 0;
			} else {
				$(fields[i]).removeClass('is-invalid');
			}
		}
		
		return isValid;
	}
	
	checkRequiredTimes(fields){
		
		var isValid = 1;
		
		var time;
		
		for(let i = 0; i < fields.length; i++){
			time = this.formatTime($(fields[i]).val());
			
			if(!time){
				$(fields[i]).addClass('is-invalid');
				isValid = 0;
			} else {
				$(fields[i]).removeClass('is-invalid');
			}
		}
		
		return isValid;
	}
}