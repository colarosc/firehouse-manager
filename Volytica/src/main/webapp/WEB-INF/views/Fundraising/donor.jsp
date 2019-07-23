<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<%@ include file="../Template/header.html" %>
<%@ include file="../Template/leftnav.html" %>

    <main role="main" class="col-md-9 ml-sm-auto col-lg-10 px-4">
      <div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
        <h1 class="h2">Donors</h1>
        <div class="btn-toolbar mb-2 mb-md-0">
          <div class="btn-group mr-2">
            <!-- <button type="button" class="btn btn-sm btn-outline-secondary">Share</button>
            <button type="button" class="btn btn-sm btn-outline-secondary">Export</button> -->
          </div>
        </div>
      </div>
      		<div class="row">
				<div class="col-xl">
					<div id="donorSearch">
						<form id="donorSearchForm" name="donorSearchForm">
							<div class="form-row">
								<div class="form-group col-md-1">
									<label for="searchDonorId">Donor ID</label>
									<input type="text" id="searchDonorId" name="donorId" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-2">
									<label for="searchDonors" style="color: #FFFFFF;">. </label>
									<button type="button" id="searchDonors" name="searchDonors" class="btn btn-sm btn-primary btn-block">
										Search
									</button>
								</div>
								<div class="form-group col-md-2">
									<label for="clearSearch" style="color: #FFFFFF;">. </label>
									<button type="button" id="clearSearch" name="clearSearch" class="btn btn-sm btn-secondary btn-block">
										Clear Search
									</button>
								</div>
								<div class="form-group col-md-2">
									<label for="addDonor" style="color: #FFFFFF;">. </label>
									<button type="button" id="addDonor" class="btn btn-sm btn-success btn-block">Add Donor</button>
								</div>
							</div>
							<div class="form-row">
								<div class="form-group col-md-3">
									<label for="searchBusinessName">Business Name</label>
									<input type="text" id="searchBusinessName" name="businessName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-2">
									<label for="searchPhoneNumber">Phone Number</label>
									<input type="text" id="searchPhoneNumber" name="phoneNumber" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-6">
									<label for="searchAddress1">Address 1</label>
									<input type="text" id="searchAddress1" name="address1" class="form-control form-control-sm" />
								</div>
							</div>
							<div class="form-row">
								<div class="form-group col-md-2">
									<label for="searchFirstName">FirstName</label>
									<input type="text" id="searchFirstName" name="firstName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-1">
									<label for="searchMiddleInitial">MI</label>
									<input type="text" id="searchMiddleInitial" name="middleInitial" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-2">
									<label for="searchLastName">Last Name</label>
									<input type="text" id="searchLastName" name="LastName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-6">
									<label for="searchAddress1">Address 2</label>
									<input type="text" id="searchAddress2" name="address2" class="form-control form-control-sm" />
								</div>
							</div>
							<div class="form-row">
								<div class="form-group col-md-2">
									<label for="searchOtherFirstName">Other First Name</label>
									<input type="text" id="searchOtherFirstName" name="otherFirstName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-1">
									<label for="searchOtherMiddleInitial">Other MI</label>
									<input type="text" id="searchOtherMiddleInitial" name="otherMiddleInitial" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-2">
									<label for="searchOtherLastName">Other Last Name</label>
									<input type="text" id="searchOtherLastName" name="otherLastName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-2">
									<label for="searchCity">City</label>
									<input type="text" id="searchCity" name="city" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-2">
									<label for="searchState">State</label>
									<input type="text" id="searchState" name="state" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-2">
									<label for="searchZipCode">Zip Code</label>
									<input type="text" id="searchZipCode" name="zipCode" class="form-control form-control-sm" />
								</div>
							</div>
						</form>
					</div>
				</div>
			</div>
			<br />
			<div class="row">
				<div class="col-xl">
					<table id="donorList" class="table table-striped table-sm table-hover table-bordered">
						<thead>
							<tr>
								<th>ID</th>
								<th>Name</th>
								<th>Address</th>
								<th>City</th>
								<th>State</th>
							</tr>
						</thead>
						<tbody>
						
						</tbody>
					</table>
				</div>
			</div>

    </main>
  </div>
