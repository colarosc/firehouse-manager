<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="staffActivityReportModal">
	<div class="modal-dialog  modal-sm">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Staff Activity Report</h5>
				<button type="button" class="close" data-dismiss="modal"
					aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<div class="modal-body">
				<form:form id="staffActivityReportForm">
					<div class="form-row">
						<div class="form-group col-7">
							<label for="staffActivityReportStartDate">Start Date</label>
							<div class="input-group input-group-sm">
								<div class="input-group-prepend">
									<span class="input-group-text"><span class="oi oi-calendar"></span></span>
								</div>
								<input type="text" id="staffActivityReportStartDate" class="form-control form-control-sm datepicker" />
							</div>
						</div>
						<div class="form-group col-5">
							<label for="startDate">Start Time</label>
							<input type="text" id="staffActivityReportStartTime" class="form-control form-control-sm" value="00:00" />
						</div>
					</div>
					<div class="form-row">
						<div class="form-group col-7">
							<label for="staffActivityReportEndDate">End Date</label>
							<div class="input-group input-group-sm">
								<div class="input-group-prepend">
									<span class="input-group-text"><span class="oi oi-calendar"></span></span>
								</div>
								<input type="text" id="staffActivityReportEndDate" class="form-control form-control-sm datepicker" />
							</div>
						</div>
						<div class="form-group col-5">
							<label for="startDate">End Time</label>
							<input type="text" id="staffActivityReportEndTime" class="form-control form-control-sm" value="23:59" />
						</div>
					</div>
				</form:form>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Clear</button>
				<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
				<button id="runStaffActivityReport" type="button" class="btn btn-primary btn-sm"><span class="oi oi-trash"></span> Run</button>
			</div>
		</div>
	</div>
</div>
