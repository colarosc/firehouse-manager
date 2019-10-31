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
				<form>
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
											<label for="activityDate">Dispatch</label> <input type="text"
												id="activityDate" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="activityType]">Incident Type</label> <input type="text"
												id="activityType" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="emsIncidentNumber">EMS Inc. #</label> <input type="text"
												id="emsIncidentNumber" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="outcome">Outcome</label> <input type="text"
												id="outcome" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-6">
											<label for="incidentLocation">Location</label> <input type="text"
												id="incidentLocation" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="city">City</label> <input type="text"
												id="city" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="als">ALS</label> <input type="text"
												id="als" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-6">
											<label for="officerInCharge">EMT</label> <input type="text"
												id="officerInCharge" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-6">
											<label for="driver">Driver</label> <input type="text"
												id="driver" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="col-md-12">
											<h6>PCR</h6>
											<hr>
										</div>
										<div class="form-group col-3">
											<label for="externalSourceId">PCR ID</label> <input type="text"
												id="externalSourceId" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="emsIncidentNumber">Status</label> <input type="text"
												id="emsIncidentNumber" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-6">
											<label for="summaryCompleteDate">Patient</label> <input type="text"
												id="summaryPatientName" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="col-md-12">
											<h6>Claims</h6>
											<hr>
										</div>
										<div class="form-group col-3">
											<label for="summaryPcrId">Billing ID</label> <input type="text"
												id="summaryPcrId" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="summaryPcrStatus">Billed</label> <input type="text"
												id="summaryPcrStatus" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="summaryCompleteDate">Collected</label> <input type="text"
												id="summaryCompleteDate" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="summaryCompleteDate">Balance</label> <input type="text"
												id="summaryCompleteDate" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="col-md-12">
											<h6>Intercept</h6>
											<hr>
										</div>
										<div class="form-group col-6">
											<label for="summaryPcrId">Provider</label> <input type="text"
												id="summaryPcrId" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="summaryPcrStatus">Fee</label> <input type="text"
												id="summaryPcrStatus" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="summaryCompleteDate">Balance</label> <input type="text"
												id="summaryCompleteDate" class="form-control form-control-sm" disabled />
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
											<label for="activityDate">Dispatch</label> <input type="text"
												id="activityDate" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="emsIncidentNumber">EMS Inc. #</label> <input type="text"
												id="emsIncidentNumber" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="fireIncidentNumber">Fire Inc. #</label> <input type="text"
												id="fireIncidentNumber" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="activityType">Incident Type</label> <input type="text"
												id="activityType" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-6">
											<label for="incidentLocation">Location</label> <input type="text"
												id="incidentLocation" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="city">City</label> <input type="text"
												id="city" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3 pl-3">
											<label for="pcrBillable">Billable</label>
											<div>
												<div class="form-check form-check-inline">
													<input class="form-check-input" type="radio"
														name="pcrBillable" id="pcrBillable1" value="1" /> <label
														class="form-check-label" for="pcrBillable1">Yes
													</label>
												</div>
												<div class="form-check form-check-inline">
													<input class="form-check-input" type="radio"
														name="pcrBillable" id="pcrBillable0" value="0" /> <label
														class="form-check-label" for="pcrBillable0">No
													</label>
												</div>
											</div>
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="als">ALS</label> <input type="text"
												id="als" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="destination">Destination</label> <input type="text"
												id="destination" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="outcome">Outcome</label> <input type="text"
												id="outcome" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3 pl-3">
											<label for="pcrBillable">PCR Required</label>
											<div>
												<div class="form-check form-check-inline">
													<input class="form-check-input" type="radio"
														name="pcrBRequired" id="pcrRequired1" value="1" disabled /> <label
														class="form-check-label" for="pcrRequired1">Yes
													</label>
												</div>
												<div class="form-check form-check-inline">
													<input class="form-check-input" type="radio"
														name="pcrBRequired" id="pcrBillable0" value="0" disabled /> <label
														class="form-check-label" for="pcrRequired0">No
													</label>
												</div>
											</div>
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="externalSourceSystem">Source System</label> <input type="text"
												id="externalSourceSystem" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="externalSystemId">Source System ID</label> <input type="text"
												id="externalSystemId" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="created">Created</label> <input type="text"
												id="created" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="updated">Updated</label> <input type="text"
												id="updated" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-6">
											<label for="officer">EMT</label> <input type="text"
												id="officer" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-6">
											<label for="driver">Driver</label> <input type="text"
												id="driver" class="form-control form-control-sm" disabled />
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
											<label for="externalSourceId">PCR ID</label> <input type="text"
												id="externalSourceId" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="externalSourceSystem">Source System</label> <input type="text"
												id="externalSourceSystem" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="completeDate">Completed Date</label> <input type="text"
												id="completeDate" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="outcome">PCR Outcome</label> <input type="text"
												id="outcome" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="emsIncidentNumber">PCR Inc. #</label> <input type="text"
												id="emsIncidentNumber" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="incidentDate">PCR Dispatch</label> <input type="text"
												id="incidentDate" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="pcrStatus">Status</label> <input type="text"
												id="pcrStatus" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="mileage">Mileage</label> <input type="text"
												id="mileage" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="firstName">First Name</label> <input type="text"
												id="firstName" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="lastName">Last Name</label> <input type="text"
												id="lastName" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="dateOfBirth">DOB</label> <input type="text"
												id="dateOfBirth" class="form-control form-control-sm" disabled />
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="tab-pane fade" id="detailPcrTab" role="tabpanel" aria-labelledby="detailPcr-tab">
							<br />
							<div class="row">
								<div class="col-md-12">
									<div class="form-row">
										<div class="form-group col-3">
											<label for="billingPcrId">PCR ID</label> <input type="text"
												id="activityDate" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="emsIncidentNumber">EMS Inc. #</label> <input type="text"
												id="created" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="fireIncidentNumber">Fire Inc. #</label> <input type="text"
												id="fireIncidentNumber" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="outcome">Outcome</label> <input type="text"
												id="outcome" class="form-control form-control-sm" disabled />
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="tab-pane fade" id="detailClaimsTab" role="tabpanel" aria-labelledby="detailClaims-tab">
							<br />
							<div class="row">
								<div class="col-md-12">
									<br />							
									<div class="form-row">
										<div class="form-group col-3">
											<label for="externalPcrId">PCRID</label> <input type="text"
												id="externalPcrId" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="externalSourceSystem">System</label> <input type="text"
												id="externalSourceSystem" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="externalSourceId">Billing ID</label> <input type="text"
												id="externalSourceId" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="netRevenue">Net Revenue</label> <input type="text"
												id="netRevenue" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="insurance">Insurance</label> <input type="text"
												id="insurance" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="payor">Payor</label> <input type="text"
												id="payor" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="claimStatus">Status</label> <input type="text"
												id="claimStatus" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="billingLevel">Billing Level</label> <input type="text"
												id="billingLevel" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="grossCharge">Gross Charge</label> <input type="text"
												id="grossCharge" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="contractualAllowance">Contractual Allowance</label> <input type="text"
												id="contractualAllowance" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="netCharge">Net Charge</label> <input type="text"
												id="netCharge" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="revenueAdjustment">Revenue Adjustment</label> <input type="text"
												id="revenueAdjustment" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="payment">Payment</label> <input type="text"
												id="payment" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="writeOff">Write Off</label> <input type="text"
												id="writeOff" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="refund">Refund</label> <input type="text"
												id="refund" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="balance">Balance</label> <input type="text"
												id="balance" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="form-row">
										<div class="form-group col-3">
											<label for="billingFee">Billing Fee</label> <input type="text"
												id="billingFee" class="form-control form-control-sm" disabled />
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
							<br />
							<div class="row">
								<div class="col-md-12">
									
								</div>
							</div>
						</div>
					</div>
				</div>
				</div>
				</form>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
			</div>
		</div>
	</div>
</div>