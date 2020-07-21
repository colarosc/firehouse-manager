<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<%@ include file="../Template/header.html" %>
<%@ include file="../Template/leftnav.jsp" %>

    <main role="main" class="col-md-10 ml-sm-auto px-4">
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
								<div class="form-group col-6 col-md-3 col-lg-2 col-xl-1">
									<label for="searchDonorId">Donor ID</label>
									<input type="text" id="searchDonorId" name="donorId" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-6 col-md-3 col-lg-2 col-xl-1">
									<label for="searchDonors" style="color: #FFFFFF;">. </label>
									<button type="button" id="searchDonors" name="searchDonors" class="btn btn-sm btn-primary btn-block">
										<i class="fas fa-search"></i> Search
									</button>
								</div>
								<div class="form-group col-6 col-md-3 col-lg-2 col-xl-1">
									<label for="clearSearch" style="color: #FFFFFF;">. </label>
									<button type="button" id="clearSearch" name="clearSearch" class="btn btn-sm btn-secondary btn-block">
										<i class="fas fa-ban"></i> Clear
									</button>
								</div>
								<div class="form-group col-6 col-md-3 col-lg-2 col-xl-1">
									<label for="addDonor" style="color: #FFFFFF;">. </label>
									<button type="button" id="addDonor" class="btn btn-sm btn-success btn-block"><i class="fas fa-plus"></i> Add Donor</button>
								</div>
							</div>
							<div class="form-row">
								<div class="form-group col-6 col-xl-3">
									<label for="searchBusinessName">Business Name</label>
									<input type="text" id="searchBusinessName" name="businessName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-6 col-xl-2">
									<label for="searchPhoneNumber">Phone Number</label>
									<input type="text" id="searchPhoneNumber" name="phoneNumber" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-xl-6">
									<label for="searchAddress1">Address 1</label>
									<input type="text" id="searchAddress1" name="address1" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-5 col-xl-2">
									<label for="searchFirstName">First Name</label>
									<input type="text" id="searchFirstName" name="firstName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-2 col-xl-1">
									<label for="searchMiddleInitial">MI</label>
									<input type="text" id="searchMiddleInitial" name="middleInitial" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-5 col-xl-2">
									<label for="searchLastName">Last Name</label>
									<input type="text" id="searchLastName" name="LastName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-xl-6">
									<label for="searchAddress1">Address 2</label>
									<input type="text" id="searchAddress2" name="address2" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-5 col-xl-2">
									<label for="searchOtherFirstName">Other First Name</label>
									<input type="text" id="searchOtherFirstName" name="otherFirstName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-2 col-xl-1">
									<label for="searchOtherMiddleInitial">Other MI</label>
									<input type="text" id="searchOtherMiddleInitial" name="otherMiddleInitial" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-5 col-xl-2">
									<label for="searchOtherLastName">Other Last Name</label>
									<input type="text" id="searchOtherLastName" name="otherLastName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-5 col-xl-2">
									<label for="searchCity">City</label>
									<input type="text" id="searchCity" name="city" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-5 col-xl-2">
									<label for="searchState">State</label>
									<input type="text" id="searchState" name="state" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-2 col-xl-2">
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
					<table id="donorList" class="table table-striped table-sm table-hover" style="width: 100%;">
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

<%@ include file="donorModal.jsp" %>
		
<%@ include file="../Template/footer.html" %>

<script>

	//Set menu link as active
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
			"processing": true,
	        "language": {

	            "processing": '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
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
						// Refresh donor list on save
						loadDonorList();
					}	
				).fail(function(){
					alert("Unable to save donor.");
				});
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
			).fail(function(){
				alert("Unable to save donor comment.");
			});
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
				).fail(function(){
					alert("Unable to delete donor.");
				});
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
				).fail(function(){
					alert("Unable to delete donor comment.");
				});
				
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
			                url: "GetDonations?donorId=" + donorId,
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