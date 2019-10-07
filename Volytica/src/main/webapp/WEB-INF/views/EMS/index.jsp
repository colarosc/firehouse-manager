<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<%@ include file="../Template/header.html" %>
<%@ include file="../Template/leftnav.jsp" %>

	 <main role="main" class="col-md-9 ml-sm-auto col-lg-10 px-4">
      <div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
        <h1 class="h2">EMS Operations</h1>
        <div class="btn-toolbar mb-2 mb-md-0">
          <div class="btn-group mr-2">
            <!-- <button type="button" class="btn btn-sm btn-outline-secondary">Share</button>
            <button type="button" class="btn btn-sm btn-outline-secondary">Export</button> -->
          </div>
          
        </div>
      </div>
      		<div class="row">
				<div class="col-md-2">
					<div class="card text-white bg-warning mb-3" style="max-width: 18rem;">
						<div class="card-body">
							<h6 class="card-title">Outstanding Balance</h6>
							<p class="card-text">$65,654</p>
						</div>
					</div>
				</div>
				<div class="col-md-2">
					<div class="card text-white bg-success mb-3" style="max-width: 18rem;">
						<div class="card-body">
							<h6 class="card-title">Collected Last 30 Days</h6>
							<p class="card-text">$65,654</p>
						</div>
					</div>
				</div>
				<div class="col-md-2">
					<div class="card text-white bg-primary mb-3" style="max-width: 18rem;">
						<div class="card-body">
							<h6 class="card-title">Average Collection Time</h6>
							<p class="card-text">$65,654</p>
						</div>
					</div>
				</div>
				<div class="col-md-2">
					<div class="card text-white bg-primary mb-3" style="max-width: 18rem;">
						<div class="card-body">
							<h6 class="card-title">Collected YTD</h6>
							<p class="card-text">$65,654</p>
						</div>
					</div>
				</div>
				<div class="col-md-2">
					<div class="card text-white bg-secondary mb-3" style="max-width: 18rem;">
						<div class="card-body">
							<h6 class="card-title">Intercept Paid YTD</h6>
							<p class="card-text">$65,654</p>
						</div>
					</div>
				</div>
				<div class="col-md-2">
					<div class="card text-white bg-danger mb-3" style="max-width: 18rem;">
						<div class="card-body">
							<h6 class="card-title">Intercept Balance</h6>
							<p class="card-text">$65,654</p>
						</div>
					</div>
				</div>
			</div>
			<div class="row">
				<div class="col-md-12">
					<ul class="nav nav-tabs">
					  <li class="nav-item">
					  	<a class="nav-link active" id="missing-tab" data-toggle="tab" href="#missingTab" role="tab" aria-controls="missing" aria-selected="true">Missing <span class="badge badge-secondary">0</span></a>
					  </li>
					  <li class="nav-item">
					    <a class="nav-link" id="incomplete-tab" data-toggle="tab" href="#incompleteTab" role="tab" aria-controls="incomplete" aria-selected="true">Incomplete <span class="badge badge-secondary">0</span></a>
					  </li>
					  <li class="nav-item">
					    <a class="nav-link" id="billed-tab" data-toggle="tab" href="#billedTab" role="tab" aria-controls="billed" aria-selected="true">Billed <span class="badge badge-secondary">0</span></a>
					  </li>
					  <!-- 
					  <li class="nav-item">
					    <a class="nav-link" id="audit-tab" data-toggle="tab" href="#auditTab" role="tab" aria-controls="audit" aria-selected="true">Audit <span class="badge badge-secondary">0</span></a>
					  </li>
					  -->
					  <li class="nav-item">
					    <a class="nav-link" id="pcr-tab" data-toggle="tab" href="#pcrTab" role="tab" aria-controls="pcr" aria-selected="true">PCR</a>
					  </li>
					  <li class="nav-item">
					    <a class="nav-link" id="claims-tab" data-toggle="tab" href="#claimsTab" role="tab" aria-controls="claims" aria-selected="true">Claims</a>
					  </li>
					  <li class="nav-item">
					    <a class="nav-link" id="intercepts-tab" data-toggle="tab" href="#interceptsTab" role="tab" aria-controls="intercepts" aria-selected="true">Intercepts</a>
					  </li>
					</ul>
					
					<div class="tab-content" id="myTabContent">
						<div class="tab-pane fade show active" id="missingTab" role="tabpanel" aria-labelledby="missing-tab">
							<div class="row">
								<div class="col-md-12">
									<br />
									<table class="table table-striped table-sm table-hover" id="missingBilling" width="100%">
										<thead>
											<tr>
												<th>Inc. Number</th>
												<th>Dispatch</th>
												<th>Location</th>
												<th>Outcome</th>
												<th>Officer</th>
											</tr>
										</thead>
										<tbody>

										</tbody>
									</table>
								</div>
							</div>
						</div>
						<div class="tab-pane fade" id="incompleteTab" role="tabpanel" aria-labelledby="incomplete-tab">
							<div class="row">
								<div class="col-md-12">
									<br />
									<table class="table table-striped table-sm table-hover" id="incompleteBilling" width="100%">
										<thead>
											<tr>
												<th>Inc. Number</th>
												<th>PCR ID</th>
												<th>Dispatch</th>
												<th>Location</th>
												<th>Outcome</th>
												<th>Status</th>
												<th>Officer</th>
											</tr>
										</thead>
										<tbody>

										</tbody>
									</table>
								</div>
							</div>
						</div>
						<div class="tab-pane fade" id="billedTab" role="tabpanel" aria-labelledby="billed-tab">
							<div class="row">
								<div class="col-md-12">
									<br />
									<table class="table table-striped table-sm table-hover" id="billedBilling" width="100%">
										<thead>
											<tr>
												<th>Inc. Number</th>
												<th>PCR ID</th>
												<th>Dispatch</th>
												<th>Location</th>
												<th>Outcome</th>
												<th>Status</th>
											</tr>
										</thead>
										<tbody>

										</tbody>
									</table>
								</div>
							</div>
						</div>
						<!--  
						<div class="tab-pane fade" id="auditTab" role="tabpanel" aria-labelledby="audit-tab">
							<div class="row">
								<div class="col-md-12">
									<br />
									<table class="table table-striped table-sm table-hover" id="incompleteBilling">
										<thead>
											<tr>
												<th>Inc. Number</th>
												<th>PCR ID</th>
												<th>Dispatch</th>
												<th>Location</th>
												<th>Outcome</th>
												<th>Status</th>
												<th>Officer</th>
											</tr>
										</thead>
										<tbody>

										</tbody>
									</table>
								</div>
							</div>
						</div>
						-->
						<div class="tab-pane fade" id="pcrTab" role="tabpanel" aria-labelledby="pcr-tab">
							<br />
							<div class="row">
								<div class="col-md-12">
									<div id="donorSearch">
										<form id="pcrSearchForm" name="pcrSearchForm">
											<div class="form-row">
												<div class="form-group col-md-1">
													<label for="searchPcrId">PCR ID</label>
													<input type="text" id="searchPcrId" name="searchPcrId" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchPcrId">Inc. Number</label>
													<input type="text" id="searchIncidentNumber" name="searchIncidentNumber" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchIncidentDate">Start Date</label>
													<input type="text" id="searchPcrStartDate" name="searchPcrStartDate" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchIncidentDate">End Date</label>
													<input type="text" id="searchPcrEndDate" name="searchPcrEndDate" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-2">
													<label for="searchIncidentDate">First Name</label>
													<input type="text" id="searchFirstName" name="searchFirstName" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-2">
													<label for="searchIncidentDate">Last Name</label>
													<input type="text" id="searchLastName" name="searchLastName" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="clearPcrSearch" style="color: #FFFFFF;">. </label>
													<button type="button" id="clearPcrSearch" name="clearPcrSearch" class="btn btn-sm btn-secondary btn-block">
														Clear
													</button>
												</div>
												<div class="form-group col-md-1">
													<label for="searchPcr" style="color: #FFFFFF;">. </label>
													<button type="button" id="searchPcr" class="btn btn-sm btn-success btn-block">Search</button>
												</div>
											</div>
										</form>
									</div>
								</div>
							</div>
							<div class="row">
								<div class="col-md-12">
									<table class="table table-striped table-sm table-hover" id="pcrList" width="100%">
										<thead>
											<tr>
												<th>Inc. Number</th>
												<th>PCR ID</th>
												<th>Source</th>
												<th>Dispatch</th>
												<th>Patient</th>
												<th>Outcome</th>
												<th>Status</th>
											</tr>
										</thead>
										<tbody>

										</tbody>
									</table>
								</div>
							</div>
						</div>
						<div class="tab-pane fade" id="claimsTab" role="tabpanel" aria-labelledby="claims-tab">
							<br />
							<div class="row">
								<div class="col-md-12">
									<div id="claimsSearch">
										<form id="claimsSearchForm" name="claimsSearchForm">
											<div class="form-row">
												<div class="form-group col-md-1">
													<label for="searchPcrId">PCR ID</label>
													<input type="text" id="searchClaimsPcrId" name="searchClaimsPcrId" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchPcrId">Inc. Number</label>
													<input type="text" id="searchClaimsIncidentNumber" name="searchClaimsIncidentNumber" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchBillingId">Billing ID</label>
													<input type="text" id="searchBillingId" name="searchBillingId" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchIncidentDate">Start Date</label>
													<input type="text" id="searchClaimsStartDate" name="searchClaimsStartDate" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchIncidentDate">End Date</label>
													<input type="text" id="searchClaimsEndDate" name="searchClaimsEndDate" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-2">
													<label for="searchIncidentDate">First Name</label>
													<input type="text" id="searchClaimsFirst" name="searchClaimsFirstName" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-2">
													<label for="searchIncidentDate">Last Name</label>
													<input type="text" id="searchClaimsLastName" name="searchClaimsLastName" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="clearPcrSearch" style="color: #FFFFFF;">. </label>
													<button type="button" id="clearClaimsSearch" name="clearClaimsSearch" class="btn btn-sm btn-secondary btn-block">
														Clear
													</button>
												</div>
												<div class="form-group col-md-1">
													<label for="searchPcr" style="color: #FFFFFF;">. </label>
													<button type="button" id="searchClaims" class="btn btn-sm btn-success btn-block">Search</button>
												</div>
											</div>
										</form>
									</div>
								</div>
							</div>
							<div class="row">
								<div class="col-md-12">
									<table class="table table-striped table-sm table-hover" id="claimsList" width="100%">
										<thead>
											<tr>
												<th>Inc. Number</th>
												<th>PCR ID</th>
												<th>Billing ID</th>
												<th>Dispatch</th>
												<th>Patient</th>
												<th>Charge</th>
												<th>Balance</th>
												<th>Billing Level</th>
											</tr>
										</thead>
										<tbody>

										</tbody>
									</table>
								</div>
							</div>
						</div>
						<div class="tab-pane fade" id="interceptsTab" role="tabpanel" aria-labelledby="intercepts-tab">.gdsdsf</div>
					</div>
				</div>
			</div>
 
    </main>
  </div>
