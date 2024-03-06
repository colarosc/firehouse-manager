<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="importDetailModal">
	<div class="modal-dialog  modal-lg">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Import Detail</h5>
				<button type="button" class="close" data-dismiss="modal"
					aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<div class="modal-body">
				<div class="row">
					<div class="col-12">
						<ul class="nav nav-tabs">
						  <li class="nav-item">
						  	<a class="nav-link active" id="report-tab" data-toggle="tab" href="#reportTab" role="tab" aria-controls="reportTab" aria-selected="true">Report</a>
						  </li>
						  <li class="nav-item">
						    <a class="nav-link" id="detail-tab" data-toggle="tab" href="#detailTab" role="tab" aria-controls="detailTab" aria-selected="false">Detail</a>
						  </li>
						</ul>
						
						<div class="tab-content" id="reportTabContent">
							<div class="tab-pane fade show active" id="reportTab" role="tabpanel" aria-labelledby="report-tab">
								<br />
								<div class="form-row">
									<div id="messageText" class="col text-left">
										${importDetail.messageText}
									</div>
								</div>
							</div>
							<div class="tab-pane fade" id="detailTab" role="tabpanel" aria-labelledby="detail-tab">
								<br />
								<div class="form-row">
									<div class="form-group col-md-3 col-xl-2">
										<label for="Import ID">Import ID</label>
										<input type="text" id="activityImportId" class="form-control form-control-sm" value="${importDetail.activityImportId}" disabled/>
									</div>
									<div class="form-group col-md-3 col-xl-2">
										<label for="Import ID">Incident Identifier</label>
										<input type="text" id="activityImportIncidentIdentifier" class="form-control form-control-sm" value="${importDetail.incidentIdentifier}" disabled />
									</div>
									
									<div class="form-group col-md-3 col-xl-2">
										<label for="Import ID">Incident Date</label>
										<input type="text" id="activityImportIncidentDate" class="form-control form-control-sm" value="${importDetail.incidentDate}" disabled />
									</div>

									<div class="form-group col-md-3 col-xl-2">
										<label for="Import ID">Processed</label>
										<input type="text" id="activityImportProcessed" class="form-control form-control-sm" value="${importDetail.proccessed}" disabled />
									</div>
									<div class="form-group col-md-3 col-xl-2">
										<label for="Import ID">Activity ID</label>
										<input type="text" id="activityImportActivityId" class="form-control form-control-sm" value="${importDetail.activityId}" disabled />
									</div>
								</div>
								<div class="form-row">	
									<div class="form-group col-md-4">
										<label for="Import ID">Incident Type</label>
										<input type="text" id="activityImportIncidentType" class="form-control form-control-sm" value="${importDetail.incidentType}" disabled />
									</div>
									<div class="form-group col-md-4">
										<label for="Import ID">Fire Incident Number</label>
										<input type="text" id="activityImportFireIncidentNumber" class="form-control form-control-sm" value="${importDetail.fireIncidentNumber}" disabled />
									</div>
									<div class="form-group col-md-4">
										<label for="Import ID">EMS Incident Number</label>
										<input type="text" id="activityImportEMSIncidentNumber" class="form-control form-control-sm" value="${importDetail.emsIncidentNumber}" disabled />
									</div>
								</div>
								<div class="form-row">
									<div class="form-group col">
										<label for="Import ID">Incident Location</label>
										<input type="text" id="activityImportIncidentLocation" class="form-control form-control-sm" value="${importDetail.incidentLocation}" disabled />
									</div>
								</div>
								<div class="form-row">
									<div class="form-group col">
										<label for="Import ID">Assigned Units</label>
										<textarea id="activityImportAssignedUnits" class="form-control" rows="2" disabled>${importDetail.assignedUnits}</textarea>
									</div>
								</div>
								<div class="form-row">
									<div class="form-group col">
										<label for="Import ID">Narrative</label>
										<textarea id="activityImportNarrative" class="form-control" rows="10" disabled>${importDetail.narrative}</textarea>
									</div>
								</div>
								<div class="form-row">
									<div class="form-group col-md-6">
										<label for="Import ID">Created</label>
										<input type="text" id="activityImportCreated" class="form-control form-control-sm" value="${importDetail.created}" disabled />
									</div>
									<div class="form-group col-md-6">
										<label for="Import ID">Created By</label>
										<input type="text" id="activityImportCreatedBy" class="form-control form-control-sm" value="${importDetail.createdBy}" disabled />
									</div>
								</div>
								<div class="form-row">
									<div class="form-group col-md-6">
										<label for="Import ID">Updated</label>
										<input type="text" id="activityImportUpdated" class="form-control form-control-sm" value="${importDetail.updated}" disabled />
									</div>
									<div class="form-group col-md-6">
										<label for="Import ID">Updated By</label>
										<input type="text" id="activityImportUpdatedBy" class="form-control form-control-sm" value="${importDetail.updatedBy}" disabled />
									</div>
								</div>
							</div>
						</div>
						
					</div>
				</div>
			</div>
			<div class="modal-footer">
				<button id="printImportDetail" type="button" class="btn btn-secondary btn-sm" ><span class="oi oi-print"></span> Print Report Tab</button>
				<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
			</div>
		</div>
	</div>
</div>

<script>
	$(document).ready(function(){
		//Print import detail
		$("#printImportDetail").click(function(){
			open("${pageContext.request.contextPath}/Activity/PrintImportDetail?activityId=" + $("#activityImportId").val()).print(); return false;
		});
	});
</script>