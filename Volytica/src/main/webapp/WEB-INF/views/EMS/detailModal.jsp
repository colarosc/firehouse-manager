<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="pcrBillingModal">
	<div class="modal-dialog  modal-lg">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Billing Detail</h5>
				<button type="button" class="close" data-dismiss="modal"
					aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<div class="modal-body">
				<form:form>
				<div class="form-row">
					<div class="col-md-12">
						<ul class="nav nav-tabs">
						  <li class="nav-item">
						  	<a class="nav-link active" id="detailSummary-tab" data-toggle="tab" href="#detailSummaryTab" role="tab" aria-controls="detailSummary" aria-selected="true">Summary</a>
						  </li>
						  <li class="nav-item">
						    <a class="nav-link" id="detailIncident-tab" data-toggle="tab" href="#detailIncidentTab" role="tab" aria-controls="detailIncident" aria-selected="true">Incident</a>
						  </li>
						  <li class="nav-item">
						    <a class="nav-link" id="detailPcr-tab" data-toggle="tab" href="#detailPcrTab" role="tab" aria-controls="detailPcr" aria-selected="true">PCR</a>
						  </li>
						  <li class="nav-item">
						    <a class="nav-link" id="detailClaims-tab" data-toggle="tab" href="#detailClaimsTab" role="tab" aria-controls="detailClaims" aria-selected="true">Claims</a>
						  </li>
						  <li class="nav-item">
						    <a class="nav-link" id="detailIntercept-tab" data-toggle="tab" href="#detailInterceptTab" role="tab" aria-controls="detailIntercept" aria-selected="true">Intercept</a>
						  </li>
						</ul>

					<div class="tab-content" id="detailTabContent">
						<div class="tab-pane fade show active" id="detailSummaryTab" role="tabpanel" aria-labelledby="detailSummary-tab">
							<div class="row">
								<div class="col-md-12">
									<br />
									<div class="form-row">
										<div class="col-md-12">
											<h6>Incident</h6>
											<hr>
										</div>
										<div class="form-group col-3">
											<label for="summaryActivityDate">Dispatch</label> <input type="text"
												id="summaryActivityDate" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="summaryActivityType]">Incident Type</label> <input type="text"
												id="summaryActivityType" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="summaryEmsIncidentNumber">EMS Inc. #</label> <input type="text"
												id="summaryEmsIncidentNumber" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="summaryOutcome">Outcome</label> <input type="text"
												id="summaryOutcome" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-6">
											<label for="summaryIncidentLocation">Location</label> <input type="text"
												id="summaryIncidentLocation" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="summaryCity">City</label> <input type="text"
												id="summaryCity" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="als">ALS</label> <input type="text"
												id="summaryAls" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-6">
											<label for="summaryOfficerInCharge">EMT</label> <input type="text"
												id="summaryOfficerInCharge" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-6">
											<label for="summaryDriver">Driver</label> <input type="text"
												id="summaryDriver" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="col-md-12">
											<h6>PCR</h6>
											<hr>
										</div>
										<div class="form-group col-3">
											<label for="summaryExternalPcrId">PCR ID</label> <input type="text"
												id="summaryExternalPcrId" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="summaryPcrStatus">Status</label> <input type="text"
												id="summaryPcrStatus" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-6">
											<label for="summaryPatientName">Patient</label> <input type="text"
												id="summaryPatientName" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="col-md-12">
											<h6>Claims</h6>
											<hr>
										</div>
										<div class="form-group col-3">
											<label for="summaryExternalClaimsId">Billing ID</label> <input type="text"
												id="summaryExternalClaimsId" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="summaryGrossCharge">Billed</label> <input type="text"
												id="summaryGrossCharge" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="summaryPayment">Collected</label> <input type="text"
												id="summaryPayment" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="summaryBalance">Balance</label> <input type="text"
												id="summaryBalance" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="col-md-12">
											<h6>Intercept</h6>
											<hr>
										</div>
										<div class="form-group col-6">
											<label for="summaryAlsProvider">Provider</label> <input type="text"
												id="summaryAlsProvider" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="summaryInterceptFee">Fee</label> <input type="text"
												id="summaryInterceptFee" class="form-control form-control-sm" disabled />
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="tab-pane fade" id="detailIncidentTab" role="tabpanel" aria-labelledby="detailIncident-tab">
							<div class="row">
								<div class="col-md-12">
									<br />
									<div class="form-row">
										<div class="form-group col-3">
											<label for="incidentActivityDate">Dispatch</label> <input type="text"
												id="incidentActivityDate" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="incidentEmsIncidentNumber">EMS Inc. #</label> <input type="text"
												id="incidentEmsIncidentNumber" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="incidentFireIncidentNumber">Fire Inc. #</label> <input type="text"
												id="incidentFireIncidentNumber" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="incidentActivityType">Incident Type</label> <input type="text"
												id="incidentActivityType" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-6">
											<label for="incidentIncidentLocation">Location</label> <input type="text"
												id="incidentIncidentLocation" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="incidentCity">City</label> <input type="text"
												id="incidentCity" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3 pl-3">
											<label for="incidentPcrBillable">Billable</label>
											<div>
												<div class="form-check form-check-inline">
													<input class="form-check-input" type="radio"
														name="incidentPcrBillable" id="incidentPcrBillable1" value="1" /> <label
														class="form-check-label" for="incidentPcrBillable1">Yes
													</label>
												</div>
												<div class="form-check form-check-inline">
													<input class="form-check-input" type="radio"
														name="incidentPcrBillable" id="incidentPcrBillable0" value="0" /> <label
														class="form-check-label" for="incidentPcrBillable0">No
													</label>
												</div>
											</div>
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="incidentAls">ALS</label> <input type="text"
												id="incidentAls" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="incidentDestination">Destination</label> <input type="text"
												id="incidentDestination" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="incidentOutcome">Outcome</label> <input type="text"
												id="incidentOutcome" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3 pl-3">
											<label for="incidentPcrBillable">PCR Required</label>
											<div>
												<div class="form-check form-check-inline">
													<input class="form-check-input" type="radio"
														name="incidentPcrBRequired" id="incidentPcrRequired1" value="1" disabled /> <label
														class="form-check-label" for="incidentPcrRequired1">Yes
													</label>
												</div>
												<div class="form-check form-check-inline">
													<input class="form-check-input" type="radio"
														name="incidentPcrBRequired" id="incidentPcrBillable0" value="0" disabled /> <label
														class="form-check-label" for="incidentPcrRequired0">No
													</label>
												</div>
											</div>
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="incidentExternalActivitySourceSystem">Source System</label> <input type="text"
												id="incidentExternalActivitySourceSystem" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="incidentExternalActivityId">Source System ID</label> <input type="text"
												id="incidentExternalActivityId" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="incidentCreated">Created</label> <input type="text"
												id="incidentCreated" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="incidentUpdated">Updated</label> <input type="text"
												id="incidentUpdated" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-6">
											<label for="incidentOfficer">EMT</label> <input type="text"
												id="incidentOfficer" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-6">
											<label for="incidentDriver">Driver</label> <input type="text"
												id="incidentDriver" class="form-control form-control-sm" disabled />
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="tab-pane fade" id="detailPcrTab" role="tabpanel" aria-labelledby="detailPcr-tab">
							<div class="row">
								<div class="col-md-12">
									<br />
									<div class="form-row">
										<div class="form-group col-3">
											<label for="pcrExternalPcrId">PCR ID</label> <input type="text"
												id="pcrExternalPcrId" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="pcrExternalPcrSourceSystem">Source System</label> <input type="text"
												id="pcrExternalPcrSourceSystem" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="pcrCompleteDate">Completed Date</label> <input type="text"
												id="pcrCompleteDate" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="pcrOutcome">PCR Outcome</label> <input type="text"
												id="pcrOutcome" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="pcrEmsIncidentNumber">PCR Inc. #</label> <input type="text"
												id="pcrEmsIncidentNumber" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="pcrIncidentDate">PCR Dispatch</label> <input type="text"
												id="pcrIncidentDate" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="pcrPcrStatus">Status</label> <input type="text"
												id="pcrPcrStatus" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="pcrMileage">Mileage</label> <input type="text"
												id="pcrMileage" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="pcrFirstName">First Name</label> <input type="text"
												id="pcrFirstName" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="pcrLastName">Last Name</label> <input type="text"
												id="pcrLastName" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="pcrDateOfBirth">DOB</label> <input type="text"
												id="pcrDateOfBirth" class="form-control form-control-sm" disabled />
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="tab-pane fade" id="detailClaimsTab" role="tabpanel" aria-labelledby="detailClaims-tab">
							<div class="row">
								<div class="col-md-12">
									<br />							
									<div class="form-row">
										<div class="form-group col-3">
											<label for="claimsExternalPcrId">PCRID</label> <input type="text"
												id="claimsExternalPcrId" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="claimsExternalClaimsSourceSystem">System</label> <input type="text"
												id="claimsExternalClaimsSourceSystem" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="claimsExternalClaimsId">Billing ID</label> <input type="text"
												id="claimsExternalClaimsId" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="claimsNetRevenue">Net Revenue</label> <input type="text"
												id="claimsNetRevenue" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="claimsI">Insurance</label> <input type="text"
												id="claimsInsurance" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="claimsPayor">Payor</label> <input type="text"
												id="claimsPayor" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="claimsClaimsStatus">Status</label> <input type="text"
												id="claimsClaimsStatus" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="claimsBillingLevel">Billing Level</label> <input type="text"
												id="claimsBillingLevel" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="claimsGrossCharge">Gross Charge</label> <input type="text"
												id="claimsGrossCharge" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="claimsContractualAllowance">Contractual Allowance</label> <input type="text"
												id="claimsContractualAllowance" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="claimsNetCharge">Net Charge</label> <input type="text"
												id="claimsNetCharge" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="claimsRevenueAdjustment">Revenue Adjustment</label> <input type="text"
												id="claimsRevenueAdjustment" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="claimsPayment">Payment</label> <input type="text"
												id="claimsPayment" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="claimsWriteOff">Write Off</label> <input type="text"
												id="claimsWriteOff" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="claimsRefund">Refund</label> <input type="text"
												id="claimsRefund" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="claimsBalance">Balance</label> <input type="text"
												id="claimsBalance" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="claimsBillingFee">Billing Fee</label> <input type="text"
												id="claimsBillingFee" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<br />
									<table class="table table-striped table-sm table-hover" id="emsClaimsTransaction">
										<thead>
											<tr>
												<th>Payor</th>
												<th>Post Date</th>
												<th>Deposit Date</th>
												<th>Amount</th>
											</tr>
										</thead>
										<tbody>
										
										</tbody>
									</table>
								</div>
							</div>
						</div>
						<div class="tab-pane fade" id="detailInterceptTab" role="tabpanel" aria-labelledby="detailIntercept-tab">
							<div class="row">
								<div class="col-md-12">
									<br />							
									<div class="form-row">
										<div class="form-group col-3">
											<label for="interceptExternalInterceptId">Intercept ID</label> <input type="text"
												id="interceptExternalInterceptId" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="interceptExternalInterceptSystem">System</label> <input type="text"
												id="interceptExternalInterceptSystem" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-6">
											<label for="interceptAlsProvider">Provider</label> <input type="text"
												id="interceptAlsProvider" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="interceptInvoiceNumber">Invoice #</label> <input type="text"
												id="interceptInvoiceNumber" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="interceptPaidDate">Paid Date</label> <input type="text"
												id="interceptPaidDate" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="interceptPayment">Payment</label> <input type="text"
												id="interceptPayment" class="form-control form-control-sm" disabled />
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				</div>
				</form:form>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
			</div>
		</div>
	</div>
