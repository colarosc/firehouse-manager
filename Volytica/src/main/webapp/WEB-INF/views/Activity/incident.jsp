<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>


<t:default>
	<jsp:attribute name="title">
		Incidents
	</jsp:attribute>
	
	<jsp:attribute name="buttonGroup">
		<div class="">
			<button id="addNewIncident" type="button" class="btn btn-success btn-sm"><span class="oi oi-plus"></span> New</button>
		</div>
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
								<div class="form-group col-6">
									<label for="newActivityDate">Incident Date</label>
									<div class="input-group input-group-sm">
										<div class="input-group-prepend">
											<span class="input-group-text" id="inputGroupPrepend2"><span class="oi oi-calendar"></span></span>
										</div>
										<input type="text" id="newActivityDate" class="form-control form-control-sm datepicker" placeholder="MM/DD/YYYY" readonly/>
									</div>
								</div>
								<div class="form-group col-6">
									<label for="newActivityTime">Incident Time</label>
									<div class="input-group input-group-sm">
										<div class="input-group-prepend">
											<span class="input-group-text" id="inputGroupPrepend"><span class="oi oi-clock"></span></span>
										</div>
										<input type="text" id="newActivityTime" class="form-control form-control-sm" placeholder="HHMM or HHMMSS"/>
									</div>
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
				url : "${pageContext.request.contextPath}/Activity/GetOpenActivities",
				data: function(d){
					d.isIncident = 1	
				},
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
					render: function(data,type,full){return "<a href='${pageContext.request.contextPath}/Activity/IncidentDetail?activityId=" + full["activityId"] + "'><i class='fas fa-external-link-alt'></i></a>"},
					orderable: false,
					respoonsivePriority: 1
				},
				{data : "activityType", responsivePriority: 1}, 
				{data : "activityDate", responsivePriority: 2}, 
				{data : "incidentLocation", responsivePriority: 3},
				{data : "city", responsivePriority: 4},
				{data : "fireIncidentNumber", responsivePriority: 5},
				{data : "emsIncidentNumber", responsivePriority: 6}
			]
		});
		
		// Load closed incident table
		$("#closedActivities").dataTable({
			ajax : {
				url : "${pageContext.request.contextPath}/Activity/GetClosedActivities",
				async: true,
				data: function(d){
					d.startDate = $("#startDate").val();
					d.endDate = $("#endDate").val();
					d.isIncident = 1;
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
					render: function(data,type,full){return "<a href='${pageContext.request.contextPath}/Activity/IncidentDetail?activityId=" + full["activityId"] + "'><i class='fas fa-external-link-alt'></i></a>"},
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
		
		
		$("#searchActivity").click(function(){
			$("#closedActivities").DataTable().ajax.reload();
		});
		
		$("#saveNewIncident").click(function(){
			var isValid = 1;
			var activityDate = $("#newActivityDate").val().trim();
			var activityTime = $("#newActivityTime").val().trim();
			
			if(activityDate == ''){
				isValid = 0;
				$("#newActivityDate").addClass("is-invalid");
			} else {
				$("#newActivityDate").removeClass("is-invalid");
			}
			
			if(activityTime == ''){
				isValid = 0;
				$("#newActivityTime").addClass("is-invalid");
			} else {
				$("#newActivityTime").removeClass("is-invalid");
			}
			
			addNewIncident(activityDate + ' ' + activityTime);
		});
		
		function addNewIncident(activityDateTime){
			$.ajax({
				url: "${pageContext.request.contextPath}/Activity/CreateNewActivity",
				method: "POST",
				data: {
					activityDate: activityDateTime
				},
				success: function(data){
					if(data.returnCode == 0){
						location.reload();
					} else {
						alert(data.returnMessage);	
					}
				},
				error: function(data){
					alert("Error creating new incident.");
				}
			});
		}
	});
</script>