<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>


<t:default>
	<jsp:attribute name="title">
		Incidents
	</jsp:attribute>

	<jsp:attribute name="content">
		<div class="row">
			<div class="col-12">
				<ul class="nav nav-tabs">
				  <li class="nav-item">
				  	<a class="nav-link active" id="open-tab" data-toggle="tab" href="#openTab" role="tab" aria-controls="openTab" aria-selected="true">Open</a>
				  </li>
				  <li class="nav-item">
				    <a class="nav-link" id="closed-tab" data-toggle="tab" href="#closedTab" role="tab" aria-controls="closedTab" aria-selected="false">Closed</a>
				  </li>
				</ul>
				
				<div class="tab-content" id="incidentTabContent">
					<div class="tab-pane fade show active" id="openTab" role="tabpanel" aria-labelledby="open-tab">
						<br />
						<table id="openActivities" class="table table-striped table-sm" style="width: 100%">
							<thead>
								<tr>
									<th></th>
									<th>Type</th>
									<th>Date</th>
									<th>Location</th>
									<th>City</th>
									<th>Fire Inc. #</th>
									<th>EMS Inc. #</th>
								</tr>
							</thead>
							<tbody>
							
							</tbody>
						</table>
					</div>
					<div class="tab-pane fade show" id="closedTab" role="tabpanel" aria-labelledby="closed-tab">
						<br />
						<div class="row">
							<div class="col-md-12">
								<form:form id="activitySearchForm">
									<div class="form-row">
										<div class="form-group col-md-3 col-xl-2">
											<label for="activityTpye">Incident Type</label>
											<select id="activityType" class="form-control form-control-sm" >
												<option value=""></option>
												<!-- <option value="-1" selected></option> -->
												<c:forEach items="${incidentType}" var="type">
													<option value="${type.lookupListId}">${type.listValue}</option>
												</c:forEach>
											</select>
										</div>
										<div class="form-group col-md-3 col-xl-2">
											<label for="startDate">Start Date</label>
											<input type="text" id="startDate" class="form-control form-control-sm datepicker" />
										</div>
										<div class="form-group col-md-3 col-xl-2">
											<label for="endDate">End Date</label>
											<input type="text" id="endDate" class="form-control form-control-sm datepicker" />
										</div>
										<div class="form-group col-md-2 col-xl-1">
											<label for="clearSearch" style="color: #FFFFFF;">. </label>
											<button type="button" id="clearSearch" name="clearSearch" class="btn btn-sm btn-secondary btn-block">
												Clear
											</button>
										</div>
										<div class="form-group col-md-2 col-xl-1">
											<label for="searchActivity" style="color: #FFFFFF;">. </label>
											<button type="button" id="searchActivity" class="btn btn-sm btn-success btn-block">Search</button>
										</div>
									</div>
								</form:form>
							</div>
						</div>
						
						<table id="closedActivities" class="table table-striped table-sm" style="width: 100%">
							<thead>
								<tr>
									<th></th>
									<th>Type</th>
									<th>Date</th>
									<th>Location</th>
									<th>City</th>
									<th>Fire Inc. #</th>
									<th>EMS Inc. #</th>
								</tr>
							</thead>
							<tbody>
							
							</tbody>
						</table>
					</div>
				</div>
				
			</div>
		</div>
	
		<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="newIncidentModal">
			<div class="modal-dialog">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">New Incident</h5>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						<form:form id="newIncidentForm">
							<div class="form-row">
								<div class="form-group col-md-4">
									<label for="newActivityTpye">Incident Type</label>
									<select id="newActivityType" class="form-control form-control-sm" >
										<option value=""></option>
										<c:forEach items="${incidentType}" var="type">
											<option value="${type.listValue}">${type.listValue}</option>
										</c:forEach>
									</select>
								</div>
								<div class="form-group col-6 col-md-4">
									<label for="newActivityDate">Incident Date</label>
									<input type="text" id="newActivityDate" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-6 col-md-4">
									<label for="newActivityTime">Incident Time</label>
									<input type="text" id="newActivityTime" class="form-control form-control-sm" />
								</div>
							</div>
						</form:form>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
						<button id="saveNewIncident" type="button" class="btn btn-success btn-sm">Save</button>
					</div>
				</div>
			</div>
		</div>
	</jsp:attribute>
</t:default>

<script>
	$(document).ready(function() {
		
		// Set tab on page load
		var url = document.location.toString();
		if (url.match('#')) {
			$('.nav-tabs a[href="#' + url.split('#')[1] + '"]').tab('show');
		} 	
				
		$('.nav-tabs a').on('shown.bs.tab', function (e) {
			window.location.hash = e.target.hash;
		})
		
		// Clear search form
		$("#clearSearch").click(function(){
			$("#activitySearchForm")[0].reset();
		});
		
		// Enable date picker
		$(".datepicker").datepicker({
			format: 'mm/dd/yyyy',
			autoclose: true,
			todayHighlight: true
		});
		
		// Submit search
		$("#activitySearchForm").keyup(function(){
			if(event.keyCode === 13){
				$("#searchActivity").click();
			}
		});
		
		// Open new incident modal
		$("#addNewIncident").click(function(){
			$("#newIncidentModal").modal("show");
		});
		
		// Load open incident table
		$("#openActivities").dataTable({
			ajax : {
				url : "Activity/GetOpenActivities",
				dataSrc : ""
			},
			order : [ [ 2, "desc" ] ],
			responsive : true,
			stateSave: true,
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			columns : [ 
				{
					render: function(data,type,full){return "<a href='Activity/IncidentDetail?activityId=" + full["activityId"] + "'><i class='fas fa-external-link-alt'></i></a>"},
					orderable: false
				},
				{data : "activityType"}, 
				{data : "activityDate"}, 
				{data : "incidentLocation"},
				{data : "city"},
				{data : "fireIncidentNumber"},
				{data : "emsIncidentNumber"}
			]
		});
		
		// Remove -1 option from select list after table initialization
		$("#activityType option[value='-1'][selected='selected']").add();
		
		// Load closed incident table
		$("#closedActivities").dataTable({
			ajax : {
				url : "Activity/GetClosedActivities",
				async: true,
				data: function(d){
					d.activityType = $("#activityType").val();
					d.startDate = $("#startDate").val();
					d.endDate = $("#endDate").val() + " 23:59:59";
				},
                dataSrc: ""
 			},
			order : [ [ 2, "desc" ] ],
			responsive : true,
			stateSave: true,
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			columns : [ 
				{
					render: function(data,type,full){return "<a href='Activity/IncidentDetail?activityId=" + full["activityId"] + "'><i class='fas fa-external-link-alt'></i></a>"},
					orderable: false
				},
				{data: "activityType"}, 
				{data: "activityDate", type: "date"}, 
				{data: "incidentLocation"},
				{data: "city"},
				{data: "fireIncidentNumber"},
				{data: "emsIncidentNumber"}
			],
			columnDefs: [
				{ type: 'date', 'targets': [2] }
			]
		});
		
		// Remove -1 option from select list after table initialization
		//$("#activityType option[value='-1']").remove();
		
		$("#searchActivity").click(function(){
			$("#closedActivities").DataTable().ajax.reload();
		});
	});
</script>