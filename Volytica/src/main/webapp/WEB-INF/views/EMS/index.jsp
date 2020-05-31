<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<%@ include file="../Template/header.html" %>
<%@ include file="../Template/leftnav.jsp" %>

	 <main role="main" class="col-lg-9 ml-sm-auto col-lg-10 px-4">
      <div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
        <h1 class="h2">EMS Operations</h1>
        <div class="btn-toolbar mb-2 mb-md-0">
          <div class="btn-group mr-2">
            <!-- <button type="button" class="btn btn-sm btn-outline-secondary">Share</button>
            <button type="button" class="btn btn-sm btn-outline-secondary">Export</button> -->
          </div>
          
        </div>
      </div>
      		<!-- 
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
			-->
			<div class="row">
				<div class="col-md-12">
					<ul class="nav nav-tabs">
					  <li class="nav-item">
					  	<a class="nav-link active" id="missing-tab" data-toggle="tab" href="#missingTab" role="tab" aria-controls="missing" aria-selected="true">Missing</a>
					  </li>
					  <li class="nav-item">
					    <a class="nav-link" id="incomplete-tab" data-toggle="tab" href="#incompleteTab" role="tab" aria-controls="incomplete" aria-selected="true">Incomplete</a>
					  </li>
					  <li class="nav-item">
					    <a class="nav-link" id="billed-tab" data-toggle="tab" href="#billedTab" role="tab" aria-controls="billed" aria-selected="true">Billed</a>
					  </li>
					  <li class="nav-item">
					  	<a class="nav-link" id="issues-tab" data-toggle="tab" href="#issuesTab" role="tab" aria-controls="isues" aria-selected="true">Issues</a>
					  </li>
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
												<th></th>
												<th>Inc. #</th>
												<th>Dispatch</th>
												<th>Location</th>
												<th>Outcome</th>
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
												<th></th>
												<th>Inc. #</th>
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
						<div class="tab-pane fade" id="billedTab" role="tabpanel" aria-labelledby="billed-tab">
							<div class="row">
								<div class="col-md-12">
									<br />
									<table class="table table-striped table-sm table-hover" id="billedBilling" width="100%">
										<thead>
											<tr>
												<th></th>
												<th>Inc. #</th>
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
						<div class="tab-pane fade" id="issuesTab" role="tabpanel" aria-labelledby="issues-tab">
							<br />
							<div class="row">
								<div class="col-md-12">
									<form:form id="issuesForm" name="issuesForm">
										<div class="form-row">
											<div class="form-group col-md-3">
												<label for="searchPcrExternalPcrId">Issue Type</label>
												<select id="issueType" class="form-control form-control-sm">
													<option value="Sent">No Billing Record</option>
													<option value="DateOfService">Date of Service Mismatch</option>
													<option value="Outcome">Outcome Mismatch</option>
													<option value="InvalidIncidentNumber">Invalid Incident Number</option>
												</select>
											</div>
										</div>
									</form:form>
								</div>
							</div>
							<div class="row">
								<div class="col-md-12">
									<br />
									<table class="table table-striped table-sm table-hover" id="issueTypeList" width="100%">
										<thead>
											<tr>
												<th></th>
												<th>Inc. #</th>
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
						<div class="tab-pane fade" id="pcrTab" role="tabpanel" aria-labelledby="pcr-tab">
							<br />
							<div class="row">
								<div class="col-md-12">
									<div id="donorSearch">
										<form:form id="pcrSearchForm" name="pcrSearchForm">
											<div class="form-row">
												<div class="form-group col-md-1">
													<label for="searchPcrExternalPcrId">PCR ID</label>
													<input type="text" id="searchPcrExternalPcrId" name="searchPcrExternalPcrId" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchPcrIncidentNumber">Inc. #</label>
													<input type="text" id="searchPcrIncidentNumber" name="searchPcrIncidentNumber" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchPcrStartDate">Start Date</label>
													<input type="text" id="searchPcrStartDate" name="searchPcrStartDate" readonly="readonly" class="form-control form-control-sm datepicker" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchPcrEndDate">End Date</label>
													<input type="text" id="searchPcrEndDate" name="searchPcrEndDate" readonly="readonly" class="form-control form-control-sm datepicker" />
												</div>
												<div class="form-group col-md-2">
													<label for="searchPcrFirstName">First Name</label>
													<input type="text" id="searchPcrFirstName" name="searchPcrFirstName" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-2">
													<label for="searchPcrLastName">Last Name</label>
													<input type="text" id="searchPcrLastName" name="searchPcrLastName" class="form-control form-control-sm" />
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
										</form:form>
									</div>
								</div>
							</div>
							<div class="row">
								<div class="col-md-12">
									<table class="table table-striped table-sm table-hover" id="pcrList" width="100%">
										<thead>
											<tr>
												<th></th>
												<th>Inc. #</th>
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
										<form:form id="claimsSearchForm" name="claimsSearchForm">
											<div class="form-row">
												<div class="form-group col-md-1">
													<label for="searchPcrId">PCR ID</label>
													<input type="text" id="searchClaimsPcrId" name="searchClaimsPcrId" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchPcrId">Inc. #</label>
													<input type="text" id="searchClaimsIncidentNumber" name="searchClaimsIncidentNumber" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchClaimsBillingCompanyId">Billing ID</label>
													<input type="text" id="searchClaimsBillingCompanyId" name="searchClaimsBillingCompanyId" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchIncidentDate">Start Date</label>
													<input type="text" id="searchClaimsStartDate" name="searchClaimsStartDate" readonly="readonly" class="form-control form-control-sm datepicker" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchIncidentDate">End Date</label>
													<input type="text" id="searchClaimsEndDate" name="searchClaimsEndDate" readonly="readonly" class="form-control form-control-sm datepicker" />
												</div>
												<div class="form-group col-md-2">
													<label for="searchClaimsFirstName">First Name</label>
													<input type="text" id="searchClaimsFirstName" name="searchClaimsFirstName" class="form-control form-control-sm" />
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
										</form:form>
									</div>
								</div>
							</div>
							<div class="row">
								<div class="col-md-12">
									<table class="table table-striped table-sm table-hover" id="claimsList" width="100%">
										<thead>
											<tr>
												<th></th>
												<th>Inc. #</th>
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
						<div class="tab-pane fade" id="interceptsTab" role="tabpanel" aria-labelledby="intercepts-tab">
							<br />
							<div class="row">
								<div class="col-md-12">
									<div id="interceptSearch">
										<form:form id="interceptSearchForm" name="interceptSearchForm">
											<div class="form-row">
												<div class="form-group col-md-1">
													<label for="searchInterceptPcrId">PCR ID</label>
													<input type="text" id="searchInterceptPcrId" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchInterceptEmsIncidentNumber">Inc. #</label>
													<input type="text" id="searchInterceptEmsIncidentNumber" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchInterceptId">Intercept ID</label>
													<input type="text" id="searchInterceptId" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchInterceptStartDate">Start Date</label>
													<input type="text" id="searchInterceptStartDate" readonly="readonly" class="form-control form-control-sm datepicker" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchInterceptEndDate">End Date</label>
													<input type="text" id="searchInterceptEndDate" readonly="readonly" class="form-control form-control-sm datepicker" />
												</div>
												<div class="form-group col-md-2">
													<label for="searchInterceptFirstName">First Name</label>
													<input type="text" id="searchInterceptFirstName" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-2">
													<label for="searchInterceptLastName">Last Name</label>
													<input type="text" id="searchInterceptLastName" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="clearInterceptSearch" style="color: #FFFFFF;">. </label>
													<button type="button" id="clearInterceptSearch" class="btn btn-sm btn-secondary btn-block">
														Clear
													</button>
												</div>
												<div class="form-group col-md-1">
													<label for="searchIntecepts" style="color: #FFFFFF;">. </label>
													<button type="button" id="searchIntercepts" class="btn btn-sm btn-success btn-block">Search</button>
												</div>
											</div>
										</form:form>
									</div>
								</div>
							</div>
							<div class="row">
								<div class="col-md-12">
									<table class="table table-striped table-sm table-hover" id="interceptList" width="100%">
										<thead>
											<tr>
												<th></th>
												<th>Inc. #</th>
												<th>PCR ID</th>
												<th>Intercept ID</th>
												<th>Date</th>
												<th>Patient</th>
												<th>Charge</th>
											</tr>
										</thead>
										<tbody>

										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
 
    </main>
  </div>
