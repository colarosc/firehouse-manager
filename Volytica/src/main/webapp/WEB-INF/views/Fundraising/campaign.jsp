<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<%@ include file="../Template/header.html" %>
<%@ include file="../Template/leftnav.html" %>

    <main role="main" class="col-md-9 ml-sm-auto col-lg-10 px-4">
      <div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
        <h1 class="h2">Campaigns</h1>
        <div class="btn-toolbar mb-2 mb-md-0">
          <div class="btn-group mr-2">
            <!-- <button type="button" class="btn btn-sm btn-outline-secondary">Share</button>
            <button type="button" class="btn btn-sm btn-outline-secondary">Export</button> -->
          </div>
          <button type="button" class="btn btn-sm btn-outline-secondary dropdown-toggle">
            <span data-feather="calendar"></span>
            Select Campaign...
          </button>
        </div>
      </div>
			<div class="row">
				<div class="col-xl">
					<button type="button" id="addCampaign" class="btn btn-success btn-sm">Add Campaign</button>	
				</div>
			</div>
			<br />
			<div class="row">
				<div class="col-xl">
				<table id="campaignList" class="table table-striped table-sm">
					<thead>
						<tr>
							<th>Campaign Year</th>
							<th>Description</th>
							<th>Status</th>
							<th>Collected</th>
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

		<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="campaignModal">
			<div class="modal-dialog">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title" id="campaignFormModal"></h5>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						<form modelAttribute="campaignForm" id="campaignForm" method="post">
							<div class="form-row">
								<div class="form-group col-6">
									 <label for="campaignYear">Campaign Year</label>
									 <input type="text" id="campaignYear" name="campaignYear" class="form-control form-control-sm" maxlength="4" size="4" />
								</div>
								<div class="form-group col-6">
									<label for="campaignStatus">Status</label>
								 	<select class="form-control form-control-sm" id="campaignStatus">
										<option value=""></option>
										<option value="Active">Active</option>
										<option value="Completed">Completed</option>
									</select>
								</div>
							</div>
							<div class="form-row">
								<div class="form-group col-12">
									<label for="campaignDescription">Campaign Description</label>
									<input type="text" id="campaignDescription" class="form-control form-control-sm" maxlength="2000" />
								</div>
							</div>
							<input type="hidden" id="campaignId" value="0" />
						</form>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary btn-sm"
							data-dismiss="modal">Close</button>
						<button id="deleteCampaign" type="button" class="btn btn-danger btn-sm">Delete</button>
						<button id="saveCampaign" type="button" class="btn btn-primary btn-sm">Save</button>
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
								 Are you sure you want to delete this campaign?
							</div>
						</div>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
						<button id="deleteCampaignConfirm" type="button" class="btn btn-danger btn-sm">Delete</button>
					</div>
				</div>
			</div>
		</div>



<%@ include file="../Template/footer.html" %>
	       
<script>
	// Set menu link as active
	$("#campaignsMenu").addClass("active");

	$(document).ready(function(){
		
		// Show cmapaign modal for add
		$("#addCampaign").click(function(){
			$("#deleteCampaign").hide();
			$("#campaignFormModal").text("Campaign - New");
			$("#campaignModal").modal("show");
			$("#campaignStatus").prop("disabled", true).val("Active");
			$("#campaignId").val("0");
			validateCampaignForm();
		});
		
		// Clear form modal on close
		$("#campaignModal").on("hidden.bs.modal", function(){
				$(this).find("form")[0].reset();
			}	
		);
		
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
	            url:'GetCampaign?campaignId=' + campaignId,
	            method: 'GET',
	            dataType: "json",
	            async: true,
	            success: function (response) {
	            	// Enable delete button
	            	$("#deleteCampaign").show();
	            	
	            	// Value form fields
	          		$('input[id="campaignYear"]').val(response.campaignYear);
	          		$('input[id="campaignDescription"]').val(response.campaignDescription);
	          		$('select[id="campaignStatus"]').val(response.campaignStatus);
	          		$('input[id="campaignId"]').val(response.campaignId);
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
</script>