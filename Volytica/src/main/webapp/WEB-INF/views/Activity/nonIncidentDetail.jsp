<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>


<t:default>
	<jsp:attribute name="title">
		Activity
	</jsp:attribute>
	
	<jsp:attribute name="buttonGroup">
		<div class="d-print-none">
			<button id="saveActivity" type="button" class="btn btn-success btn-sm" <c:if test="${activityDetail.locked == 1}">disabled</c:if>><i class="far fa-save" aria-hidden="true"></i> Save</button>
			<c:if test="${activityDetail.locked == 0}"><button id="lockActivity"  type="button" class="btn btn-primary btn-sm"><span class="oi oi-lock-locked"></span> Lock</button></c:if>
			<c:if test="${activityDetail.locked == 1}"><button id="unlockActivity" type="button" class="btn btn-warning btn-sm"><span class="oi oi-lock-unlocked"></span> Unlock</button></c:if>
			<button type="button" class="btn btn-secondary btn-sm"><span class="oi oi-print"></span> Print</button>
			<button id="deleteActivity" type="button" class="btn btn-danger btn-sm" <c:if test="${activityDetail.locked == 1}">disabled</c:if>><span class="oi oi-trash"></span> Delete</button>
		</div>
	</jsp:attribute>
	
	<jsp:attribute name="content">
		<form:form id="nonIncidentForm">
			<fieldset id="disable" <c:if test="${activityDetail.locked == 1}">disabled</c:if>>
				<div class="row">
					<div class="form-group col-lg-3 col-md-6">
						<label for="activityType">Activity Type</label> 
						<select id="activityType" class="form-control form-control-sm" >
							<option value=""></option>
							<c:forEach items="${activityType}" var="type">
								<option value="${type.activityTypeId}" ${type.activityTypeId == activityDetail.activityTypeId ? 'selected="selected"' : ''}>${type.activityType}</option>
							</c:forEach>
						</select>
					</div>
					<div class="form-group col-lg-2 col-md-3 col-6">
						<label for="activityDate">Date</label> 
						<input type="text" id="activityDate" class="form-control form-control-sm datepicker" value="${activityDetail.activityDate}" disabled />
					</div>
					<div class="form-group col-lg-2 col-md-3 col-6">
						<label for="activityTime">Time</label> 
						<input type="text" id="activityTime" class="form-control form-control-sm" value="${activityDetail.activityTime}" disabled />
					</div>
					<div class="form-group col-lg-2 col-6">
						<label for="pointTime">Point Hours</label> 
						<input type="text" id="pointHours" class="form-control form-control-sm" value="${activityDetail.pointHours}" />
					</div>
					<div class="form-group col-lg-3 col-6">
						<label for="">Assignment</label>
						<select id="assignment" class="form-control form-control-sm">
							<c:forEach items="${assignments}" var="a">
								<option value="${a.assignmentId}">${a.assignmentName}</option>
							</c:forEach>
						</select>
					</div>
					<div class="form-group col-12">
						<label for="comment">Comment</label> <input type="text"
							id="comment" class="form-control form-control-sm" value="${activityDetail.comment}" />
					</div>
				</div>
				<hr>
				<div class="row">
					<div class="col-12">
					
						<ul class="nav nav-tabs">
						  <li class="nav-item">
						  	<a class="nav-link active" id="active-tab" data-toggle="tab" href="#activeTab" role="tab" aria-controls="activeTab" aria-selected="true">Active</a>
						  </li>
						  <li class="nav-item">
						    <a class="nav-link" id="inactive-tab" data-toggle="tab" href="#inactiveTab" role="tab" aria-controls="inactiveTab" aria-selected="false">Inactive</a>
						  </li>
						</ul>
						<div class="tab-content">
						<br />
							<div class="tab-pane fade show active" id="activeTab" role="tabpanel" aria-labelledby="active-tab">
								<div class="row">
									<c:forEach items="${staff}" var="s">
										<div class="col-xl-2 col-lg-3 col-md-4 col-sm-6 highlight <c:if test="${not empty s.assignmentPositionId}">bg-warning</c:if>" for="inlineCheckbox${s.staffId}">
											<div class="form-check form-check-inline">
											 	<input class="form-check-input" type="checkbox" id="inlineCheckbox${s.staffId}" staffId="${s.staffId}" value="option1" <c:if test="${not empty s.assignmentPositionId}">checked</c:if>>
											 	<label class="form-check-label p-3" style="display: block; width: 300px;" for="inlineCheckbox${s.staffId}"> ${s.displayName}</label>
											</div>
										</div>
									</c:forEach>
								</div>
							</div>
							<div class="tab-pane fade" id="inactiveTab" role="tabpanel" aria-labelledby="inactive-tab">
								<div class="row">
									<c:forEach items="${nonRecentStaff}" var="ns">
										<div class="col-xl-2 col-lg-3 col-md-4 col-sm-6 highlight <c:if test="${not empty ns.assignmentPositionId}">bg-warning</c:if>" for="inlineCheckbox${ns.staffId}">
											<div class="form-check form-check-inline">
											 	<input class="form-check-input" type="checkbox" id="inlineCheckbox${ns.staffId}" staffId="${ns.staffId}" value="option1" <c:if test="${not empty ns.assignmentPositionId}">checked</c:if>>
											 	<label class="form-check-label p-3" style="display: block; width: 300px;" for="inlineCheckbox${ns.staffId}"> ${ns.displayName}</label>
											</div>
										</div>
									</c:forEach>
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="row">
				
					<!--
					
					<div class="tab-content col-12" id="activeTabContent">
						<div class="tab-pane fade show active" id="activeTab" role="tabpanel" aria-labelledby="active-tab">
							<c:forEach items="${staff}" var="s">
								<div class="col-xl-2 col-lg-3 col-md-4 col-sm-6 p-3 highlight <c:if test="${not empty s.assignmentPositionId}">bg-warning</c:if>" for="inlineCheckbox${s.staffId}">
									<div class="form-check form-check-inline">
									 	<input class="form-check-input" type="checkbox" id="inlineCheckbox${s.staffId}" staffId="${s.staffId}" value="option1" <c:if test="${not empty s.assignmentPositionId}">checked</c:if>>
									 	<label class="form-check-label ml-3 p-0" for="inlineCheckbox${s.staffId}"> ${s.displayName}</label>
									</div>
								</div>
							</c:forEach>
						</div>
					</div>
					-->
				</div>
				<input type="hidden" id="activityId" value="${activityDetail.activityId}">  
			</fieldset>
		</form:form>
		
		<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="lockActivtyModal">
			<div class="modal-dialog  modal-sm">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">Lock Activity</h5>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						Are you sure you want to lock this activity?
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
						<button id="confirmLockActivity" type="button" class="btn btn-primary btn-sm"><span class="oi oi-lock-locked"></span> Lock</button>
					</div>
				</div>
			</div>
		</div>
		
		<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="deleteActivtyModal">
			<div class="modal-dialog  modal-sm">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">Delete Activity</h5>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						Are you sure you want to delete this activity?
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
						<button id="confirmDeleteActivity" type="button" class="btn btn-danger btn-sm"><span class="oi oi-trash"></span> Delete</button>
					</div>
				</div>
			</div>
		</div>
		
		<%@ include file="../Staff/staffActivityReportModal.jsp" %>
		
	</jsp:attribute>
