<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true"
	id="donorModal">
	<div class="modal-dialog  modal-lg">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title" id="donorFormModal"></h5>
				<button type="button" class="close" data-dismiss="modal"
					aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<div class="modal-body">
				<div class="row">
					<div class="col">
						<ul class="nav nav-tabs" id=donorTab " role="tablist">
							<li class="nav-item"><a class="nav-link active"
								id="donor-tab" data-toggle="tab" href="#donor" role="tab"
								aria-controls="donor" aria-selected="true">Donor</a></li>
							<li class="nav-item" id="hideDonationTab"><a
								class="nav-link" id="donation-tab" data-toggle="tab"
								href="#donation" role="tab" aria-controls="donation"
								aria-selected="false">Donations</a></li>
							<li class="nav-item" id="hideNoteTab"><a class="nav-link"
								id="note-tab" data-toggle="tab" href="#note" role="tab"
								aria-controls="note" aria-selected="false">Notes</a></li>
						</ul>
						<div class="tab-content" id="donorContent">
							<div class="tab-pane fade show active" id="donor" role="tabpanel"
								aria-labelledby="donor-tab">
								<form modelAttribute="donorDemographicsForm"
									id="donorDemographicsForm" name="donorDemographicsForm"
									method="post">
									<br />
									<div class="form-row" id="hideCreatedBy">
										<div class="form-group col-3">
											<label for="createdBy">Created By</label> <input type="text"
												id="createdBy" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="created">Created</label> <input type="text"
												id="created" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="updatedBy">Updated By</label> <input type="text"
												id="createdBy" class="form-control form-control-sm" disabled />
										</div>
										<div class="form-group col-3">
											<label for="updated">Updated</label> <input type="text"
												id="updated" class="form-control form-control-sm" disabled />
										</div>
									</div>
									<div class="card">
										<div class="card-body">
											<div class="form-row" id="businessNameRow">
												<div class="form-group col-6">
													<label for="businessName">Business Name</label> <input
														type="text" id="businessName" name="businessName"
														class="form-control form-control-sm" required />
												</div>
												<div class="form-group col-4 pl-3">
													<label for="donorType">Donor Type</label>
													<div>
														<div class="form-check form-check-inline">
															<input class="form-check-input" type="radio"
																name="donorType" id="donorType1" value="1" /> <label
																class="form-check-label" for="donorType1">Residence
															</label>
														</div>
														<div class="form-check form-check-inline">
															<input class="form-check-input" type="radio"
																name="donorType" id="donorType3" value="3" /> <label
																class="form-check-label" for="donorType3">Business
															</label>
														</div>
													</div>
												</div>
												<div class="form-group col-2">
													<label for="donorId">Donor ID</label> <input
														class="form-control form-control-sm" type="text"
														name="donorIdDisplay" id="donorId" disabled />
												</div>
											</div>
											<div class="form-row">
												<div class="form-group col-2">
													<label for="donorPrefix">Prefix</label> <select
														class="form-control form-control-sm" id="prefix"
														name="prefix">
														<option value=""></option>
														<c:forEach items="${namePrefix}" var="prefix">
															<option value="${prefix.listValue}">${prefix.listValue}</option>
														</c:forEach>
													</select>
												</div>
												<div class="form-group col-3">
													<label for="firstName">First Name</label> <input
														type="text" id="firstName" name="firstName"
														class="form-control form-control-sm" />
												</div>
												<div class="form-group col-2">
													<label for="middleInitial">MI</label> <input type="text"
														id="middleInitial" name="middleInitial"
														class="form-control form-control-sm" />
												</div>
												<div class="form-group col-3">
													<label for="lastName">Last Name</label> <input type="text"
														id="lastName" name="lastName"
														class="form-control form-control-sm" />
												</div>
												<div class="form-group col-2">
													<label for="suffix">Suffix</label> <select
														class="form-control form-control-sm" id="suffix"
														name="suffix">
														<option value=""></option>
														<option value="Jr.">Jr.</option>
														<option value="Sr.">Sr.</option>
														<option value="I">I</option>
														<option value="II">II</option>
														<option value="III">III</option>
														<option value="IV">IV</option>
														<option value="V">V</option>
														<option value="VI">VI</option>
														<option value="VII">VII</option>
														<option value="VIII">VIII</option>
														<option value="VIIII">VIIII</option>
														<option value="X">X</option>
													</select>
												</div>
											</div>
											<div class="form-row">
												<div class="form-group col-3">
													<label for="phoneNumber">Phone Number</label> <input
														type="text" id="phoneNumber" name="phoneNumber"
														class="form-control form-control-sm" />
												</div>
												<div class="form-group col-8 text-right"
													style="padding-top: 35px;">
													<div class="form-check form-check-inline">
														<input class="form-check-input" type="checkbox"
															id="doNotMail" name="doNotMail" value="1"> <label
															class="form-check-label" for="doNotMail">Do Not
															Mail </label>
													</div>
													<div class="form-check form-check-inline">
														<input class="form-check-input" type="checkbox"
															id="isMember" name="isMember" value="1"> <label
															class="form-check-label" for="isMember">Member </label>
													</div>
													<div class="form-check form-check-inline">
														<input class="form-check-input" type="checkbox"
															id="unknownDonor" name="unknownDonor" value="1">
														<label class="form-check-label" for="unknownDonor">Unknown
															Donor </label>
													</div>
													<div class="form-check form-check-inline">
														<input class="form-check-input" type="checkbox"
															id="noMailer" name="noMailer" value="1"> <label
															class="form-check-label" for="noMailer">No Mailer
														</label>
													</div>
												</div>
											</div>
											<div class="form-row">
												<div class="form-group col-2">
													<label for="otherDonorPrefix">Other Prefix</label> <select
														class="form-control form-control-sm" id="otherPrefix"
														name="otherPrefix">
														<option value=""></option>
														<c:forEach items="${namePrefix}" var="prefix">
															<option value="${prefix.listValue}">${prefix.listValue}</option>
														</c:forEach>
													</select>
												</div>
												<div class="form-group col-3">
													<label for="otherFirstName">Other First Name</label> <input
														type="text" id="otherFirstName" name="otherFirstName"
														class="form-control form-control-sm" />
												</div>
												<div class="form-group col-2">
													<label for="otherMiddleInitial">Other MI</label> <input
														type="text" id="otherMiddleInitial"
														name="otherMiddleInitial"
														class="form-control form-control-sm" />
												</div>
												<div class="form-group col-3">
													<label for="otherLastName">Other Last Name</label> <input
														type="text" id="otherLastName" name="otherLastName"
														class="form-control form-control-sm" />
												</div>
												<div class="form-group col-2">
													<label for="otherSuffix">Other Suffix</label> <select
														class="form-control form-control-sm" id="otherSuffix"
														name="otherSuffix">
														<option value=""></option>
														<option value="Jr.">Jr.</option>
														<option value="Sr.">Sr.</option>
														<option value="I">I</option>
														<option value="II">II</option>
														<option value="III">III</option>
														<option value="IV">IV</option>
														<option value="V">V</option>
														<option value="VI">VI</option>
														<option value="VII">VII</option>
														<option value="VIII">VIII</option>
														<option value="VIIII">VIIII</option>
														<option value="X">X</option>
													</select>
												</div>
											</div>
											<div class="form-row">
												<div class="form-group col-12">
													<label for="address1">Address 1</label> <input type="text"
														id="address1" name="address1"
														class="form-control form-control-sm" />
												</div>
											</div>
											<div class="form-row">
												<div class="form-group col-12">
													<label for="address2">Address 2</label> <input type="text"
														id="address2" name="address2"
														class="form-control form-control-sm" />
												</div>
											</div>
											<div class="form-row">
												<div class="form-group col-4">
													<label for="city">City</label> <input type="text" id="city"
														name="city" class="form-control form-control-sm" />
												</div>
												<div class="form-group col-4">
													<label for="state">State</label> <select
														class="form-control form-control-sm" id="state"
														name="state">
														<option value=""></option>
														<c:forEach items="${stateList}" var="state">
															<option value="${state.listValue}">${state.listValue}</option>
														</c:forEach>
													</select>
												</div>
												<div class="form-group col-4">
													<label for="zipCode">Zip Code</label> <input type="text"
														id="zipCode" name="zipCode"
														class="form-control form-control-sm" />
												</div>
											</div>
											<div class="text-right">
												<button id="deleteDonor" type="button"
													class="btn btn-danger btn-sm"><i class="fas fa-trash-alt"></i> Delete</button>
												<button id="saveDonor" type="button"
													class="btn btn-primary btn-sm"><i class="far fa-save"></i> Save</button>
											</div>
										</div>

									</div>
									<input type="hidden" id="donorId" name="donorId" value="0" />
								</form>
							</div>
							<div class="tab-pane fade" id="donation" role="tabpanel"
								aria-labelledby="donation-tab">
								<br />
								<table
									class="table table-striped table-sm table-hover"
									id="donationHistory">
									<thead>
										<tr>
											<th>Campaign Year</th>
											<th>Payment Type</th>
											<th>Amount</th>
											<th>Entered By</th>
											<th>Date</th>
										</tr>
									</thead>
									<tbody>

									</tbody>
								</table>
							</div>
							<div class="tab-pane fade" id="note" role="tabpanel"
								aria-labelledby="note-tab">
								<br />
								<form modelAttribute="donorCommentForm" method="post">
									<div class="form-row">
										<div class="form-group col-12">
											<label for="donorComment">Comment</label>
											<textarea id="donorComment" name="donorComment"
												class="form-control form-control-sm" rows="3"></textarea>
										</div>
									</div>
									<div class="row">
										<div class="col-12 text-right">
											<button id="saveDonorComment" type="button"
												class="btn btn-primary btn-sm"><i class="far fa-save"></i> Save</button>
										</div>
									</div>
									<br />
									<table
										class="table table-striped table-sm table-hover"
										id="donorComments">
										<thead>
											<th>Date</th>
											<th>Comment</th>
											<th>Delete</th>
										</thead>
										<tbody>

										</tbody>
									</table>
									<input type="hidden" id="donorId" value="0" />
								</form>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary btn-sm"
					data-dismiss="modal"><i class="fas fa-times"></i> Close</button>
			</div>
		</div>
	</div>
</div>

<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="confirmDeleteModal">
	<div class="modal-dialog  modal-sm">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Confirm Delete</h5>
				<button type="button" class="close" data-dismiss="modal"
					aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<div class="modal-body">
				<div class="form-row">
					<div class="col text-center">
						 Are you sure you want to delete this donor?
					</div>
				</div>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal"><i class="fas fa-times"></i> Close</button>
				<button id="deleteDonorConfirm" type="button" class="btn btn-danger btn-sm">Delete</button>
			</div>
		</div>
	</div>
</div>

<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="confirmDeleteCommentModal">
	<div class="modal-dialog  modal-sm">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Confirm Delete</h5>
				<button type="button" class="close" data-dismiss="modal"
					aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<div class="modal-body">
				<div class="form-row">
					<div class="col text-center">
						 Are you sure you want to delete this donor comment?
					</div>
				</div>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal" id="closeDeleteDonorComment">Close</button>
				<button id="deleteDonorCommentConfirm" type="button" class="btn btn-danger btn-sm">Delete</button>
			</div>
		</div>
	</div>
</div>