</div>

<%@ include file="../Template/footer.html" %>
<%@ include file="detailModal.jsp" %>

<script>
	$(document).ready(function(){
		
		// Search PCRs
		$("#searchPcr").click(function(){
			searchPcr();
		});
		
		$("#pcrSearchForm").keyup(function(){
			if(event.keyCode === 13){
				$("#searchPcr").click();
			}
		});
		
		// Search Claims
		$("#searchClaims").click(function(){
			searchClaims();
		});
		
		$("#claimsSearchForm").keyup(function(){
			if(event.keyCode === 13){
				$("#searchClaims").click();
			}
		});
		
		// Search Intercepts
		$("#searchIntercepts").click(function(){
			searchIntercept();
		});
		
		$("#interceptSearchForm").keyup(function(){
			if(event.keyCode === 13){
				$("#searchIntercepts").click();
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
		
		// Clear Claims search form
		$("#clearInterceptSearch").click(function(){
			$("#interceptSearchForm")[0].reset();
		});
		
		// Clear form modal on close
		$("#pcrBillingModal").on("hidden.bs.modal", function(){
				$(this).find("form")[0].reset();
			}	
		);
		
		// Date picker for search fields
		$(".datepicker").datepicker({
			format: 'mm/dd/yyyy',
			autoclose: true,
			todayHighlight: true
		});
		
		// Change issue list
		$("#issueType").change(function(){
			$("#issueTypeList").DataTable().ajax.reload();
		});
		
		//Populate list of missing PCRs
		$("#missingBilling").DataTable({
			ajax : {
				url: "EMS/GetPCRStatusList",
				dataSrc: "",
				data: {
					"status": "Missing"
				}
			},
			order : [ [ 1, "desc" ] ],
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			responsive : true,
			stateSave: true,
			columns: [ 
				{
					render: function(data,type,full){return "<a href='#' class='success' id='openEmsDetail' activityId='" + full["activityId"] + "' pcrId='" + full["pcrid"] + "' emsClaimsId='" + full["emsClaimsId"] + "' interceptId='" + full["interceptId"] + "'><i class='fas fa-external-link-alt'></i></a>"},
					orderable: false
				},
				{ data: "emsIncidentNumber" }, 
				{ data: "activityDate" }, 
				{ data : "incidentLocation"	},
				{ data: "outcome" }
			]
		});

		//Populate list of incomplete PCRs
		$("#incompleteBilling").DataTable({
			ajax : {
				url: "EMS/GetPCRStatusList",
				dataSrc: "",
				data: {
					"status": "Incomplete"
				}
			},
			order : [ [ 1, "desc" ] ],
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			stateSave: true,
			columns: [ 
				{
					render: function(data,type,full){return "<a href='#' class='success' id='openEmsDetail' activityId='" + full["activityId"] + "' pcrId='" + full["pcrid"] + "' emsClaimsId='" + full["emsClaimsId"] + "' interceptId='" + full["interceptId"] + "'><i class='fas fa-external-link-alt'></i></a>"},
					orderable: false
				},
				{ data: "emsIncidentNumber" }, 
				{ data: "externalSourceId" }, 
				{ data: "activityDate" }, 
				{ data : "incidentLocation" },
				{ data: "outcome" },
				{ data: "pcrStatus" }
			]
		});
		
		//Populate list of billed PCRs
		$("#billedBilling").DataTable({
			ajax : {
				url: "EMS/GetPCRStatusList",
				dataSrc: "",
				data: {
					"status": "Billed"
				}
			},
			order : [ [ 1, "desc" ] ],
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			responsive : true,
			stateSave: true,
			columns: [ 
				{
					render: function(data,type,full){return "<a href='#' class='success' id='openEmsDetail' activityId='" + full["activityId"] + "' pcrId='" + full["pcrid"] + "' emsClaimsId='" + full["emsClaimsId"] + "' interceptId='" + full["interceptId"] + "'><i class='fas fa-external-link-alt'></i></a>"},
					orderable: false
				},
				{ data: "emsIncidentNumber" }, 
				{ data: "externalSourceId" }, 
				{ data: "activityDate" }, 
				{ data: "incidentLocation" },
				{ data: "outcome" },
				{ data: "claimsStatus" }
			]
		});
		
		//Populate list of billing records with issues
		$("#issueTypeList").DataTable({
			ajax : {
				url : "EMS/GetPCRStatusList",
				dataSrc : "",
				data: function(d){
					d.status = $("#issueType").val();	
				}
		
			},
			order : [ [ 0, "desc" ] ],
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			responsive : true,
			columns : [ 
				{
					render: function(data,type,full){return "<a href='#' class='success' id='openEmsDetail' activityId='" + full["activityId"] + "' pcrId='" + full["pcrid"] + "' emsClaimsId='" + full["emsClaimsId"] + "' interceptId='" + full["interceptId"] + "'><i class='fas fa-external-link-alt'></i></a>"},
					orderable: false
				},
				{ data : "emsIncidentNumber" }, 
				{ data : "externalSourceId" }, 
				{ data : "activityDate" }, 
				{ data : "incidentLocation" }, 
				{ data : "outcome" }, 
				{ data : "pcrStatus" } 
			]
		});
		
		// Set search pcrId = -1 to initialize empty result table
		$("#searchPcrIncidentNumber, #searchClaimsPcrId, #searchInterceptPcrId").val("-1");
		
		// Initialize PCR list table
		$("#pcrList").DataTable({
			ajax: {
				url: 'EMS/GetPCRs',
				type: 'POST',
				async: true,
				data: function(d){
					d.externalSourceId = $("#searchPcrExternalPcrId").val();
					d.incidentNumber = $("#searchPcrIncidentNumber").val();
					d.startDate = $("#searchPcrStartDate").val();
					d.endDate = $("#searchPcrEndDate").val();
					d.firstName = $("#searchPcrFirstName").val();
					d.lastName = $("#searchPcrLastName").val();
				},
				dataSrc: ""
			},
			order: [[1,"asc"]],
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
	 		responsive: true,
			columns: [ {
					render: function(data,type,full){return "<a href='#' class='success' id='openEmsDetail' activityId='" + full["activityId"] + "' pcrId='" + full["pcrId"] + "' emsClaimsId='" + full["emsClaimsId"] + "' interceptId='" + full["interceptId"] + "'><i class='fas fa-external-link-alt'></i></a>"},
					orderable: false
				},
				{ data: "emsIncidentNumber"},
				{ data: "externalSourceId"},
	            { data: "externalSourceSystem"},
	            { data: "incidentDate"},
	            { data: "patientName"},
	            { data: "outcome"},
	            { data: "pcrStatus"}
	          ]
		});
		
		// Initialize claims list table
		$("#claimsList").DataTable({
			ajax: {
				url: 'EMS/GetClaims',
				type: 'POST',
				data: function(d){
						d.externalPcrId = $("#searchClaimsPcrId").val();
						d.emsIncidentNumber = $("#searchClaimsIncidentNumber").val();
						d.externalSourceId = $("#searchClaimsBillingCompanyId").val();
						d.startDate = $("#searchClaimsStartDate").val();
						d.endDate = $("#searchClaimsEndDate").val();
						d.firstName = $("#searchClaimsFirstName").val();
						d.lastName = $("#searchClaimsLastName").val();
				},
				dataSrc: ''
			},
			order: [[1,"asc"]],
	 		responsive: true,
	 		processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			async: true,
			columns: [{
					render: function(data,type,full){return "<a href='#' class='success' id='openEmsDetail' activityId='" + full["activityId"] + "' pcrId='" + full["pcrId"] + "' emsClaimsId='" + full["emsClaimsId"] + "' interceptId='" + full["interceptId"] + "'><i class='fas fa-external-link-alt'></i></a>"},
					orderable: false
				},
				{ data: "emsIncidentNumber", "orderable": true},
				{ data: "externalPcrId", "orderable": true},
	            { data: "externalSourceId", "orderable": true},
	            { data: "incidentDate", "orderable": true},
	            { data: "patientName", "orderable": true},
	            { data: "grossCharge", "orderable": true},
	            { data: "balance", "orderable": true},
	            { data: "billingLevel", "orderable": true}
	          ]
		});
		
		// Initialize intercept list table
		$("#interceptList").DataTable({
			ajax: {
				url: 'EMS/GetIntercepts',
				type: 'POST',
				async: true,
				data: function(d){
						d.pcrId = $("#searchInterceptPcrId").val();
						d.emsIncidentNumber = $("#searchInterceptEmsIncidentNumber").val();
						d.externalSourceId = $("#searchInterceptId").val();
						d.startDate = $("#searchInterceptStartDate").val();
						d.endDate = $("#searchInterceptEndDate").val();
						d.firstName = $("#searchInterceptFirstName").val();
						d.lastName = $("#searchInterceptLastName").val();
				},
				dataSrc: ''
			},
			order: [[1,"asc"]],
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
	 		responsive: true,
			columns: [
				{
					render: function(data,type,full){return "<a href='#' class='success' id='openEmsDetail' activityId='" + full["activityId"] + "' pcrId='" + full["pcrId"] + "' emsClaimsId='" + full["emsClaimsId"] + "' interceptId='" + full["interceptId"] + "'><i class='fas fa-external-link-alt'></i></a>"},
					orderable: false
				},
				{ data: "emsIncidentNumber"},
				{ data: "externalPcrId"},
	            { data: "externalSourceID"},
	            { data: "interceptDate"},
	            { data: "patientName"},
	            { data: "charge"}
	          ]
		});
		
		// Clear pcrId after search table initialization
		$("#searchPcrIncidentNumber, #searchClaimsPcrId, #searchInterceptPcrId").val("");
		
		// Reload pcr search
		function searchPcr(){
			$("#pcrList").DataTable().ajax.reload();
		}
		
		// Reload claims search
		function searchClaims(){
			$("#claimsList").DataTable().ajax.reload();
		}
		
		// Reload intercept search
		function searchIntercept(){
			$("#interceptList").DataTable().ajax.reload();
		}
		
	});
</script>