</t:default>

<script type="text/javascript" src="${pageContext.request.contextPath}/resources/js/activity.js"></script>

<script>
	$(document).ready(function() {
		
		var unsavedChanges = 0;
		
		var isValid = 0;
		
		activity = new activity($("#activityId").val());
				
		$('.nav-tabs a').on('shown.bs.tab', function (e) {
			window.location.hash = e.target.hash;
		})
		
		// Clear search form
		$("#clearSearch").click(function(){
			$("#activitySearchForm")[0].reset();
		});
		
		// Highlight selected
		$(':checkbox').change(function(){
			var x = $(this).prop("checked");
			
			if(x == true){
				$(this).closest(".highlight").addClass("bg-warning");
				activity.saveStaffAssignment($(this).attr("staffId"),$("#assignment").val(),null,null);
			} else {
				$(this).closest(".highlight").removeClass("bg-warning");
				activity.removeStaffAssignment($(this).attr("staffId"),null,null,null);
			}
		});
		
		// Lock activity
		$("#lockActivity").click(function(){
			validate();
			
			if(isValid == 1){
				$("#lockActivtyModal").modal("show");
			}
		});
		
		$("#confirmLockActivity").click(function(){
			$(".overlay").show();
			
			validate();
			
			if(isValid == 1){
				x = saveActivity();
				
				if(x == 0){
					y = activity.lockActivity();
					if(y != 0){
						$("#lockActivtyModal").modal("hide");
						$(".overlay").hide();
					}
				} else {
					alertToast("danger","Unable to save changes before locking activity.",10);
					$(".overlay").hide();
				}	
			} else {
				$("#lockActivtyModal").modal("hide");
				$(".overlay").hide();
			}		
		});
		
		// Unlock activity
		$("#unlockActivity").click(function(){
			activity.unlockActivity();
		});
		
		// Save activity
		$("#saveActivity").click(function(){
			
			saveActivity();
		});
		
		// Delete activity
		$("#deleteActivity").click(function(){
			$("#deleteActivtyModal").modal("show");
		});
		
		$("#confirmDeleteActivity").click(function(){
			
			x = activity.deleteActivity();
			
			if(x == 0){
				location.replace("${pageContext.request.contextPath}/Activity/NonIncidents");
			}
		});
		
		// Set unsaved changes flag
		$("#activityDetail :input").change(function(){
			
			unsavedChanges = 1;
		});
		
		
		$(window).on("beforeunload", function(){
			
			if(unsavedChanges == 1){
				confirm();
				return "You have unsaved changes.";
			}
		});
		
		function saveActivity(){
			var x;
			
			var activityObj = {
				activityId: $("#activityId").val(),
				activityTypeId: $("#activityType").val(),
				activityDate: $("#activityDate").val() + " " + $("#activityTime").val(),
				comment: $("#comment").val(),
				pointHours: $("#pointHours").val()
			}
			
			x = activity.saveActivity(activityObj);
			
			if(x == 0){
				unsavedChanges = 0;
			}
			
			return x;
		}
		
		// Set required values
		function validate(){
			
			isValid = 1;
			
			$("#nonIncidentForm select,input").removeClass("is-invalid");
			
			var requiredFields = ["#activityType","#pointHours","#assignment"];
			
			isValid = activity.checkRequiredFields(requiredFields);
			
			if(isValid == 0){
				alertToast("danger","Required values missing.",1);	
			}
		}
		
		// Run staff activity report
		$("#runStaffActivityReport").click(function(){
			var startDate = $("#staffActivityReportStartDate").val();
			var startHour = activity.formatTime($("#staffActivityReportStartTime").val());
			var endDate = $("#staffActivityReportEndDate").val();
			var endHour = activity.formatTime($("#staffActivityReportEndTime").val());
			
			var isValid1 = 0;
			var isValid2 = 0;
			
			isValid1 = activity.checkRequiredFields(["#staffActivityReportStartDate","#staffActivityReportEndDate"]);
			isValid2 = activity.checkRequiredTimes(["#staffActivityReportStartTime","#staffActivityReportEndTime"]);
			
			if(isValid1 == 1 && isValid2 == 1){
				
				startDate = startDate + " " + startHour;
				endDate = endDate + " " + endHour;
				
				open("${pageContext.request.contextPath}/Activity/PrintStaffActivity?startDate=" + startDate + "&endDate=" + endDate);
			}
		});
	});
</script>