<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<%@ include file="../Template/header.html" %>
<%@ include file="../Template/leftnav.jsp" %>


<main role="main" class="col-md-10 ml-sm-auto col-lg-10 px-4">
<div
	class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
	<h4>Incident</h4>
	<div class="btn-toolbar mb-2 mb-md-0">
		<div class="">
			<button type="button" class="btn btn-success btn-sm">Save</button>
			<button type="button" class="btn btn-primary btn-sm">Lock</button>
			<button type="button" class="btn btn-secondary btn-sm">Unlock</button>
			<button type="button" class="btn btn-secondary btn-sm">Print</button>
			<button type="button" class="btn btn-danger btn-sm">Delete</button>
		</div>

	</div>
</div>

<div class="form-row">
	<div class="form-group col-lg-2 col-md-3">
		<label for="summaryActivityDate">Incident Type</label> 
		<select id="summaryActivityDate" class="form-control form-control-sm" >
			<option value=""></option>
			<c:forEach items="${incidentType}" var="type">
				<option value="${type.listValue}" ${fn.toUpperCase(type.listValue) == fn.toUpperCase(activityDetail.activityType) ? 'selected="selected"' : ''}>${type.listValue}</option>
			</c:forEach>
		</select>
	</div>
	<div class="form-group col-xl-1 col-lg-2 col-md-3 col-6">
		<label for="summaryActivityType]">Date</label> 
		<input type="text" id="activityDate" class="form-control form-control-sm" value="${activityDetail.activityDate}" />
	</div>
	<div class="form-group col-xl-1 col-lg-2 col-md-3 col-6">
		<label for="summaryEmsIncidentNumber">Time</label> <input type="text"
			id="summaryEmsIncidentNumber" class="form-control form-control-sm" />
	</div>
	<div class="form-group col-lg-2 col-md-3">
		<label for="summaryOutcome">Fire Inc. #</label> <input type="text"
			id="summaryOutcome" class="form-control form-control-sm" value="${activityDetail.fireIncidentNumber}" />
	</div>
	<div class="form-group col-lg-2 col-md-3">
		<label for="summaryOutcome">EMS Inc. #</label> <input type="text"
			id="summaryOutcome" class="form-control form-control-sm" value="${activityDetail.emsIncidentNumber}" />
	</div>
	<div class="form-group col-lg-6 col-md-9">
		<label for="summaryActivityDate">Location</label> <input type="text"
			id="summaryActivityDate" class="form-control form-control-sm" value="${activityDetail.incidentLocation}" />
	</div>
	<div class="form-group col-xl-2 col-md-3">
		<label for="summaryEmsIncidentNumber">City</label>
		<select id="summaryActivityDate" class="form-control form-control-sm" >
			<option value=""></option>
		</select>
	</div>
	<div class="w-100 d-none d-lg-block"></div>
	<div class="form-group col-xl-2 col-md-3">
		<label for="summaryActivityDate">Outcome</label>
		<select id="summaryActivityDate" class="form-control form-control-sm" >
			<option value=""></option>
		</select>
	</div>
	<div class="form-group col-xl-2  col-md-3">
		<label for="summaryActivityType]">Destination</label> 
		<select id="summaryActivityDate" class="form-control form-control-sm" >
			<option value=""></option>
		</select>
	</div>
	<div class="form-group col-xl-2  col-md-3">
		<label for="summaryActivityType]">ALS</label> 
		<select id="summaryActivityDate" class="form-control form-control-sm" >
			<option value=""></option>
		</select>
	</div>
	<div class="form-group col-xl-6 col-12">
		<label for="summaryActivityDate">Comment</label> <input type="text"
			id="summaryActivityDate" class="form-control form-control-sm" />
	</div>
</div>
<div class="row">
	<c:forEach items="${apparatus}" var="app">
		<div class="col-xl-2 col-lg-3 col-md-4">
			<h4>${app.assignmentName}</h4>
			<form:form id="apparatus${app.assignmentId}" apparatusId="${app.assignmentId}">
				<c:forEach items="${positions}" var="pos">
					<c:if test="${app.assignmentId eq pos.assignmentId}">
						<div class="form-group form-inline">
							<label for="position${pos.assignmentPositionId}" class="col-2 position-name" data-toggle="tooltip" data-placement="top" data-delay='{"show":"1000", "hide":"100"}' title="${pos.positionName}">${pos.positionAbbreviation}</label>
							<select id="position${pos.assignmentPositionId}" class="form-control form-control-sm col-10" >
								<option value=""></option>
								<option value="">erg</option>
							</select>
						</div>
					</c:if>
				</c:forEach>
			</form:form>
		</div>
	</c:forEach>
</div>
<div class="row">
	<div class="col-md-8">
		members reporting here...
	</div>
	<div class="col-md-4">
		incident roles here...
	</div>
</div>
<%@ include file="../Template/footer.html"%> 

<script>
	$(document).ready(function() {
		
		// Show full position name
		$('.position-name').tooltip('enable');
		
	});
</script>