</div>

		<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="donorModal">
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
							<ul class="nav nav-tabs" id=donorTab" role="tablist">
								<li class="nav-item"><a class="nav-link active" id="donor-tab" data-toggle="tab" href="#donor" role="tab" aria-controls="donor" aria-selected="true">Donor</a></li>
								<li class="nav-item" id="hideDonationTab"><a class="nav-link" id="donation-tab" data-toggle="tab" href="#donation" role="tab" aria-controls="donation" aria-selected="false">Donations</a></li>
								<li class="nav-item" id="hideNoteTab"><a class="nav-link" id="note-tab" data-toggle="tab" href="#note" role="tab" aria-controls="note" aria-selected="false">Notes</a></li>
							</ul>
							<div class="tab-content" id="donorContent">
								<div class="tab-pane fade show active" id="donor" role="tabpanel" aria-labelledby="donor-tab">
									<form modelAttribute="donorDemographicsForm" id="donorDemographicsForm" name="donorDemographicsForm" method="post">
										<br />
										<div class="form-row" id="hideCreatedBy">
											<div class="form-group col-3">
												<label for="createdBy">Created By</label>
												<input type="text" id="createdBy" class="form-control form-control-sm" disabled />
											</div>
											<div class="form-group col-3">
												<label for="created">Created</label>
												<input type="text" id="created" class="form-control form-control-sm" disabled />
											</div>
											<div class="form-group col-3">
												<label for="updatedBy">Updated By</label>
												<input type="text" id="createdBy" class="form-control form-control-sm" disabled />
											</div>
											<div class="form-group col-3">
												<label for="updated">Updated</label>
												<input type="text" id="updated" class="form-control form-control-sm" disabled />
											</div>
										</div>
										<div class="card">
											<div class="card-body">
												<div class="form-row" id="businessNameRow">
													<div class="form-group col-6">
														<label for="businessName">Business Name</label>
														<input type="text" id="businessName" name="businessName" class="form-control form-control-sm" required />
													</div>
													<div class="form-group col-4 pl-3">
														<label for="donorType">Donor Type</label>
														<div>
														<div class="form-check form-check-inline">
															<input class="form-check-input" type="radio" name="donorType" id="donorType1" value="1" />
															<label class="form-check-label" for="donorType1">Residence </label>
														</div>
														<div class="form-check form-check-inline">
															<input class="form-check-input" type="radio" name="donorType" id="donorType3" value="3" />
															<label class="form-check-label" for="donorType3">Business </label>
														</div>
														</div>
													</div>
													<div class="form-group col-2">
														<label for="donorId">Donor ID</label>
														<input class="form-control form-control-sm" type="text" name="donorIdDisplay" id="donorId" disabled />
													</div>
												</div> 
												<div class="form-row">
													<div class="form-group col-2">
														<label for="donorPrefix">Prefix</label>
														<select class="form-control form-control-sm" id="prefix" name="prefix">
															<option value=""></option>
															<c:forEach items="${namePrefix}" var="prefix">
																<option value="${prefix.listValue}">${prefix.listValue}</option>
															</c:forEach>
														</select>
													</div>
													<div class="form-group col-3">
														<label for="firstName">First Name</label>
														<input type="text" id="firstName" name="firstName" class="form-control form-control-sm" />
													</div>
													<div class="form-group col-2">
														<label for="middleInitial">MI</label>
														<input type="text" id="middleInitial" name="middleInitial" class="form-control form-control-sm" />
													</div>
													<div class="form-group col-3">
														<label for="lastName">Last Name</label>
														<input type="text" id="lastName" name="lastName" class="form-control form-control-sm" />
													</div>
													<div class="form-group col-2">
														<label for="suffix">Suffix</label>
														<select class="form-control form-control-sm" id="suffix" name="suffix">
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
														<label for="phoneNumber">Phone Number</label>
														<input type="text" id="phoneNumber" name="phoneNumber" class="form-control form-control-sm" />
													</div>
													<div class="form-group col-8 text-right" style="padding-top:35px;">
														<div class="form-check form-check-inline">
															<input class="form-check-input" type="checkbox" id="doNotMail" name="doNotMail" value="1" >
  															<label class="form-check-label" for="doNotMail">Do Not Mail </label>
														</div>
														<div class="form-check form-check-inline">
															<input class="form-check-input" type="checkbox" id="isMember" name="isMember" value="1" >
  															<label class="form-check-label" for="isMember">Member </label>
														</div>
														<div class="form-check form-check-inline">
															<input class="form-check-input" type="checkbox" id="unkownDonor" name="unknownDonor" value="1" >
  															<label class="form-check-label" for="unknownDonor">Unknown Donor </label>
														</div>
														<div class="form-check form-check-inline">
															<input class="form-check-input" type="checkbox" id="noMailer" name="noMailer" value="1" >
  															<label class="form-check-label" for="noMailer">No Mailer </label>
														</div>
													</div>
												</div>
												<div class="form-row">
													<div class="form-group col-2">
														<label for="otherDonorPrefix">Other Prefix</label>
														<select class="form-control form-control-sm" id="otherPrefix" name="otherPrefix" >
															<option value=""></option>
															<c:forEach items="${namePrefix}" var="prefix">
																<option value="${prefix.listValue}">${prefix.listValue}</option>
															</c:forEach>
														</select>
													</div>
													<div class="form-group col-3">
														<label for="otherFirstName">Other First Name</label>
														<input type="text" id="otherFirstName" name="otherFirstName" class="form-control form-control-sm" />
													</div>
													<div class="form-group col-2">
														<label for="otherMiddleInitial">Other MI</label>
														<input type="text" id="otherMiddleInitial" name="otherMiddleInitial" class="form-control form-control-sm" />
													</div>
													<div class="form-group col-3">
														<label for="otherLastName">Other Last Name</label>
														<input type="text" id="otherLastName" name="otherLastName" class="form-control form-control-sm" />
													</div>
													<div class="form-group col-2">
														<label for="otherSuffix">Other Suffix</label>
														<select class="form-control form-control-sm" id="otherSuffix" name="otherSuffix" >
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
														<label for="address1">Address 1</label>
															<input type="text" id="address1" name="address1" class="form-control form-control-sm" />
													</div>
												</div>
												<div class="form-row">
													<div class="form-group col-12">
														<label for="address2">Address 2</label>
														<input type="text" id="address2" name="address2" class="form-control form-control-sm" />
													</div>
												</div>
												<div class="form-row">
													<div class="form-group col-4">
														<label for="city">City</label>
														<input type="text" id="city" name="city" class="form-control form-control-sm" />
													</div>
													<div class="form-group col-4">
														<label for="state">State</label>
														<select class="form-control form-control-sm" id="state" name="state" >
															<option value=""></option>
															<c:forEach items="${stateList}" var="state">
																<option value="${state.listValue}">${state.listValue}</option>
															</c:forEach>
														</select>
													</div>
													<div class="form-group col-4">
														<label for="zipCode">Zip Code</label>
														<input type="text" id="zipCode" name="zipCode" class="form-control form-control-sm" />
													</div>
												</div>
												<div class="text-right">
													<button id="deleteDonor" type="button" class="btn btn-danger btn-sm">Delete</button>
													<button id="saveDonor" type="button" class="btn btn-primary btn-sm">Save</button>
												</div>
											</div>
											
										</div>
										<input type="hidden" id="donorId" name="donorId" value="0" />
									</form>
								</div>
								<div class="tab-pane fade" id="donation" role="tabpanel" aria-labelledby="donation-tab">
									<br />
									<table class="table table-striped table-sm table-hover table-bordered" id="donationHistory">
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
								<div class="tab-pane fade" id="note" role="tabpanel" aria-labelledby="note-tab">
									<br />
									<form modelAttribute="donorCommentForm" method="post">
										<div class="form-row">
											<div class="form-group col-12">
												<label for="donorComment">Comment</label>
												<textarea id="donorComment" name="donorComment" class="form-control form-control-sm" rows="3"></textarea>
											</div>
										</div>
										<div class="row">
											<div class="col-12 text-right">
												<button id="saveDonorComment" type="button" class="btn btn-primary btn-sm">Save</button>
											</div>
										</div>
										<br />
										<table class="table table-striped table-sm table-hover table-bordered" id="donorComments">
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
							data-dismiss="modal">Close</button>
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
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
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


