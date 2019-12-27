<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ include file="../Template/header.html" %>
<%@ include file="../Template/leftnav.jsp" %>


<main role="main" class="col-md-9 ml-sm-auto col-lg-10 px-4">
<div
	class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
	<h1 class="h2">Incidents</h1>
	<div class="btn-toolbar mb-2 mb-md-0">
		<div class="btn-group mr-2">

		</div>

	</div>
</div>

<div class="row">
	<div class="col-12">
		<ul class="nav nav-tabs">
		  <li class="nav-item">
		  	<a class="nav-link active" id="open-tab" data-toggle="tab" href="#openTab" role="tab" aria-controls="open" aria-selected="true">Open</a>
		  </li>
		  <li class="nav-item">
		    <a class="nav-link" id="closed-tab" data-toggle="tab" href="#closedTab" role="tab" aria-controls="closed" aria-selected="true">Closed</a>
		  </li>
		</ul>
		
		<div class="tab-content" id="myTabContent">
			<div class="tab-pane fade show active" id="openTab" role="tabpanel" aria-labelledby="open-tab">
				<br />
				<table id="openActivities" class="table table-striped table-sm">
					<thead>
						<tr>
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
						<div id="donorSearch">
							<form:form id="activitySearchForm">
								<div class="form-row">
									<div class="form-group col-md-1">
										<label for="searchStartDate">Start Date</label>
										<input type="text" id="searchStartDate" class="form-control form-control-sm" />
									</div>
									<div class="form-group col-md-1">
										<label for="searchPcrEndDate">End Date</label>
										<input type="text" id="searchEndDate" class="form-control form-control-sm" />
									</div>
									<div class="form-group col-md-1">
										<label for="clearPcrSearch" style="color: #FFFFFF;">. </label>
										<button type="button" id="clearSearch" name="clearSearch" class="btn btn-sm btn-secondary btn-block">
											Clear
										</button>
									</div>
									<div class="form-group col-md-1">
										<label for="searchPcr" style="color: #FFFFFF;">. </label>
										<button type="button" id="searchActivity" class="btn btn-sm btn-success btn-block">Search</button>
									</div>
								</div>
							</form:form>
						</div>
					</div>
				</div>
				
				<table id="closedActivities" class="table table-striped table-sm">
					<thead>
						<tr>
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

<%@ include file="../Template/footer.html"%> 

<script>
	$(document).ready(function() {
		
		$("#searchStartDate, #searchEndDate").datepicker();
		
		$("#openActivities").dataTable({
			ajax : {
				url : "Activity/GetOpenActivities",
				dataSrc : ""
			},
			order : [ [ 0, "desc" ] ],
			responsive : true,
			columns : [ 
				{data : "activityType"}, 
				{data : "activityDate"}, 
				{data : "incidentLocation"},
				{data : "city"},
				{data : "fireIncidentNumber"},
				{data : "emsIncidentNumber"}
			]
		});
	});
</script>