<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<%@ include file="../Template/header.html" %>
<%@ include file="../Template/leftnav.jsp" %>

	 <main role="main" class="col-md-9 ml-sm-auto col-lg-10 px-4">
		<div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
			<h1 class="h2">ALS Intercept</h1>
			<div class="btn-toolbar mb-2 mb-md-0">
				<div class="btn-group mr-2">
					<form id="uploadInterceptInvoice">
						<input type="file" id="interceptInvoiceFile" class="form-control-file" />
					</form>
				</div>
			</div>
		</div>
      		<div class="row">
				<div class="col-md-6">
					<div class="card">
						<h5 class="card-header">Manage Intecept</h5>
						<div class="card-body">
							<div class="form-row">
								<div class="form-group col-6">
									<label for="">ALS Provider</label> 
									<select id="" class="form-control form-control-sm" disabled >
										<option></option>
										<option>Commonwealth Health EMS</option>
										<option>Pennsylvania Ambulance</option>
									</select>
								</div>
								<div class="form-group col-3">
									<label for="interceptDate">Intercept Date</label> 
									<input type="text" id="interceptDate" class="form-control form-control-sm" disabled />
								</div>
								<div class="form-group col-3">
									<label for="">Source ID</label> 
									<input type="text" id="" class="form-control form-control-sm" disabled />
								</div>
							</div>
							<div class="form-row">
								<div class="form-group col-6">
									<label for="">Patient Name</label> 
									<input type="text" id="" class="form-control form-control-sm" disabled />
								</div>
								<div class="form-group col-3">
									<label for="">PCR ID</label> 
									<input type="text" id="" class="form-control form-control-sm" disabled />
								</div>
								<div class="form-group col-3">
									<label for="">Inc. #</label> 
									<input type="text" id="" class="form-control form-control-sm" disabled />
								</div>
							</div>
							<div class="form-row">
								<div class="form-group col-3">
									<label for="">Fee</label> 
									<input type="text" id="" class="form-control form-control-sm" disabled />
								</div>
								<div class="form-group col-3">
									<label for="">Collected</label> 
									<input type="text" id="" class="form-control form-control-sm" disabled />
								</div>
								<div class="form-group col-3">
									<label for="">Net Revenue</label> 
									<input type="text" id="" class="form-control form-control-sm" disabled />
								</div>
							</div>
							<div class="form-row">
								<div class="form-group col-2">
									<button type="button" class="btn btn-primary btn-sm">Save</button>
								</div>
								<div class="form-group col-2">
									<button type="button" class="btn btn-danger btn-sm">Delete</button>
								</div>
								<div class="form-group col-2">
									<button type="button" class="btn btn-success btn-sm">Approve</button>
								</div>
								<div class="form-group col-2">
									<button type="button" class="btn btn-warning btn-sm">Search</button>
								</div>
								<div class="form-group col-2">
									<button type="button" class="btn btn-secondary btn-sm">Clear</button>
								</div>
								<div class="form-group col-2">
									<button type="button" class="btn btn-secondary btn-sm">Close</button>
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="col-md-6">
					<ul class="nav nav-tabs">
					  <li class="nav-item">
					  	<a class="nav-link active" id="unmatched-tab" data-toggle="tab" href="#unmatchedTab" role="tab" aria-controls="unmatched" aria-selected="true">Unmatched</a>
					  </li>
					  <li class="nav-item">
					  	<a class="nav-link" id="pending-tab" data-toggle="tab" href="#pendingTab" role="tab" aria-controls="pending" aria-selected="true">Pending</a>
					  </li>
					</ul>
					
					<div class="tab-content" id="myTabContent">
						<div class="tab-pane fade show active" id="unmatchedTab" role="tabpanel" aria-labelledby="unmatched-tab">
							<div class="row">
								<div class="col-md-12">
									<br />
									<table class="table table-striped table-sm table-hover" id="unmatchedList" width="100%">
										<thead>
											<tr>
												<th>ALS Provider</th>
												<th>Patient Name</th>
												<th>Intercept Date</th>
												<th>Intercept ID</th>
											</tr>
										</thead>
										<tbody>

										</tbody>
									</table>
								</div>
							</div>
						</div>
						<div class="tab-pane fade" id="pendingTab" role="tabpanel" aria-labelledby="pending-tab">
							<div class="row">
								<div class="col-md-12">
									<br />
									<table class="table table-striped table-sm table-hover" id="pendingList" width="100%">
										<thead>
											<tr>
												<th>ALS Provider</th>
												<th>Patient Name</th>
												<th>Intercept Date</th>
												<th>Intercept ID</th>
											</tr>
										</thead>
										<tbody>

										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
	
					
			<div class="row">
				<div class="col-md-12">
					<ul>
						<li>Upload intercept file</li>
						<li>match unmatched intercepts</li>
						<li>create new intercept invoice to be paid</li>
						<li>search previous invoices</li>
						<li>view intercept errors</li>
						<li>add refund</li>
						<li>delete intercept</li>
						<li>view intecepts by status</li>
						<li>outstanding intercept balance</li>
						<li></li>
						<li></li>
						<li></li>
						<li></li>
						<li></li>
						<li></li>
						<li></li>
					</ul>
				</div>
			</div>
 
    </main>


<%@ include file="../Template/footer.html" %>

<script>
	$(document).ready(function(){
		
		// Date picker
		$("#interceptDate").datepicker({
			format: 'mm/dd/yyyy',
			autoclose: true
		});
		
		// Initialize unmathced list table
		$("#unmatchedList").DataTable({
			"ajax": {
				"url": '/Volytica/EMS/GetIntercepts',
				"type": 'GET',
				"processing": true,
				"async": true,
				"data": function(d){
						
				},
				"dataSrc": ''
			},
			"order": [[0,"asc"]],
	 		"responsive": true,
	 		"createdRow": function (row, data, index) {
	        	$(row).attr('interceptId',data.interceptId);
				$(row).css('cursor','pointer');
	       	},
			"columns": [
				{ "data": "alsProvider", "orderable": true},
				{ "data": "patientName", "orderable": true},
	            { "data": "interceptDate", "orderable": true},
	            { "data": "externalSourceID", "orderable": true},
	          ]
		});
		
	});
</script>