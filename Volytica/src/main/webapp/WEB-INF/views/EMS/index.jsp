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
					  	<a class="nav-link active" id="missing-tab" data-toggle="tab" href="#missingTab" role="tab" aria-controls="missing" aria-selected="true">Missing <span class="badge badge-secondary">0</span></a>
					  </li>
					  <li class="nav-item">
					    <a class="nav-link" id="incomplete-tab" data-toggle="tab" href="#incompleteTab" role="tab" aria-controls="incomplete" aria-selected="true">Incomplete <span class="badge badge-secondary">0</span></a>
					  </li>
					  <li class="nav-item">
					    <a class="nav-link" id="billed-tab" data-toggle="tab" href="#billedTab" role="tab" aria-controls="billed" aria-selected="true">Billed <span class="badge badge-secondary">0</span></a>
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
												<th>Inc. #</th>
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
												<th>Inc. #</th>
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
										<form id="pcrSearchForm" name="pcrSearchForm">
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
													<input type="text" id="searchPcrStartDate" name="searchPcrStartDate" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchPcrEndDate">End Date</label>
													<input type="text" id="searchPcrEndDate" name="searchPcrEndDate" class="form-control form-control-sm" />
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
										</form>
									</div>
								</div>
							</div>
							<div class="row">
								<div class="col-md-12">
									<table class="table table-striped table-sm table-hover" id="pcrList" width="100%">
										<thead>
											<tr>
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
										<form id="claimsSearchForm" name="claimsSearchForm">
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
										<form id="interceptSearchForm" name="interceptSearchForm">
											<div class="form-row">
												<div class="form-group col-md-1">
													<label for="searchInterceptPcrId">PCR ID</label>
													<input type="text" id="searchInterceptPcrId" name="searchInterceptPcrId" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchInterceptEmsIncidentNumber">Inc. #</label>
													<input type="text" id="searchInterceptEmsIncidentNumber" name="searchClaimsIncidentNumber" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchInterceptId">Billing ID</label>
													<input type="text" id="searchInterceptId" name="searchBillingId" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchInterceptStartDate">Start Date</label>
													<input type="text" id="searchInterceptStartDate" name="searchClaimsStartDate" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="searchInterceptEndDate">End Date</label>
													<input type="text" id="searchInterceptEndDate" name="searchClaimsEndDate" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-2">
													<label for="searchInterceptFirstName">First Name</label>
													<input type="text" id="searchInterceptFirstName" name="searchClaimsFirstName" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-2">
													<label for="searchInterceptLastName">Last Name</label>
													<input type="text" id="searchInterceptLastName" name="searchClaimsLastName" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-md-1">
													<label for="clearInterceptSearch" style="color: #FFFFFF;">. </label>
													<button type="button" id="clearInterceptSearch" name="clearInterceptSearch" class="btn btn-sm btn-secondary btn-block">
														Clear
													</button>
												</div>
												<div class="form-group col-md-1">
													<label for="searchIntecepts" style="color: #FFFFFF;">. </label>
													<button type="button" id="searchIntercepts" class="btn btn-sm btn-success btn-block">Search</button>
												</div>
											</div>
										</form>
									</div>
								</div>
							</div>
							<div class="row">
								<div class="col-md-12">
									<table class="table table-striped table-sm table-hover" id="interceptList" width="100%">
										<thead>
											<tr>
												<th>Inc. #</th>
												<th>PCR ID</th>
												<th>Intercept ID</th>
												<th>Dispatch</th>
												<th>Patient</th>
												<th>Charge</th>
												<th>Status</th>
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
		$("#searchPcrStartDate, #searchPcrEndDate, #searchClaimsStartDate, #searchClaimsEndDate, #searchInterceptStartDate, #searchInterceptEndDate").datepicker({
			format: 'mm/dd/yyyy',
			autoclose: true
		});
		
		// Load detail modal
		$('#missingBilling tbody, #incompleteBilling tbody, #billedBilling tbody, #pcrList tbody, #claimsList tbody, #interceptList tbody').on( 'click', 'tr', function () {
			
			var activityId = $(this).attr("activityid");
			var emsClaimsId = $(this).attr("emsclaimsid");;
			var pcrId = $(this).attr("pcrid");
			var interceptId = $(this).attr("interceptid");

			if(activityId == null) { activityId = -1}
			if(emsClaimsId == null) { emsClaimsId = -1}
			if(pcrId == null) { pcrId = -1}
			
			console.log("activityId: " + activityId);
			console.log("emsClaimsId: " + emsClaimsId);
			console.log("pcrId: " + pcrId);
			
			$.ajax({
	            url:'EMS/GetPCRs',
	            data: { "pcrId": pcrId },
	            method: 'GET',
	            dataType: "json",
	            async: true,
	            success: function (response) {
	            	// Summary tab
	            	$('input[id="summaryExternalPcrId"]').val(response[0].externalSourceId);
	            	$('input[id="summaryPcrStatus"]').val(response[0].pcrStatus);
	            	$('input[id="summaryPatientName"]').val(response[0].firstName + " " + response[0].lastName);
	            	
	            	// PCR tab
	            	$('input[id="pcrExternalPcrId"]').val(response[0].externalSourceId);
	            	$('input[id="pcrExternalPcrSourceSystem"]').val(response[0].externalSourceSystem);
	            	$('input[id="pcrCompleteDate"]').val(response[0].completeDate);
	            	$('input[id="pcrOutcome"]').val(response[0].outcome);
	            	$('input[id="pcrEmsIncidentNumber"]').val(response[0].emsIncidentNumber);
	            	$('input[id="pcrIncidentDate"]').val(response[0].incidentDate);
	            	$('input[id="pcrPcrStatus"]').val(response[0].pcrStatus);
	            	$('input[id="pcrMileage"]').val(response[0].mileage);
	            	$('input[id="pcrFirstName"]').val(response[0].firstName);
	            	$('input[id="pcrLastName"]').val(response[0].lastName);
	            	$('input[id="pcrDateOfBirth"]').val(response[0].dateOfBirth);
	            },
	            error:function(data,status,er) {
	                showErrorModal("Unable to Load PCR Data", "ERROR: Unable to load requested PCR details.");
	            }
	        });
			
			$.ajax({
	            url:'EMS/GetClaims',
	            data: { "emsClaimsId": emsClaimsId },
	            method: 'GET',
	            dataType: "json",
	            async: true,
	            success: function (response) {
	            	// Summary tab
	            	$('input[id="summaryExternalClaimsId"]').val(response[0].externalSourceId);
	            	$('input[id="summaryGrossCharge"]').val(response[0].grossCharge);
	            	$('input[id="summaryPayment"]').val(response[0].payment);
	            	$('input[id="summaryBalance"]').val(response[0].balance);
	            	
	            	// Claims tab
	            	$('input[id="claimsExternalPcrId"]').val(response[0].externalPcrId);
	            	$('input[id="claimsExternalClaimsSourceSystem"]').val(response[0].externalSourceSystem);
	            	$('input[id="claimsExternalClaimsId"]').val(response[0].externalSourceId);
	            	$('input[id="claimsNetRevenue"]').val(null);
	            	$('input[id="claimsInsurance"]').val(response[0].insurance);
	            	$('input[id="claimsPayor"]').val(response[0].payor);
	            	$('input[id="claimsClaimsStatus"]').val(response[0].claimsStatus);
	            	$('input[id="claimsBillingLevel"]').val(response[0].billingLevel);
	            	$('input[id="claimsGrossCharge"]').val(response[0].grossCharge);
	            	$('input[id="claimsContractualAllowance"]').val(response[0].contractualAllowance);
	            	$('input[id="claimsNetCharge"]').val(response[0].netCharge);
	            	$('input[id="claimsRevenueAdjustment"]').val(response[0].revenueAdjustment);
	            	$('input[id="claimsPayment"]').val(response[0].payment);
	            	$('input[id="claimsWriteOff"]').val(response[0].writeOff);
	            	$('input[id="claimsRefund"]').val(response[0].refund);
	            	$('input[id="claimsBalance"]').val(response[0].balance);
	            	$('input[id="claimsBillingFee"]').val(response[0].billingFee);
	            },
	            error:function(data,status,er) {
	                showErrorModal("Unable to Load Claims Data", "ERROR: Unable to load requested claims details.");
	            }
	        });
			
			$.ajax({
	            url:'EMS/GetActivity',
	            data: { "activityId": activityId },
	            method: 'GET',
	            dataType: "json",
	            async: true,
	            success: function (response) {
	            	// Summary tab
	            	$('input[id="summaryActivityDate"]').val(response[0].activityDate);
	            	$('input[id="summaryActivityType"]').val(response[0].activityType);
	            	$('input[id="summaryEmsIncidentNumber"]').val(response[0].emsIncidentNumber);
	            	$('input[id="summaryOutcome"]').val(response[0].outcome);
	            	$('input[id="summaryIncidentLocation"]').val(response[0].incidentLocation);
	            	$('input[id="summaryCity"]').val(response[0].city);
	            	$('input[id="summaryAls"]').val(response[0].als);
	            	
	            	// Incident tab
	            	$('input[id="incidentActivityDate"]').val(response[0].activityDate);
	            	$('input[id="incidentEmsIncidentNumber"]').val(response[0].emsIncidentNumber);
	            	$('input[id="incidentFireIncidentNumber"]').val(response[0].fireIncidentNumber);
	            	$('input[id="incidentActivityType"]').val(response[0].activityType);
	            	$('input[id="incidentIncidentLocation"]').val(response[0].incidentLocation);
	            	$('input[id="incidentCity"]').val(response[0].city);
	            	$('input[id="incidentAls"]').val(response[0].als);
	            	$('input[id="incidentDestination"]').val(response[0].destination);
	            	$('input[id="incidentOutcome"]').val(response[0].outcome);
	            	$('input[id="incidentOfficer"]').val(response[0].officer);
	            	$('input[id="incidentDriver"]').val(response[0].driver);
	            	$('input[id="incidentExternalActivitySourceSystem"]').val(response[0].externalSourceSystem);
	            	$('input[id="incidentExternalActivityId"]').val(response[0].externalSourceId);
	            	$('input[id="incidentCreated"]').val(response[0].created);
	            	$('input[id="incidentUpdated"]').val(response[0].updated);
	            },
	            error:function(data,status,er) {
	                showErrorModal("Unable to Load Incident Data", "ERROR: Unable to load requested incident details.");
	            }
	        });
			
			$.ajax({
	            url:'EMS/GetIntercepts',
	            data: { "interceptId": interceptId },
	            method: 'GET',
	            dataType: "json",
	            async: true,
	            success: function (response) {
	            	// Summary tab
	            	$('input[id="summaryAlsProvider"]').val(response[0].alsProvider);
	            	$('input[id="summaryInterceptFee"]').val(response[0].charge);
	            	$('input[id="summaryInterceptBalance"]').val(response[0].balance);
	            	
	            	// Intercept tab
	            	$('input[id="interceptExternalInterceptId"]').val(response[0].externalSourceID);
	            	$('input[id="interceptExternalInterceptSystem"]').val(response[0].externalSourceSystem);
	            	$('input[id="interceptAlsProvider"]').val(response[0].alsProvider);
	            },
	            error:function(data,status,er) {
	                showErrorModal("Unable to Load Intercept Data", "ERROR: Unable to load requested intercept details.");
	            }
	        });
			
			// Display modal
			$("#pcrBillingModal").modal("show");
		});
		
		//Populate list of missing PCRs
		$("#missingBilling").dataTable({
			ajax : {
				url : "EMS/GetPCRStatusList/Missing",
				dataSrc : ""
			},
			order : [ [ 0, "desc" ] ],
			responsive : true,
			createdRow: function (row, data, index) {
				$(row).attr('activityId',data.activityId);
	        	$(row).attr('pcrId',data.pcrid);
	        	$(row).attr('emsClaimsId',data.emsClaimsId);
	        	$(row).attr('interceptId',data.interceptId);
				$(row).css('cursor','pointer');
	       	},
			columns : [ {
				"data" : "emsIncidentNumber",
				"orderable" : true
			}, {
				"data" : "activityDate",
				"orderable" : true
			}, {
				"data" : "incidentLocation",
				"orderable" : true
			},{
				"data" : "outcome",
				"orderable" : true
			},{
				"data" : "officerIncharge",
				"orderable" : true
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
			createdRow: function (row, data, index) {
				$(row).attr('activityId',data.activityId);
				$(row).attr('pcrId',data.pcrid);
	        	$(row).attr('emsClaimsId',data.emsClaimsId);
	        	$(row).attr('interceptId',data.interceptId);
				$(row).css('cursor','pointer');
	       	},
			columns : [ {
				"data" : "emsIncidentNumber",
				"orderable" : true
			}, {
				"data" : "pcrid",
				"orderable" : true
			}, {
				"data" : "activityDate",
				"orderable" : true
			}, {
				"data" : "incidentLocation",
				"orderable" : true
			}, {
				"data" : "outcome",
				"orderable" : true
			}, {
				"data" : "pcrStatus",
				"orderable" : true
			}, {
				"data" : "officerIncharge",
				"orderable" : true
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
			createdRow: function (row, data, index) {
	        	$(row).attr('activityId',data.activityId);
	        	$(row).attr('pcrId',data.pcrid);
	        	$(row).attr('emsClaimsId',data.emsClaimsId);
	        	$(row).attr('interceptId',data.interceptId);
				$(row).css('cursor','pointer');
	       	},
			columns : [ {
				"data" : "emsIncidentNumber",
				"orderable" : true
			}, {
				"data" : "pcrid",
				"orderable" : true
			}, {
				"data" : "activityDate",
				"orderable" : true
			}, {
				"data" : "incidentLocation",
				"orderable" : true
			}, {
				"data" : "outcome",
				"orderable" : true
			}, {
				"data" : "pcrStatus",
				"orderable" : true
			} ]
		});
		
		// Set search pcrId = -1 to initialize empty result table
		$("#searchPcrIncidentNumber, #searchClaimsPcrId, #searchInterceptPcrId").val("-1");
		
		// Initialize PCR list table
		$("#pcrList").DataTable({
			"ajax": {
				"url": 'EMS/GetPCRs',
				"type": 'POST',
				"processing": true,
				"async": true,
				"data": function(d){
					d.externalSourceId = $("#searchPcrExternalPcrId").val();
					d.incidentNumber = $("#searchPcrIncidentNumber").val();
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
	        	$(row).attr('pcrId',data.pcrId);
	        	$(row).attr('activityId',data.activityId);
	        	$(row).attr('emsClaimsId',data.emsClaimsId);
	        	$(row).attr('interceptId',data.interceptId);
				$(row).css('cursor','pointer');
	       	},
			"columns": [
				{ "data": "emsIncidentNumber", "orderable": true},
				{ "data": "externalSourceId", "orderable": true},
	            { "data": "externalSourceSystem", "sourceSystem": true},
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
				"processing": true,
				"async": true,
				"data": function(d){
						d.externalPcrId = $("#searchClaimsPcrId").val();
						d.emsIncidentNumber = $("#searchClaimsIncidentNumber").val();
						d.externalSourceId = $("#searchClaimsBillingCompanyId").val();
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
	 			$(row).attr('pcrId',data.pcrId);
	        	$(row).attr('activityId',data.activityId);
	        	$(row).attr('emsClaimsId',data.emsClaimsId);
	        	$(row).attr('interceptId',data.interceptId);
				$(row).css('cursor','pointer');
	       	},
			"columns": [
				{ "data": "emsIncidentNumber", "orderable": true},
				{ "data": "externalPcrId", "orderable": true},
	            { "data": "externalSourceId", "orderable": true},
	            { "data": "incidentDate", "orderable": true},
	            { "data": "externalSourceSystem", "orderable": true},
	            { "data": "grossCharge", "orderable": true},
	            { "data": "balance", "orderable": true},
	            { "data": "billingLevel", "orderable": true}
	          ]
		});
		
		// Initialize claims list table
		$("#interceptList").DataTable({
			"ajax": {
				"url": 'EMS/GetIntercepts',
				"type": 'POST',
				"processing": true,
				"async": true,
				"data": function(d){
						d.externalInterceptId = $("#searchClaimsPcrId").val();
						/*d.emsIncidentNumber = $("#searchClaimsIncidentNumber").val();
						d.externalSourceId = $("#searchClaimsBillingCompanyId").val();
						d.startDate = $("#searchClaimsStartDate").val();
						d.endDate = $("#searchClaimsEndDate").val();
						d.firstName = $("#searchClaimsFirstName").val();
						d.lastName = $("#searchClaimsLastName").val();*/
				},
				"dataSrc": ''
			},
			"order": [[0,"asc"]],
	 		"responsive": true,
	 		"createdRow": function (row, data, index) {
	 			$(row).attr('pcrId',data.pcrId);
	        	//$(row).attr('activityId',data.activityId);
	        	//$(row).attr('emsClaimsId',data.emsClaimsId);
	        	$(row).attr('interceptId',data.interceptId);
				$(row).css('cursor','pointer');
	       	},
			"columns": [
				{ "data": null, "orderable": true},
				{ "data": null, "orderable": true},
	            { "data": "externalSourceID", "orderable": true},
	            { "data": "interceptDate", "orderable": true},
	            { "data": "patientName", "orderable": true},
	            { "data": "charge", "orderable": true}
	          ]
		});
		
		// Clear pcrId after search table initialization
		$("#searchPcrIncidentNumber, #searchClaimsPcrId").val("");
		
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