</div>

<script>

	//Load detail modal
	$('#missingBilling tbody, #incompleteBilling tbody, #billedBilling tbody, #pcrList tbody, #claimsList tbody, #interceptList tbody, #issueTypeList tbody').on( 'click', 'tr', function () {
		
		var activityId = $(this).attr("activityid");
		var emsClaimsId = $(this).attr("emsclaimsid");
		var pcrId = $(this).attr("pcrid");
		var interceptId = $(this).attr("interceptid");
	
		if(activityId == null) { activityId = -1}
		if(emsClaimsId == null) { emsClaimsId = -1}
		if(pcrId == null) { pcrId = -1}
		if(interceptId == null) { interceptId = -1}
		
		console.log("activityId: " + activityId);
		console.log("emsClaimsId: " + emsClaimsId);
		console.log("pcrId: " + pcrId);
		
		if(pcrId != -1) {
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
		}
		
		if(emsClaimsId != -1) {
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
		}
		
		if(activityId != -1) {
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
		}
		
		if(interceptId != -1) {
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
	            	
	            	// Intercept tab
	            	$('input[id="interceptExternalInterceptId"]').val(response[0].externalSourceID);
	            	$('input[id="interceptExternalInterceptSystem"]').val(response[0].externalSourceSystem);
	            	$('input[id="interceptAlsProvider"]').val(response[0].alsProvider);
	            	$('input[id="interceptInvoiceNumber"]').val(response[0].invoiceNumber);
	            	$('input[id="interceptPaidDate"]').val(response[0].paidDate);
	            	$('input[id="interceptPayment"]').val(response[0].payment);
	            },
	            error:function(data,status,er) {
	                showErrorModal("Unable to Load Intercept Data", "ERROR: Unable to load requested intercept details.");
	            }
	        });
		}
		
		// Display modal
		$("#pcrBillingModal").modal("show");
	});

</script>