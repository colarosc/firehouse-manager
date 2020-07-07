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
			<button type="button" class="btn btn-success btn-sm" <c:if test="${activityDetail.locked == 1}">disabled</c:if>>Save</button>
			<button type="button" class="btn btn-primary btn-sm" <c:if test="${activityDetail.locked == 1}">disabled</c:if>>Lock</button>
			<button type="button" class="btn btn-warning btn-sm" <c:if test="${activityDetail.locked == 0}">disabled</c:if>>Unlock</button>
			<button type="button" class="btn btn-secondary btn-sm">Print</button>
			<button type="button" class="btn btn-danger btn-sm" <c:if test="${activityDetail.locked == 1}">disabled</c:if>>Delete</button>
		</div>
	</jsp:attribute>

	<jsp:attribute name="content">
		<form:form id="activityForm">
			<fieldset id="disable" <c:if test="${activityDetail.locked == 1}">disabled</c:if>>
				<div class="form-row">
					<div class="form-group col-lg-2 col-md-3">
						<label for="activityType">Incident Type</label> 
						<select id="activityType" class="form-control form-control-sm" >
							<option value=""></option>
							<c:forEach items="${incidentType}" var="type">
								<option value="${type.activityTypeId}" ${type.activityTypeId == activityDetail.activityTypeId ? 'selected="selected"' : ''}>${type.activityType}</option>
							</c:forEach>
						</select>
					</div>
					<div class="form-group col-xl-1 col-lg-2 col-md-3 col-6">
						<label for="activityDate">Date</label> 
						<input type="text" id="activityDate" class="form-control form-control-sm datepicker" value="${activityDetail.activityDate}" />
					</div>
					<div class="form-group col-xl-1 col-lg-2 col-md-3 col-6">
						<label for="activityTime">Time</label> <input type="text"
							id="activityTime" class="form-control form-control-sm" value="${activityDetail.activityTime}" />
					</div>
					<div class="form-group col-lg-2 col-md-3">
						<label for="fireIncidentNumber">Fire Inc. #</label> <input type="text"
							id="fireIncidentNumber" class="form-control form-control-sm" value="${activityDetail.fireIncidentNumber}" />
					</div>
					<div class="form-group col-lg-2 col-md-3">
						<label for="emsIncidentNumber">EMS Inc. #</label> <input type="text"
							id="emsIncidentNumber" class="form-control form-control-sm" value="${activityDetail.emsIncidentNumber}" />
					</div>
					<div class="form-group col-lg-6 col-md-9">
						<label for="incidentLocation">Location</label> <input type="text"
							id="incidentLocation" class="form-control form-control-sm" value="${activityDetail.incidentLocation}" />
					</div>
					<div class="form-group col-xl-2 col-md-3">
						<label for="city">City</label>
						<select id="city" class="form-control form-control-sm" >
							<option value="">${activityDetail.city}</option>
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
												<select id="position${pos.assignmentPositionId}" class="form-control form-control-sm col-10" >
													<option value="">${pos.staffId}</option>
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
				<hr>
				<div class="row">
					<div class="col-md-8">
						<div class="form-row">
							<div class="form-group col-6 col-md-5 col-lg-4 col-xl-3">
								<label for=""><h5>Staff</h5></label> 
								<select id="" class="form-control form-control-sm">
									<option></option>
									<c:forEach items="${staff}" var="s">
										<option value="${s.staffId}" <c:if test="${pos.staffId == s.staffId}">selected</c:if>>${s.displayName}</option>
									</c:forEach>
								</select>
							</div>
							<div class="form-group col-6 col-md-5 col-lg-4 col-xl-3">
								<label for=""><h5>Assignment</h5></label>
								<select id="" class="form-control form-control-sm">
									<c:forEach items="${apparatus}" var="app">
										<c:if test="${app.isApparatus == 0}">
											<option value="${app.assignmentName}">${app.assignmentName}</option>
										</c:if>
									</c:forEach>
								</select>
							</div>
							<div class="form-group col-md-10 col-lg-2">
								<button type="button" class="btn btn-success btn-sm btn-block" style="margin-top: 40px;">Add</button>
							</div>
							<div class="col-10 col-xl-8">
								<table id="assignedStaff" class="table table-striped table-sm table-hover">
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
					<div class="col-md-4">
						<div class="form-row">
							<div class="form-group col-12 pb-3">
								<c:forEach items="${roles}" var="role">
									<label for="incidentRole${role.lookupListId}"><h5>${role.listValue}</h5></label> 
									<select id="incidentRole${role.lookupListId}" roleId="${role.lookupListId}" class="form-control form-control-sm mb-3">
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
	</jsp:attribute>
	
</t:default>

<script>
	$(document).ready(function() {
		
		// Enable date picker
		$(".datepicker").datepicker({
			format: 'mm/dd/yyyy',
			autoclose: true,
			todayHighlight: true
		});
		
		// Show full position name
		$('.position-name').tooltip('enable');
		
		// Load assigned staff
		$("#assignedStaff").dataTable({
			ajax : {
				url : "GetAssignedStaff",
				async: true,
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
					render: function(data,type,full){return "<button type='button'><span class='text-danger'><b>X</b><span></button>"},
					orderable: false
				},
			]
		});
		
	});
</script>