</div>

<%@ include file="../Template/footer.html" %>

<script>
	$(document).ready(function(){
		
		// Search PCRs
		$("#searchPcr").click(function(){
			searchPcr();
		});
		
		// Search Claims
		$("#searchClaims").click(function(){
			searchClaims();
		});
		
		$("#pcrSearchForm").keyup(function(){
			if(event.keyCode === 13){
				$("#searchPcr").click();
			}
		});
		
		// Clear PCR search form
		$("#clearPcrSearch").click(function(){
			$("#pcrSearchForm")[0].reset();
		});
		
		// Clear Claims search form
		$("#clearClaimsSearch").click(function(){
			$("#claimsSearchForm")[0].reset();
		});
		
		// Date picker for search fields
		$("#searchPcrStartDate, #searchPcrEndDate, #searchClaimsStartDate, #searchClaimsEndDate").datepicker({
			format: 'mm/dd/yyyy',
			autoclose: true
		});
		
		//Populate list of missing PCRs
		$("#missingBilling").dataTable({
			ajax : {
				url : "EMS/GetPCRStatusList/Missing",
				dataSrc : ""
			},
			order : [ [ 0, "desc" ] ],
			responsive : true,
			columns : [ {
				"data" : "emsIncidentNumber",
				"orderable" : false
			}, {
				"data" : "activityDate",
				"orderable" : false
			}, {
				"data" : "incidentLocation",
				"orderable" : false
			},{
				"data" : "outcome",
				"orderable" : false
			},{
				"data" : "officerIncharge",
				"orderable" : false
			}  ]
		});
		
		//Populate list of missing PCRs
		$("#incompleteBilling").dataTable({
			ajax : {
				url : "EMS/GetPCRStatusList/Incomplete",
				dataSrc : ""
			},
			order : [ [ 0, "desc" ] ],
			responsive : true,
			columns : [ {
				"data" : "emsIncidentNumber",
				"orderable" : false
			}, {
				"data" : "pcrid",
				"orderable" : false
			}, {
				"data" : "activityDate",
				"orderable" : false
			}, {
				"data" : "incidentLocation",
				"orderable" : false
			}, {
				"data" : "outcome",
				"orderable" : false
			}, {
				"data" : "pcrStatus",
				"orderable" : false
			}, {
				"data" : "officerIncharge",
				"orderable" : false
			}  ]
		});
		
		//Populate list of billed PCRs
		$("#billedBilling").dataTable({
			ajax : {
				url : "EMS/GetPCRStatusList/Billed",
				dataSrc : ""
			},
			order : [ [ 0, "desc" ] ],
			responsive : true,
			columns : [ {
				"data" : "emsIncidentNumber",
				"orderable" : false
			}, {
				"data" : "pcrid",
				"orderable" : false
			}, {
				"data" : "activityDate",
				"orderable" : false
			}, {
				"data" : "incidentLocation",
				"orderable" : false
			}, {
				"data" : "outcome",
				"orderable" : false
			}, {
				"data" : "pcrStatus",
				"orderable" : false
			} ]
		});
		
		// Set search pcrId = -1 to initialize empty result table
		$("#searchPcrId, #searchClaimsPcrId").val("-1");
		
		// Initialize PCR list table
		$("#pcrList").DataTable({
			"ajax": {
				"url": 'EMS/GetPCRs',
				"type": 'POST',
				"async": true,
				"data": function(d){
					d.pcrId = $("#searchPcrId").val();
					d.incidentNumber = $("#searchPcrInidientNumber").val();
					d.startDate = $("#searchPcrStartDate").val();
					d.endDate = $("#searchPcrEndDate").val();
					d.firstName = $("#searchPcrFirstName").val();
					d.lastName = $("#searchPcrLastName").val();
				},
				"dataSrc": ''
			},
			"order": [[0,"asc"]],
	 		"responsive": true,
	 		"createdRow": function (row, data, index) {
	        	$(row).attr('donorDetail',data.pcrId);
				$(row).css('cursor','pointer');
	       	},
			"columns": [
				{ "data": "incidentNumber", "orderable": true},
				{ "data": "pcrId", "orderable": true},
	            { "data": "sourceSystem", "sourceSystem": true},
	            { "data": "incidentDate", "orderable": true},
	            { "data": "patientName", "orderable": true},
	            { "data": "outcome", "orderable": true},
	            { "data": "pcrStatus", "orderable": true}
	          ]
		});
		
		// Initialize claims list table
		$("#claimsList").DataTable({
			"ajax": {
				"url": 'EMS/GetClaims',
				"type": 'POST',
				"async": true,
				"data": function(d){
						d.pcrId = $("#searchClaimsPcrId").val();
						d.incidentNumber = $("#searchClaimsInidientNumber").val();
						d.startDate = $("#searchClaimsBillingCompanyId").val();
						d.startDate = $("#searchClaimsStartDate").val();
						d.endDate = $("#searchClaimsEndDate").val();
						d.firstName = $("#searchClaimsFirstName").val();
						d.lastName = $("#searchClaimsLastName").val();
				},
				"dataSrc": ''
			},
			"order": [[0,"asc"]],
	 		"responsive": true,
	 		"createdRow": function (row, data, index) {
	        	$(row).attr('donorDetail',data.pcrId);
				$(row).css('cursor','pointer');
	       	},
			"columns": [
				{ "data": "emsIncidentNumber", "orderable": true},
				{ "data": "pcrId", "orderable": true},
	            { "data": "billingCompanyId", "orderable": true},
	            { "data": "incidentDate", "orderable": true},
	            { "data": "sourceSystem", "orderable": true},
	            { "data": "grossCharge", "orderable": true},
	            { "data": "balance", "orderable": true},
	            { "data": "unit", "orderable": true}
	          ]
		});
		
		// Clear pcrId after search table initialization
		$("#searchPcrId, #searchClaimsPcrId").val("");
		
		// Reload pcr search
		function searchPcr(){
			$("#pcrList").DataTable().ajax.reload();
		}
		
		// Reload claims search
		function searchClaims(){
			$("#claimsList").DataTable().ajax.reload();
		}
	});
</script>