<%@ include file="../Template/footer.html" %>
	       
<script>
	// Set menu link as active
	$("#donorsMenu").addClass("active");

	$(document).ready(function(){
		
		// Submit search
		$("#donorSearchForm").keyup(function(){
			if(event.keyCode === 13){
				$("#searchDonors").click();
			}
		});
		
		// Clear search form
		$("#clearSearch").click(function(){
			$("#donorSearchForm")[0].reset();
		});
		
		// Set search donorId = 1 to initialize empty result table
		$("#searchDonorId").val("1");
		
		// Validate form on change
		$("#donorDemographicsForm input").change(function(){
			validateDonorForm();
		});
		
		// Initialize donor list table
		$("#donorList").DataTable({
			"ajax": {
				"url": 'GetDonors',
				"type": 'POST',
				"async": true,
				"data": function(d){
					return $("#donorSearchForm").serialize();
				},
				"dataSrc": ''
			},
			"order": [[0,"asc"]],
	 		"responsive": true,
	 		"createdRow": function (row, data, index) {
	        	$(row).attr('donorDetail',data.donorId);
				$(row).css('cursor','pointer');
	       	},
			"columns": [
				{ "data": "donorId", "orderable": true},
				{ "data": "displayName", "orderable": true},
                { "data": "address1", "orderable": true},
                { "data": "city", "orderable": true},
                { "data": "state", "orderable": true}
              ]
		});
		
		// Clear donorId after search table initialization
		$("#searchDonorId").val("");
		
		// Populate search list of donors
		$("#searchDonors").click(function(){
			$("#searchDonors").prop("disabled",true);
			loadDonorList();
			$("#searchDonors").prop("disabled",false);
		});
		
		// Show donor modal for add
		$("#addDonor").click(function(){
			$("#deleteDonor,#hideDonationTab,#hideCreatedBy,#hideNoteTab").hide();
			$("#donorFormModal").text("Donor - New");
			$("#donorModal").modal("show");
			validateDonorForm();
		});
		
		// Clear form modal on close
		$("#donorModal").on("hidden.bs.modal", function(){
				$(this).find("form")[0].reset();
				$("#donor-tab").addClass("active");
				$("#donation-tab").removeClass("active");
				$("#note-tab").removeClass("active");
				$("#donor").addClass("active show");
				$("#donation").removeClass("active show");
				$("#note").removeClass("active show");
				validateDonorForm();
			}	
		);
		
		// Save donor
		$("#saveDonor").click(function(){
			
			// Initialize variable for save
			var donorId = $("#donorId").val();
			var validated;		
			var form = $("#donorForm").serialize();
			
			// Set donor ID to 0 to create new donor
			if(donorId == null) {
				donorId = 0;	
			}
			
			// Validate form
			validated = validateDonorForm();
			
			// Submit form if valid
			if(validated == 1) {
				$.post("SaveDonor", form,
					function(result){
						// Refresh donor list on save
						loadDonorList();
					}	
				);
			}
		});
		
		// Save comment
		$("#saveDonorComment").click(function(){
			
			// Initialize variable for save
			var donorId = $("#donorId").val();
			var donorComment = $("#donorComment").val();
			
			// Submit form if valid
			if(donorComment.trim() != "") {
				$.post("SaveDonorComment",{
					"donorId": donorId,
					"donorComment": donorComment
				},
				function(result){
					$("#donorComment").removeClass("is-invalid");
					$("#donorComments").DataTable().ajax.reload();
					$("#donorComment").val("");
				}	
			);
			} else {
				$("#donorComment").addClass("is-invalid");
			}

		});

		// Delete donor
		$("#deleteDonor").click(function(){
			$("#confirmDeleteModal").modal("show");
			
			$("#deleteDonorConfirm").click(function(){
				$("#confirmDeleteModal").modal("hide");
				var donorId = $("#donorId").val();

				if(donorId == null) {
					donorId = 0;	
				}

				$.post("DeleteDonor",{
						"donorId": donorId
					},
					function(result){
						$("#donorList").DataTable().ajax.reload();
						$("#donorModal").modal("hide");
					}	
				);
			});
		});
		
		// Delete Comment
		$(document).on("click", "#deleteDonorComment", function(){
			var donorCommentId = $(this).val();

			$("#confirmDeleteCommentModal").modal("show");
			
			$("#deleteDonorCommentConfirm").click(function(){
				$.post("DeleteDonorComment",{
						"donorCommentId": donorCommentId
					},
					function(result){
						$("#confirmDeleteCommentModal").modal("hide");
						$("#donorComments").DataTable().ajax.reload();
					}
				);
				
			});
		});
		
		
		// Reload donor list function for search/add/update
		function loadDonorList(){
			$('#donorList').DataTable().ajax.reload();
		}
		
		// Populate donation history for donor
		$("#donation-tab").click(function(){
			var donorId = $("#donorId").val();
			
			if(donorId != 0) {
				$("#donationHistory").dataTable().fnDestroy()
				
				$("#donationHistory").dataTable({
			 		ajax: {
			                url: "GetDonationHistory?donorId=" + donorId,
			                dataSrc: ""
			 			},
			 		order: [[0,"desc"]],
			 		responsive: true,
			 		searching: false,
			 		lengthChange: false,
					columns: [
		                { "data": "campaignYear", "orderable": false},
		                { "data": "paymentType", "orderable": false},
		                { "data": "amount", "orderable": false},
		                { "data": "createdBy", "orderable": false},
		                { "data": "created", "orderable": false}
		              ]
				});
			}
		});
		
		// Populate comments donor
		$("#note-tab").click(function(){
			var donorId = $("#donorId").val();
			
			if(donorId != 0) {
				$("#donorComments").dataTable().fnDestroy()
				
				$("#donorComments").dataTable({
			 		ajax: {
			                url: "GetDonorComments?donorId=" + donorId,
			                dataSrc: ""
			 			},
			 		order: [[0,"desc"]],
			 		responsive: true,
			 		searching: false,
			 		lengthChange: false,
					columns: [
		                { "data": "created", "orderable": false},
		                { "data": "comment", "orderable": false},
		                { "data": "donorCommentId",
		                	"fnCreatedCell": 
		                		function(nTd, sData, oData, iRow, iCol) {
		                			$(nTd).html("<button type='button' class='btn btn-light btn-sm' id='deleteDonorComment' value='" + oData.donorCommentId + "'><span class='oi oi-trash text-danger'></span></a>");
		                		},
		                	"orderable": false
		                }
		              ]
				});
			}
		});
		
		// Load modal for update
		$('#donorList tbody').on( 'click', 'tr', function () {
	        donorId = $(this).attr('donorDetail');
	        
	        $("#deleteDonor,#hideDonationTab,#hideCreatedBy,#hideNoteTab").show();
	        
	        $.ajax({
	            url:'GetDonor?donorId=' + donorId,
	            method: 'GET',
	            dataType: "json",
	            async: true,
	            success: function (response) {
	            	// Enable delete button
	            	$("#deleteDonor").show();
	            	
	            	// Value form fields
	            	$('input[id="donorId"]').val(response.donorId);
	            	$('input[id="businessName"]').val(response.businessName);
	            	$('select[id="prefix"]').val(response.prefix);
	            	$('input[id="firstName"]').val(response.firstName);
	          		$('input[id="middleInitial"]').val(response.middleInitial);
	          		$('input[id="lastName"]').val(response.lastName);
	          		$('select[id="suffix"]').val(response.suffix);
	          		$('select[id="otherPrefix"]').val(response.otherPrefix);
	            	$('input[id="otherFirstName"]').val(response.otherFirstName);
	          		$('input[id="otherMiddleInitial"]').val(response.otherMiddleInitial);
	          		$('input[id="otherLastName"]').val(response.otherLastName);
	          		$('select[id="otherSuffix"]').val(response.otherSuffix);
	          		$('input[id="phoneNumber"]').val(response.phoneNumber);
	          		$('input[id="address1"]').val(response.address1);
	          		$('input[id="address2"]').val(response.address2);
	          		$('input[id="city"]').val(response.city);
	          		$('select[id="state"]').val(response.state);
	          		$('input[id="zipCode"]').val(response.zipCode);
	          		$('input[id="donorType' + response.donorType + '"]').prop("checked", true);
	          		if(response.noMailer == 1) { $("#noMailer").prop("checked", true); } else { $("#noMailer").prop("checked", false); }
	          		if(response.doNotMail == 1) { $("#doNotMail").prop("checked", true); } else { $("#doNotMail").prop("checked", false); }
	          		if(response.isMember == 1) { $("#isMember").prop("checked", true); } else { $("#isMember").prop("checked", false); }
	          		if(response.unknownDonor == 1) { $("#unknownDonor").prop("checked", true); } else { $("#unknownDonor").prop("checked", false); }
	            	$('input[id="createdBy"]').val(response.createdBy);
	          		$('input[id="created"]').val(response.created);
	          		$('input[id="updatedBy"]').val(response.updatedBy);
	          		$('input[id="updated"]').val(response.updated);

	          		// Update donor header
	          		$("#donorFormModal").text("Donor - Update")
	          		
	          		// Display modal
	          		$("#donorModal").modal("show");
	          		
	          		// Validate donor form
	          		validateDonorForm();
	            },
	            error:function(data,status,er) {
	                alert("Unable to load donor form.");
	            }
	        });
	    });
		
		// Donor form validation
		function validateDonorForm(){
			var validated = 1;
			
			// Validation variables
			var donorType = $("#donorDemographicsForm input[name='donorType']:checked").val();
			var businessName = $("#businessName").val();
			var firstName = $("#firstName").val();
			var lastName = $("#lastName").val();
			var address1 = $("#address1").val();
			var city = $("#city").val();
			var state = $("#state").val();
			var zipCode = $("#zipCode").val();
			
			if(donorType == "3") {
				$("#businessName").removeClass("is-invalid");
				$("#firstName").removeClass("is-invalid");
				$("#lastName").removeClass("is-invalid");
				
				if(businessName.trim() == "" ) {
					$("#businessName").addClass("is-invalid");
					validated = 0;
				} else {
					$("#businessName").removeClass("is-invalid");
				}
			}
			
			if(donorType == ""){
				$("input[name='donorType']").addClass("is-invalid");
			}
			
			if(donorType == 1){
				$("#businessName").removeClass("is-invalid");
				$("#firstName").removeClass("is-invalid");
				$("#lastName").removeClass("is-invalid");
				
				if(firstName.trim() == ""){
					$("#firstName").addClass("is-invalid");
					validated = 0;
				} else {
					$("#firstName").removeClass("is-invalid");
				}
				if(lastName.trim() == ""){
					$("#lastName").addClass("is-invalid");
					validated = 0;
				} else {
					$("#lastName").removeClass("is-invalid");
				}
			}
			
			if(address1 == "") {
				$("#address1").addClass("is-invalid");
				validated = 0;
			} else {
				$("#address1").removeClass("is-invalid");
			}
			
			if(city == "") {
				$("#city").addClass("is-invalid");
				validated = 0;
			} else {
				$("#city").removeClass("is-invalid");
			}
			
			if(state == "") {
				$("#state").addClass("is-invalid");
				validated = 0;
			} else {
				$("#state").removeClass("is-invalid");
			}
			
			if(zipCode == "") {
				$("#zipCode").addClass("is-invalid");
				validated = 0;
			} else {
				$("#zipCode").removeClass("is-invalid");
			}
			
			return validated;
		}
		
	});
</script>