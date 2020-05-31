$(document).ready(function(){
		
	// Clear form modal on close
	$("#campaignModal").on("hidden.bs.modal", function(){
			$(this).find("form")[0].reset();
		}	
	);
	
	// Show campaign modal for add
	$("#addCampaign").click(function(){
		$("#deleteCampaign").hide();
		$("#campaignFormModal").text("Campaign - New");
		$("#campaignModal").modal("show");
		$("#campaignStatus").prop("disabled", true).val("Active");
		$("#campaignId").val("0");
		validateCampaignForm();
	});

	// Validate form on change
	$("#campaignForm input").change(function(){
		validateCampaignForm();
	});
	
	// Save campaign
	$("#saveCampaign").click(function(){
		var campaignId = $("#campaignId").val();
		var validated;

		if(campaignId == null) {
			campaignId = 0;
		}
		
		validated = validateCampaignForm();
		
		if(validated == 1) {
			$.post("SaveCampaign",{
					"campaignId": campaignId,
					"campaignYear": $("#campaignYear").val().trim(),
					"campaignDescription": $("#campaignDescription").val().trim(),
					"campaignStatus": $("#campaignStatus").val().trim()
				},
				function(result){
					$("#campaignList").DataTable().ajax.reload();
					$("#campaignModal").modal("hide");
					//$(this).find("form")[0].reset();
				}	
			);
		}
	});
	
	// Delete campaign
	$("#deleteCampaign").click(function(){
		$("#confirmDeleteModal").modal("show");
	});
	
	$("#deleteCampaignConfirm").click(function(){
		$("#confirmDeleteModal").modal("hide");
		var campaignId = $("#campaignId").val();

		if(campaignId == null) {
			campaignId = 0;	
		}

		$.post("DeleteCampaign",{
				"campaignId": campaignId
			},
			function(result){
				$("#campaignList").DataTable().ajax.reload();
				$("#campaignModal").modal("hide");
				//$(this).find("form")[0].reset();
			}	
		);
	});
	
	// Populate list of campaigns
	$("#campaignList").dataTable({
 		ajax: {
                url: "GetCampaigns",
                dataSrc: ""
 			},
 		order: [[0,"desc"]],
 		responsive: true,
 		processing: true,
        language: {

            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
        },
 		createdRow: function (row, data, index) {
        	$(row).attr('campaignDetail',data.campaignId);
			$(row).css('cursor','pointer');
       	},
		columns: [
            { "data": "campaignYear", "orderable": true},
            { "data": "campaignDescription", "orderable": true},
            { "data": "campaignStatus", "orderable": true},
            { "data": "campaignTotal", "orderable": true}
          ]
	});

	// Load modal for update
	$('#campaignList tbody').on( 'click', 'tr', function () {
        campaignId = $(this).attr('campaignDetail');
        
        // Enable status drop down
        $("#campaignStatus").prop("disabled", false);

        $.ajax({
            url:'GetCampaigns',
            data: { "campaignId": campaignId },
            method: 'GET',
            dataType: "json",
            async: true,
            processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
            success: function (response) {
            	// Enable delete button
            	$("#deleteCampaign").show();

            	// Value form fields
          		$('input[id="campaignYear"]').val(response[0].campaignYear);
          		$('input[id="campaignDescription"]').val(response[0].campaignDescription);
          		$('select[id="campaignStatus"]').val(response[0].campaignStatus);
          		$('input[id="campaignId"]').val(response[0].campaignId);
          		$("#campaignFormModal").text("Campaign - Update")
          		
          		// Display modal
          		$("#campaignModal").modal("show");
          		
          		// Validate form
          		validateCampaignForm();
            },
            error:function(data,status,er) {
                if (data.status == 901) {
                    showSessionTimeout();
                } else {
                    alert("error: " + data + " status: " + status + " er: " + er);
                }
            }
        });
    });
	
	function validateCampaignForm(){
		var validated = 1;
		
		var campaignYear = $("#campaignYear").val().trim();
		var campaignStatus = $("#campaignStatus").val().trim();
		var campaignDescription = $("#campaignDescription").val().trim();

		if(campaignYear == "" || campaignYear.length != 4 || isNaN(campaignYear) === true) {
			$("#campaignYear").addClass("is-invalid");
			validated = 0;
		} else {
			$("#campaignYear").removeClass("is-invalid");
		}
		
		if(campaignStatus == "") {
			$("#campaignStatus").addClass("is-invalid");
			validated = 0;
		} else {
			$("#campaignStatus").removeClass("is-invalid");
		}
		
		if(campaignDescription == "") {
			$("#campaignDescription").addClass("is-invalid");
			validated = 0;
		} else {
			$("#campaignDescription").removeClass("is-invalid");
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