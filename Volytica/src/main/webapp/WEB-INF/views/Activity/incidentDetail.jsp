<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>


<t:default>
	<jsp:attribute name="title">
		Incident
	</jsp:attribute>
	<jsp:attribute name="buttonGroup">
		<div class="">
			<button id="import" type="button" class="btn btn-info btn-sm" <c:if test="${activityDetail.locked == 1}">disabled</c:if>><i class="fas fa-sync-alt"></i> Import</button>
			<button id="detail" type="button" class="btn btn-dark btn-sm"><i class="fas fa-bars" aria-hidden="true"></i> Detail</button>
			<button id="saveActivity" type="button" class="btn btn-success btn-sm" <c:if test="${activityDetail.locked == 1}">disabled</c:if>><i class="far fa-save" aria-hidden="true"></i> Save</button>
			<c:if test="${activityDetail.locked == 0}"><button id="lockActivity"  type="button" class="btn btn-primary btn-sm"><span class="oi oi-lock-locked"></span> Lock</button></c:if>
			<c:if test="${activityDetail.locked == 1}"><button id="unlockActivity" type="button" class="btn btn-warning btn-sm"><span class="oi oi-lock-unlocked"></span> Unlock</button></c:if>
			<button id="printActivity" type="button" class="btn btn-secondary btn-sm"><span class="oi oi-print"></span> Print</button>
			<button id="deleteActivity" type="button" class="btn btn-danger btn-sm" <c:if test="${activityDetail.locked == 1}">disabled</c:if>><span class="oi oi-trash"></span> Delete</button>
		</div>
	</jsp:attribute>

	<jsp:attribute name="content">
		<form:form id="activityForm">
			<fieldset id="disable" <c:if test="${activityDetail.locked == 1}">disabled</c:if>>
				<div id="activityDetail" class="form-row">
					<div class="form-group col-lg-2 col-md-3">
						<label for="activityType">Incident Type</label> 
						<select id="activityType" class="form-control form-control-sm" >
							<option value=""></option>
							<c:forEach items="${incidentType}" var="type">
								<option value="${type.activityTypeId}" ${type.activityTypeId == activityDetail.activityTypeId ? 'selected="selected"' : ''} firerequired="${type.fireIncidentNumberRequired}" emsrequired="${type.emsIncidentNumberRequired}">${type.activityType}</option>
							</c:forEach>
						</select>
					</div>
					
					<div class="form-group col-xl-1 col-lg-2 col-md-3 col-6">
						<label for="activityDate">Date  <span class="badge badge-secondary changedate" data-toggle="tooltip" data-placement="right" data-delay='{"show":"500", "hide":"100"}' title="Date and time cannot be changed. Please create a new incident with the correct date and time.">?</span></label> 
						<input type="text" id="activityDate" class="form-control form-control-sm datepicker" value="${activityDetail.activityDate}" disabled />
					</div>
					<div class="form-group col-xl-1 col-lg-2 col-md-3 col-6">
						<label for="activityTime">Time</label> 
						<input type="text" id="activityTime" class="form-control form-control-sm" value="${activityDetail.activityTime}" disabled />
					</div>
					<div class="form-group col-lg-2 col-md-3">
						<label for="fireIncidentNumber">Fire Inc. #</label> 
						<input type="text" id="fireIncidentNumber" incNumType="fire" class="form-control form-control-sm" value="${activityDetail.fireIncidentNumber}" readonly />
					</div>
					<div class="form-group col-lg-2 col-md-3">
						<label for="emsIncidentNumber">EMS Inc. #</label> <input type="text"
							id="emsIncidentNumber" incNumType="ems" class="form-control form-control-sm" value="${activityDetail.emsIncidentNumber}" readonly />
					</div>
					<div class="form-group col-lg-6 col-md-9">
						<label for="incidentLocation">Location</label> <input type="text"
							id="incidentLocation" class="form-control form-control-sm" value="${activityDetail.incidentLocation}" />
					</div>
					<div class="form-group col-xl-2 col-md-3">
						<label for="city">City</label>
						<select id="city" class="form-control form-control-sm" >
							<option value=""></option>
							<c:forEach items="${city}" var="c">
								<option value="${c.listValue}" ${c.listValue == activityDetail.city ? 'selected="selected"' : ''}>${c.listValue}</option>
							</c:forEach>
						</select>
					</div>
					<div class="w-100 d-none d-lg-block"></div>
					<div class="form-group col-xl-2 col-md-3">
						<label for="outcome">EMS Outcome</label>
						<select id="outcome" class="form-control form-control-sm" >
							<option value=""></option>
							<c:forEach items="${emsOutcome}" var="e">
								<option value="${e.listValue}" ${e.listValue == activityDetail.outcome ? 'selected="selected"' : ''}>${e.listValue}</option>
							</c:forEach>
						</select>
					</div>
					<div class="form-group col-xl-2  col-md-3">
						<label for="destination">Destination</label> 
						<select id="destination" class="form-control form-control-sm" >
							<option value=""></option>
							<c:forEach items="${destination}" var="d">
								<option value="${d.listValue}" ${d.listValue == activityDetail.destination ? 'selected="selected"' : ''}>${d.listValue}</option>
							</c:forEach>
						</select>
					</div>
					<div class="form-group col-xl-2  col-md-3">
						<label for="als">ALS</label> 
						<select id="als" class="form-control form-control-sm" >
							<option value=""></option>
							<c:forEach items="${als}" var="a">
								<option value="${a.listValue}" ${a.listValue == activityDetail.als ? 'selected="selected"' : ''}>${a.listValue}</option>
							</c:forEach>
						</select>
					</div>
					<div class="form-group col-xl-6 col-12">
						<label for="comment">Comment</label> <input type="text"
							id="comment" class="form-control form-control-sm" value="${activityDetail.comment}" />
					</div>
				</div>
				<hr>
				<div id="vehicleAssignmentForm">
					<div class="row">
						<c:forEach items="${apparatus}" var="app">
							<c:if test="${app.isApparatus == 1}">
								<div class="col-xl-2 col-lg-3 col-md-4 col-sm-6">
									<h5>${app.assignmentName}</h5>
									<form:form id="apparatus${app.assignmentId}" apparatusId="${app.assignmentId}">
										<c:forEach items="${positions}" var="pos">
											<c:if test="${app.assignmentId == pos.assignmentId}">
												<div class="form-group form-inline">
													<label for="position${pos.assignmentPositionId}" class="col-2 position-name" data-toggle="tooltip" data-placement="top" data-delay='{"show":"1000", "hide":"100"}' title="${pos.positionName}" style="padding: 0px;">${pos.positionAbbreviation}</label>
													<select id="position${pos.assignmentPositionId}" staffid="${pos.staffId}" class="form-control form-control-sm col-10" >
														<option value=""></option>
														<c:forEach items="${staff}" var="s">
															<option value="${s.staffId}" <c:if test="${pos.staffId eq s.staffId}">selected</c:if>>${s.displayName}</option>
														</c:forEach> 
													</select>
												</div>
											</c:if>
										</c:forEach>
									</form:form>
								</div>
							</c:if>
						</c:forEach>
					</div>
				</div>
				<hr>
				<div class="row">
					<div class="col-md-8">
						<div class="form-row">
							<div class="form-group col-6 col-md-5 col-lg-4 col-xl-3">
								<label for=""><h5>Staff</h5></label> 
								<select id="nonVehicleStaff" class="form-control form-control-sm">
									<option></option>
									<c:forEach items="${staff}" var="s">
										<option value="${s.staffId}" <c:if test="${pos.staffId == s.staffId}">selected</c:if>>${s.displayName}</option>
									</c:forEach>
								</select>
							</div>
							<div class="form-group col-6 col-md-5 col-lg-4 col-xl-3">
								<label for=""><h5>Assignment</h5></label>
								<select id="nonVehicleAssignment" class="form-control form-control-sm">
									<c:forEach items="${assignments}" var="a">
										<option value="${a.assignmentId}">${a.assignmentName}</option>
									</c:forEach>
								</select>
							</div>
							<div class="form-group col-md-10 col-lg-2">
								<button id="addNonVehicleStaff" type="button" class="btn btn-success btn-sm btn-block" style="margin-top: 40px;">Add</button>
							</div>
							<div class="col-md-10">
								<table id="assignedStaff" class="table table-striped table-sm table-hover" syle="width: 100%">
									<thead>
										<tr>
											<th>Name</th>
											<th>Position</th>
											<th></th>
										</tr>
									</thead>
									<tbody>
									
									</tbody>
								</table>
							</div>
						</div>
					</div>
					<div id="roles" class="col-md-4">
						<div class="form-row">
							<div id="roles" class="form-group col-12 pb-3">
								<c:forEach items="${roles}" var="role">
									<label for="incidentRole${role.lookupListId}"><h5>${role.listValue}</h5></label> 
									<select id="incidentRole${role.lookupListId}" roleId="${role.lookupListId}" class="form-control form-control-sm mb-3 role-validate">
										<option></option>
										<c:forEach items="${staff}" var="s">
											<option value="${s.staffId}" <c:if test="${role.staffId == s.staffId}">selected</c:if>>${s.displayName}</option>
										</c:forEach>
									</select>
								</c:forEach>
							</div>
						</div>
					</div>
				</div>
			</fieldset>
			<input type="hidden" id="activityId" value="${activityDetail.activityId}">  
		</form:form>
		
		<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="importDetailModal">
			<div class="modal-dialog  modal-lg">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">Import Detail</h5>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						<div class="form-row">
							<div class="col text-left">
								${importDetail.messageText}
							</div>
						</div>
					</div>
					<div class="modal-footer">
						<button id="printImportDetail" type="button" class="btn btn-secondary btn-sm" >Print</button>
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
					</div>
				</div>
			</div>
		</div>
		
		<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="incidentNumberModal">
			<div class="modal-dialog  modal-sm">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">Incident Number</h5>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						<div class="form-row">
							<div class="form-group col-4">
								<label for="incidentNumberYear">YYYY</label> 
								<input type="text" id="incidentNumberYear" class="form-control form-control-sm" value="" maxlength="4" />
							</div>
							<div class="form-group col-8">
								<label for="incidentNumber">######</label> 
								<input type="text" id="incidentNumber" class="form-control form-control-sm" value="" maxlength="6" />
							</div>
						</div>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
						<button id="applyIncidentNumber" incNumType="" type="button" class="btn btn-success btn-sm">Apply</button>
					</div>
				</div>
			</div>
		</div>
		
		<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="alreadyAssignedModal">
			<div class="modal-dialog  modal-sm">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">Already Assigned</h5>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						<p id="alreadyAssignedMessage"></p>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
					</div>
				</div>
			</div>
		</div>
		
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
		
		// Submit search
		$("#incidentNumberModal").keyup(function(){
			if(event.keyCode === 13){
				$("#applyIncidentNumber").click();
			}
		});
		
		// Show full position name
		$('.position-name, .changedate').tooltip('enable');
		
		// Lock activity
		$("#lockActivity").click(function(){
			
			validate();
			
			if(isValid == 1){
				$("#lockActivtyModal").modal("show");
			}
		});
		
		$("#confirmLockActivity").click(function(){
			
			validate();
			
			if(isValid == 1){
				x = saveActivity();
				
				if(x == 0){
					y = activity.lockActivity();
					if(y != 0){
						$("#lockActivtyModal").modal("hide");
					}
				} else {
					alertToast("danger","Unable to save changes before locking activity.",10);
				}	
			} else {
				$("#lockActivtyModal").modal("hide");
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
				location.replace("${pageContext.request.contextPath}/Activity/Incidents");
			}
		});
		
		// Open incident number modal
		$("#fireIncidentNumber, #emsIncidentNumber").click(function(){
			
			var incYear = $(this).val().substring(0,4);
			var incNum = $(this).val().substring(5,11);
			var incNumType = $(this).attr("incNumType");
			
			$("#applyIncidentNumber").attr("incNumType",incNumType);
			
			$("#incidentNumberYear, #incidentNumber").removeClass("is-invalid");
			
			incNum = incNum.replace(/0/g," ").trimStart().replace(/\s/g,"0");
			
			$("#incidentNumberYear").val(incYear);
			$("#incidentNumber").val(incNum);
			
			$("#incidentNumberModal").modal("show");
		});
		
		// Apply formatted incident number to form field
		$("#applyIncidentNumber").click(function(){
			
			var incNum = $("#incidentNumberYear").val() + "-" + $("#incidentNumber").val().padStart(6,"0");
			var incNumType = $("#applyIncidentNumber").attr("incNumType");
			
			if(incNum.trim() != "-000000"){
				if(!incNum.match(/^[0-9]{4}-[0-9]{6}/)){
					$("#incidentNumberYear, #incidentNumber").addClass("is-invalid");

				} else {
					$("#" + incNumType + "IncidentNumber").val(incNum).change();
					$("#incidentNumberYear, #incidentNumber").removeClass("is-invalid");
					$("#incidentNumberModal").modal("hide");
				}
			} else {
				$("#" + incNumType + "IncidentNumber").val("").change();
				$("#incidentNumberYear, #incidentNumber").removeClass("is-invalid");
				$("#incidentNumberModal").modal("hide");
			}
		});
		
		// Load assigned staff
		$("#assignedStaff").dataTable({
			
			ajax : {
				url : "GetAssignedStaff",
				async: false,
				data: function(d){
					d.activityId = $("#activityId").val();
				},
                dataSrc: ""
 			},
 			searching: false,
 			lengthChange: false,
 			paging: false,
 			sort: false,
			order : [ [ 0, "asc" ] ],
			responsive : true,
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			columns : [ 
				{data : "displayName"},
				{data : "positionName"},
				{
					render: function(data,type,full){return "<button id='removeStaff' staffId='" + full["staffId"] + "' class='btn btn-danger btn-sm' type='button' style='font-size: 0.5rem'><span class='oi oi-trash'></span></button>"},
					orderable: false
				},
			]
		});
		
		// Assign staff to vehicle position
		$("#vehicleAssignmentForm select").change(function(){
			
			var prevStaffId = $(this).attr("staffid");
			var staffId = $(this).val();
			var assignmentPositionId = $(this).attr("id").replace("position","");
			
			staffId = activity.saveStaffAssignment(staffId, assignmentPositionId, prevStaffId, 0);
			
			$(this).attr("staffid",staffId);
			
			if(staffId == prevStaffId) {
				$(this).val(staffId);
			}
			
		});
		
		// Assign staff to non-vehicle assignment
		$("#addNonVehicleStaff").click(function(){
			
			var prevStaffId = 0;
			var staffId = $("#nonVehicleStaff").val();
			var assignmentPositionId = $("#nonVehicleAssignment").val();
			
			activity.saveStaffAssignment(staffId, assignmentPositionId, prevStaffId, 0);
			
			$("#assignedStaff").DataTable().ajax.reload();
		});
		
		// Remove staff from non-vehicle assignment
		$(document).on("click", "#removeStaff", function(){
			
			activity.removeStaffAssignment($(this).attr("staffid"));
			
			$("#assignedStaff").DataTable().ajax.reload();
		});
		
		// Assign staff to role
		$("#roles select").change(function(){
			
			staffId = $(this).val();
			roleId = $(this).attr("roleId");
			
			activity.assignStaffToRole(staffId, roleId);
		});
	
		function saveActivity(){
			
			var activityObj = {
				activityId: $("#activityId").val(),
				activityDate: $("#activityDate").val() + " " + $("#activityTime").val(),
				activityTypeId: $("#activityType").val(),
				fireIncidentNumber: $("#fireIncidentNumber").val(),
				emsIncidentNumber: $("#emsIncidentNumber").val(),
				incidentLocation: $("#incidentLocation").val(),
				city: $("#city").val(),
				outcome: $("#outcome").val(),
				destination: $("#destination").val(),
				als: $("#als").val(),
				comment: $("#comment").val()
			}
			
			x = activity.saveActivity(activityObj);
			
			if(x == 0){
				unsavedChanges = 0;
			}
			
			return x;
		}
	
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
		
		// Set required values
		function validate(){
			
			isValid = 1;
			
			$("#activityForm select,input").removeClass("is-invalid");
			
			var requiredFields = [];
			var fireRequired = $("#activityType option:selected").attr("firerequired");//, this).attr("firerequired");
			var emsRequired = $("#activityType option:selected").attr("emsrequired");
			
			if(fireRequired == 1 || $("#fireIncidentNumber").val() != ""){
				requiredFields.push("#fireIncidentNumber");
				
				 $(".role-validate").each(function(){
					 requiredFields.push("#incidentRole" + $(this).attr("roleid"));
				 });
			}
			
			if(emsRequired == 1 || $("#emsIncidentNumber").val() != ""){
				requiredFields.push("#emsIncidentNumber");
				requiredFields.push("#outcome");
				requiredFields.push("#destination");
				requiredFields.push("#als");
			}
		
			requiredFields.push("#city");
			requiredFields.push("#activityType");
			
			isValid = activity.checkRequiredFields(requiredFields);
			
			if(isValid == 0){
				alertToast("danger","Required values missing.",1);	
			}
		}
		
		// Show import detail modal
		$("#detail").click(function(){
			$("#importDetailModal").modal("show");
		});
		
		// Refresh data from import
		$("#import").click(function(){
			activity.getActivityImportDetail();
		});
		
		// Print incident detail
		$("#printActivity").click(function(){
			open("${pageContext.request.contextPath}/Activity/PrintIncidentDetail?activityId=" + $("#activityId").val()).print(); return false;
		});
		
		// Print import detail
		$("#printImportDetail").click(function(){
			open("${pageContext.request.contextPath}/Activity/PrintImportDetail?activityId=" + $("#activityId").val()).print(); return false;
		});
		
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
</script>);