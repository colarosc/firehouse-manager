<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>


<t:default>
	<jsp:attribute name="title">
		Donations
	</jsp:attribute>

	<jsp:attribute name="content">
		<div class="row">
			<div class="col-md-3">
				<form id="donationSearchForm">
					<div class="form-row">
						<div class="form-group col-6 col-md-12">
							<label for="startDate">Start Date</label>
							<div class="input-group input-group-sm">
								<div class="input-group-prepend">
									<span class="input-group-text" id="inputGroupPrepend2"><span
										class="oi oi-calendar"></span></span>
								</div>
								<input type="text" id="startDate" readonly="readonly"
									class="form-control form-control-sm datepicker" name="startDate" />
							</div>
						</div>
						<div class="form-group col-6 col-md-12">
							<label for="endDate">End Date</label>
							<div class="input-group input-group-sm">
								<div class="input-group-prepend">
									<span class="input-group-text" id="inputGroupPrepend2"><span
										class="oi oi-calendar"></span></span>
								</div>
								<input type="text" id="endDate" readonly="readonly" class="form-control form-control-sm datepicker"
									name="endDate" />
							</div>
						</div>
						<div class="form-group col-12">
							<label for="campaignStatus">Campaign</label> <select
								class="form-control form-control-sm" id="campaignId"
								name="campaignId">
								<option value="0"></option>
								<option value="-1"></option>
								<c:forEach items="${campaignList}" var="campaign">
									<option value="${campaign.campaignId}">${campaign.campaignYear}
										- ${campaign.campaignDescription}</option>
								</c:forEach>
							</select>
						</div>
						<div class="form-group col-lg-6">
							<button type="button" id="searchDonations" name="searchDonations" class="btn btn-sm btn-primary btn-block"><i class="fas fa-search"></i> Search</button>
						</div>
						<div class="form-group col-lg-6">
							<button type="button" id="clearSearch" name="clearSearch" class="btn btn-sm btn-secondary btn-block"><i class="fas fa-ban"></i> Clear</button>
						</div>
					</div>
				</form>
			</div>
			<div class="col-md-1">
			
			</div>
			<div class="col-md-8">
				<form id="recordDonationForm">
					<div class="form-row">
						<div class="form-group col-6 col-lg-3 col-xl-2">
							<label for="donorId">Donor ID</label>
							<input type="text" id="donorId" name="donorId" class="form-control form-control-sm" />
						</div>
						<div class="form-group col-6 col-lg-3 col-xl-2" style="padding-top: 30px">
							<button type="button" id="donorSearch" name="donorSearch" class="btn btn-sm btn-primary btn-block"> Find</button>
						</div>
						<div class="form-group col-6 col-lg-3 col-xl-2">
							<label for="campaignId">Campaign</label> 
							<select id="donationCampaignId" class="form-control form-control-sm">
								<option value=""></option>
								<c:forEach items="${activeCampaigns}" var="ac">
									<option value="${ac.campaignId}">${ac.campaignYear}
										- ${ac.campaignDescription}</option>
								</c:forEach>
							</select>
						</div>
						<div class="form-group col-6 col-lg-3 col-xl-2">
							<label for="paidBy">Paid By</label> <select
									class="form-control form-control-sm" id="paidBy"
									name="paidBy">
									<option value="1">Cash</option>
									<option value="2">Check</option>
									<option value="3">Credit Card</option>
									<option value="4">Paypal</option>
								</select>
						</div>
						<div class="form-group col-6 col-lg-3 col-xl-2">
							<label for="amount">Amount</label>
							<input type="text" id="amount" name="amount" class="form-control form-control-sm" />
						</div>
						<div class="form-group col-12 col-lg-3 col-xl-2" style="padding-top: 30px">
							<button type="button" id="saveDonation" name="saveDonation" class="btn btn-sm btn-success btn-block" ><i class="far fa-save"></i> Save</button>
						</div>
					</div>
					<div class="form-row">
						<div class="form-group col-10">
							<label for="searchDisplayName">Name</label>
							<input type="text" id="searchDisplayName" name="searchDisplayName" class="form-control form-control-sm" disabled />
						</div>
						<div class="form-group col-2" style="padding-top: 30px">
							<button type="button" id="editDonor" name="editDonor" class="btn btn-sm btn-warning btn-block" disabled><i class="fas fa-edit"></i> Edit</button>
						</div>
					</div>
					<div class="form-row">
						<div class="form-group col-12">
							<label for="searchAddress1">Address</label>
							<input type="text" id="searchAddress1" name="searchAddress1" class="form-control form-control-sm" disabled />
						</div>
					</div>
					<div class="form-row">
						<div class="form-group col-5">
							<label for="searchCity">City</label>
							<input type="text" id="searchCity" name="searchCity" class="form-control form-control-sm" disabled />
						</div>
						<div class="form-group col-4">
							<label for="searchState">State</label>
							<input type="text" id="searchState" name="searchState" class="form-control form-control-sm" disabled />
						</div>
						<div class="form-group col-3">
							<label for="searchZipCode">Zip Code</label>
							<input type="text" id="searchZipCode" name="searchZipCode" class="form-control form-control-sm" disabled />
						</div>
					</div>
				</form>
			</div>
		</div>
		<br />
		<div class="row">
			<div class="col-12">
				<table class="table table-striped table-sm table-hover"
					id="donationList"  style="width: 100%;">
					<thead>
						<tr>
							<th>Campaign Year</th>
							<th>Donor ID</th>
							<th>Donor</th>
							<th>Amount</th>
							<th>Date</th>
						</tr>
					</thead>
					<tbody>
		
					</tbody>
				</table>
			</div>
		</div>

		<%@ include file="errorModal.jsp"%>
		
		<%@ include file="donorModal.jsp"%>

	</jsp:attribute>
