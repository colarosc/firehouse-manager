<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ include file="../Template/header.html" %>
<%@ include file="../Template/leftnav.html" %>


    <main role="main" class="col-md-9 ml-sm-auto col-lg-10 px-4">
      <div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
        <h1 class="h2">Dashboard</h1>
        <div class="btn-toolbar mb-2 mb-md-0">
          <div class="btn-group mr-2">
            <!-- <button type="button" class="btn btn-sm btn-outline-secondary">Share</button>
            <button type="button" class="btn btn-sm btn-outline-secondary">Export</button> -->
          </div>
          <button type="button" class="btn btn-sm btn-outline-secondary dropdown-toggle">
            Select Campaign...
          </button>
        </div>
      </div>

			<div class="row">
				<div class="col-sm">
					<div class="card">
						<div class="card-header">Campaign History</div>
						<div class="card-body">
							<table id="campaignHistory" class="table table-striped table-sm">
							<thead>
								<tr>
									<th>Year</th>
									<th>Description</th>
									<th>Collected</th>
								</tr>
							</thead>
							<tbody>
							
							</tbody>
						</table>
						</div>
					</div>
				</div>
				<div class="col-sm">
					<div class="card">
						<div class="card-header">Current Campaign </div>
						<div class="card-body">
							<div class="row">
								<div class="col">Total:</div>
								<div class="col"></div>
							</div>
							<div class="row">
								<div class="col">Donor:</div>
								<div class="col"></div>
							</div>
							<div class="row">
								<div class="col">Mailings:</div>
								<div class="col"></div>
							</div>
						</div>
					</div>
				</div>
				<div class="col-sm">
					<div class="card">
						<div class="card-header">Current Mailing</div>
						<div class="card-body">
							<table class="table table-striped table-sm">
								<thead>
									<tr>
										<th>Col 1</th>
										<th>Col 2</th>
										<th>Col 3</th>
										<th>Col 4</th>
										<th>Col 5</th>
										<th>Col 6</th>
									</tr>
								</thead>
								<tbody>
									
								</tbody>
							</table>
						</div>
					</div>
				</div>
			</div>

<%@ include file="../Template/footer.html" %>

<script>

//Set menu link as active
$("#dashboardMenu").addClass("active");

$(document).ready(function(){
	//Populate list of campaigns
	$("#campaignHistory").dataTable({
			ajax: {
	            url: "Fundraising/GetCampaigns",
	            dataSrc: ""
				},
			order: [[0,"desc"]],
			responsive: true,
			createdRow: function (row, data, index) {
	    	$(row).attr('campaignDetail',data.campaignId);
			$(row).css('cursor','pointer');
	   	},
		columns: [
	        { "data": "campaignYear", "orderable": false},
	        { "data": "campaignDescription", "orderable": false},
	        { "data": "campaignTotal", "orderable": false}
	      ]
	});
});

</script>
