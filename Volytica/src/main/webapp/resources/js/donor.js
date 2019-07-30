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