</t:default>

<script src="${pageContext.request.contextPath}/js/donor.js"></script>

<script>
	// Set menu link as active
	$("#donationsMenu").addClass("active");

	$(document).ready(function() {
		
		// Submit donor search
		$("#donorId").keyup(function(){
			if(event.keyCode === 13){
				$("#donorSearch").click();
			}
		});
		
		// Submit donation search
		$("#donationSearchForm").keyup(function(){
			if(event.keyCode === 13){
				$("#searchDonations").click();
			}
		});
		
		// Submit donation search
		$("#amount").keyup(function(){
			if(event.keyCode === 13){
				$("#saveDonation").click();
			}
		});
		
		$(".datepicker").datepicker({
			format: 'mm/dd/yyyy',
			autoclose: true,
			todayHighlight: true
		});

		// Clear search form
		$("#clearSearch").click(function() {
			$("#donationSearchForm")[0].reset();
		});
		
		// Disable form fields on page load
		$("#paidBy, #amount, #saveDonation").prop("disabled", true);
		
		// Set campaignId = -1 for table initialization
		$("#campaignId").val("-1");

		// Initialize search table
		$("#donationList").dataTable({
	 		ajax: {
	                url: "GetDonations",
	                type: 'GET',
					async: true,
					data: function(d){
						return $("#donationSearchForm").serialize();
					},
	                dataSrc: ""
	 			},
	 		order: [[4,"desc"]],
	 		responsive: true,
	 		searching: true,
	 		lengthChange: true,
	 		processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
	 		columnDefs: [
	 				{width: "15%", targets: 0},
	 				{width: "15%", targets: 1},
	 				{width: "15%", targets: 3},
	 				{width: "15%", targets: 4}
	 			],
			columns: [
                { "data": "campaignYear", "orderable": true},
                { "data": "donorId", "orderable": true},
                { "data": "displayName", "orderable": true},
                { "data": "amount", "orderable": true},
                { "data": "created", "type": "date", "orderable": true}
              ]
		});
		
		// Remove -1 option from select list
		$("#campaignId option[value='-1']").remove();
		
		// Populate donation search
		$("#searchDonations").click(function(){
			var startDate = $("#startDate").val();
			var endDate = $("#endDate").val();
			var campaignId = $("#campaignId").val();
			
			if(startDate.trim() != "") {
				startDate = startDate + " 00:00:00";
			}
			
			if(endDate.trim() != "") {
				endDate = endDate + " 23:59:59";
			}
			
			$('#donationList').DataTable().ajax.reload();
		});
		
		// Find donor
		$("#donorSearch").click(function(){
			findDonor();
		});
		
		// Save donation
		$("#saveDonation").click(function(){
			var isValid;
			var donorId = $("#donorId").val();
			var campaignId = $("#donationCampaignId").val();
			var paymentType = $("#paidBy").val();
			var amount = $("#amount").val();

			isValid = validateDonation();
			
			if(isValid == 1) {
				
				$.post(
					"SaveDonation",
					{
						"donorId": donorId,
						"campaignId": campaignId,
						"paymentType": paymentType,
						"checkNumber": null,
						"amount": amount,
						"user": null
					},
					function(result){
						$("#paidBy, #amount, #editDonor").prop("disabled", true);
						$("#recordDonationForm input:text").val("");
						$("#donorId").focus();
					}
				);
			}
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
		
		// Validate form on change
		$("#donorDemographicsForm input").change(function(){
			validateDonorForm();
		});
		
		// Edit donor
		$('#editDonor').click(function () {
	        donorId = $("#donorId").val();
	        
	        $("#deleteDonor,#hideDonationTab,#hideCreatedBy,#hideNoteTab").show();
	        
	        $.ajax({
	            url:'GetDonor',
	            data: { "donorId": donorId },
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
	                showErrorModal("Unable to Load Donor", "ERROR: Unable to load requested donor.");
	            }
	        });
	    });
		
		// Populate donation history for donor
		$("#donation-tab").click(function(){
			var donorId = $("#donorId").val();
			
			if(donorId != 0) {
				$("#donationHistory").dataTable().fnDestroy()
				
				$("#donationHistory").dataTable({
			 		ajax: {
			                url: "GetDonations",
			                data: { "donorId": + donorId },
			                dataSrc: ""
			 			},
			 		order: [[0,"desc"]],
			 		responsive: true,
			 		searching: false,
			 		lengthChange: false,
			 		processing: true,
			        language: {

			            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
			        },
					columns: [
		                { "data": "campaignYear", "orderable": false},
		                { "data": "paymentType", "orderable": false},
		                { "data": "amount", "orderable": false},
		                { "data": "createdBy", "orderable": false},
		                { "data": "created", "type": "date", "orderable": false}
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
			                url: "GetDonorComments",
				            data: { "donorId": + donorId },
			                dataSrc: ""
			 			},
			 		order: [[0,"desc"]],
			 		responsive: true,
			 		searching: false,
			 		lengthChange: false,
			 		processing: true,
			        language: {

			            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
			        },
					columns: [
		                { "data": "created", "type": "date", "orderable": false},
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
		
		// Save donor
		$("#saveDonor").click(function(){
			
			// Initialize variable for save
			var donorId = $("#donorId").val();
			var validated;		
			var form = $("#donorDemographicsForm").serialize();
			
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
						findDonor();
						$("#donorModal").modal("hide");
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
						$("#paidBy, #amount, #editDonor").prop("disabled", true);
						$("#recordDonationForm")[0].reset();
						$("#donorId").focus();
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
		
		// Validate donor search
		function validateDonorSearch(){
			var validated = 1;
			var donorId = $("#donorId").val();
			
			if(donorId.trim() == "") {
				$("#donorId").addClass("is-invalid");
				validated = 0;
			} else {
				$("#donorId").removeClass("is-invalid");
			}

			return validated;
		};
		
		// Validate donation amount
		function validateDonation(){
			var validated = 1;
			var amount = $("#amount").val();
			var donorId = $("#donorId").val();
			var campaignId = $("#donationCampaignId").val();
			
			if(amount.trim() == "") {
				$("#amount").addClass("is-invalid");
				validated = 0;
			} else {
				$("#amount").removeClass("is-invalid");
			}
			
			if(donorId.trim() == "") {
				$("#donorId").addClass("is-invalid");
				validated = 0;
			} else {
				$("#donorId").removeClass("is-invalid");
			}
			
			if(campaignId == "") {
				$("#donationCampaignId").addClass("is-invalid");
				validated = 0;
			} else {
				$("#donationCampaignId").removeClass("is-invalid");
			}

			return validated;
		};
		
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
		
		function showErrorModal(errorHeader, errorBody){
			$("#errorHeader").html(errorHeader);
			$("#errorBody").html(errorBody);
			$("#errorModal").modal("show");
		}
		
		function findDonor() {
			var isValid;
			
			isValid = validateDonorSearch();
			
			if(isValid == 1) {
				$.ajax({
					url:'GetDonor',
		            data: {
		            	donorId: $("#donorId").val()
		            },
					method: 'GET',
		            dataType: "json",
		            async: true,
		            success: function (response) {
		            	if(response.donorId != null) { 
		            		$("#paidBy, #amount, #saveDonation").prop("disabled", false);
		            		$("#editDonor").prop("disabled", false);
		            		$("#amount").focus();
		            	}
		            	
		            	$("#searchDisplayName").val(response.displayName),
		            	$("#searchAddress1").val(response.address1),
		            	$("#searchCity").val(response.city),
		            	$("#searchState").val(response.state),
		            	$("#searchZipCode").val(response.zipCode)
		            	
					},
					error: function(xhr, ajaxOptions, thrownError){
						$("#paidBy, #amount, #saveDonation, #editDonor").prop("disabled", true); 
						$("#searchDisplayName, #searchAddress1, #searchCity, #searchState, #searchZipCode, #amount").val("");
						$("#amount").removeClass("is-invalid");
						showErrorModal("No Record Found", "No donor record found for ID <b>" + $("#donorId").val() + "</b>");
					}
				});
			}
		}

	});
	
	$(document).on('show.bs.modal', '.modal', function () {
	    var zIndex = 1040 + (10 * $('.modal:visible').length);
	    $(this).css('z-index', zIndex);
	    setTimeout(function() {
	        $('.modal-backdrop').not('.modal-stack').css('z-index', zIndex - 1).addClass('modal-stack');
	    }, 0);
	});
	
	$(document).on('hidden.bs.modal', '.modal', function () {
	    $('.modal:visible').length && $(document.body).addClass('modal-open');
	});
</script>


;