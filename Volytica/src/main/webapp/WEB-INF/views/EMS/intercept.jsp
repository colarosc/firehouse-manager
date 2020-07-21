<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>

<t:default>

	<jsp:attribute name="title">
		Intercept Fees
	</jsp:attribute>
	
	<jsp:attribute name="buttonGroup">
		<form id="uploadInterceptInvoice" method="POST" action="UploadInterceptFile" enctype="multipart/form-data" >
			<div class="form-row align-items-center">
				<div class="col-auto">
				<select id="uploadAlsProvider" name="interceptImportSettingsId" class="form-control form-control-sm">
					<option></option>
					<c:forEach items="${interceptProviders}" var="provider">
						<option value="${provider.interceptImportSettingsId}">${provider.alsProvider} - ${provider.externalSourceSystem}</option>
					</c:forEach>
				</select>
				</div>
				<div class="col-auto">
					<input type="file" id="interceptInvoiceFile" name="interceptInvoiceFile" class="form-control-file" style="border: 1px;"/>
				</div>
				<div class="col-auto">
					<input type="submit" id="upload" value="upload"/>
				</div>
			</div>
		</form>
	</jsp:attribute>	

	<jsp:attribute name="content">
      		<div class="row">
				<div class="col-lg-6">
					<div class="card">
						<div class="card-header">Manage Intercept</div>
						<div class="card-body">
							<form id="manageInterceptForm">
								<div class="form-row">
									<div class="form-group col-lg-6">
										<label for="alsProvider">ALS Provider</label> 
										<select id="alsProvider" name="alsProvider" class="form-control form-control-sm" disabled >
											<option></option>
											<option value="Commonwealth Health EMS">Commonwealth Health EMS</option>
											<option value="Pennsylvania Ambulance">Pennsylvania Ambulance</option>
										</select>
									</div>
									<div class="form-group col-lg-3">
										<label for="interceptDate">Intercept Date</label> 
										<input type="text" id="interceptDate" class="form-control form-control-sm" disabled />
									</div>
									<div class="form-group col-lg-3">
										<label for="externalInterceptId">Source ID</label> 
										<input type="text" id="externalInterceptId" class="form-control form-control-sm" disabled />
									</div>
								</div>
								<div class="form-row">
									<div class="form-group col-lg-6">
										<label for="patientName">Patient Name</label> 
										<input type="text" id="patientName" class="form-control form-control-sm" disabled />
									</div>
									<div class="form-group col-lg-3">
										<label for="externalPcrId">PCR ID <a href="#"><span class="badge badge-secondary" id="matchSuggestion"><span class="oi oi-magnifying-glass"></span></span></a></label> 
										<input type="text" id="externalPcrId" class="form-control form-control-sm" disabled />
									</div>
									<div class="form-group col-lg-3">
										<label for="emsIncidentNumber">Inc. #</label> 
										<input type="text" id="emsIncidentNumber" class="form-control form-control-sm" disabled />
									</div>
								</div>
								<div class="form-row">
									<div class="form-group col-lg-3">
										<label for="charge">Fee</label> 
										<input type="text" id="charge" class="form-control form-control-sm" disabled />
									</div>
									<div class="form-group col-lg-3">
										<label for="claimsPayment">Collected</label> 
										<input type="text" id="claimsPayment" class="form-control form-control-sm" disabled />
									</div>
									<div class="form-group col-lg-3">
										<label for="approvePayment" style="color: #FFFFFF">Approve</label>
										<button type="button" id="approvePayment" class="btn btn-success btn-sm btn-block" hidden disabled ><i class="fas fa-check"></i> Approve Payment</button>
									</div>
								</div>
								<div class="form-row">
									<div class="form-group col-lg-3">
										<button type="button" id="unassignIntercept" class="btn btn-warning btn-sm btn-block" hidden disabled ><i class="fas fa-undo"></i> Unassign</button>
									</div>
									<div class="form-group col-lg-3">
										<button type="button" id="deleteIntercept" class="btn btn-danger btn-sm btn-block" hidden disabled ><i class="far fa-trash-alt"></i> Delete</button>
									</div>
									<div class="form-group col-lg-3">
										<button type="button" id="clearIntercept" class="btn btn-secondary btn-sm btn-block" hidden ><i class="fas fa-ban"></i> Clear</button>
									</div>
								</div>
								<input type="hidden" id="interceptId" />
								<input type="hidden" id="pcrId" />
							</form>
						</div>
					</div>
				</div>
				<div class="col-lg-6">
					<ul class="nav nav-tabs">
					  <li class="nav-item">
					  	<a class="nav-link active" id="unmatched-tab" data-toggle="tab" href="#unmatchedTab" role="tab" aria-controls="unmatched" aria-selected="true">Unmatched</a>
					  </li>
					  <li class="nav-item">
					  	<a class="nav-link" id="pending-tab" data-toggle="tab" href="#pendingTab" role="tab" aria-controls="pending" aria-selected="true">Pending</a>
					  </li>
					  <li class="nav-item">
					  	<a class="nav-link" id="readyForPayment-tab" data-toggle="tab" href="#readyForPaymentTab" role="tab" aria-controls="readyForPayment" aria-selected="true">Ready for Payment</a>
					  </li>
					</ul>
					
					<div class="tab-content" id="myTabContent">
						<div class="tab-pane fade show active" id="unmatchedTab" role="tabpanel" aria-labelledby="unmatched-tab">
							<div class="row">
								<div class="col-lg-12">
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
							<br />
							<div class="row">
								<div class="col-lg-3">
									<button type="button" id="processIntercepts" class="btn btn-success btn-sm btn-block"><i class="fas fa-check" aria-hidden="true"></i> Auto Approve</button>
								</div>
							</div>
							<div class="row">
								<div class="col-lg-12">
									<br />
									<table class="table table-striped table-sm table-hover	" id="pendingList" width="100%">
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
						<div class="tab-pane fade" id="readyForPaymentTab" role="tabpanel" aria-labelledby="readyForpayment-tab">
							<br />
							<div class="row">
								<div class="col-lg-3">
									<button type="button" id="addToInvoice" class="btn btn-success btn-sm btn-block"><i class="fas fa-file-invoice" aria-hidden="true"></i> Add to Invoice</button>
								</div>
							</div>
							<div class="row">
								<div class="col-lg-12">
									<br />
									<table class="table table-striped table-sm table-hover	" id="readyForPaymentList" width="100%">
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
	
		<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="incidentMatchListModal">
			<div class="modal-dialog  modal-lg">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">Suggested Incident Match List</h5>
						<button type="button" class="close" data-dismiss="modal" aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
						<div class="modal-body">
						<form id="pcrSearchForm">
							<div class="form-row">
								<div class="form-group col-4">
									<label for="firstName">First Name</label> 
									<input type="text" id="firstName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-3">
									<label for="lastName">Last Name</label> 
									<input type="text" id="lastName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-3">
									<label for="searchSuggestion" style="color: #FFFFFF">. </label><br />
									<button type="button" id="searchSuggestion" class="btn btn-primary btn-sm"><span class="oi oi-magnifying-glass"></span> Search</button>
								</div>
							</div>
						</form>
						<div class="form-row">
							<div class="form-group col-lg-4">
								<label for="patientName">Patient Name</label> 
								<input type="text" id="patientName" class="form-control form-control-sm" disabled />
							</div>
							<div class="form-group col-lg-3">
								<label for="interceptDate">Intercept Date</label> 
								<input type="text" id="interceptDate" class="form-control form-control-sm" disabled />
							</div>
							<div class="form-group col-lg-5">
								<label for="alsProvider">ALS Provider</label> 
								<input type="text" id="alsProvider" class="form-control form-control-sm" disabled />
							</div>
						</div>
						<table id="incidentMatchList" class="table table-striped table-sm table-hover">
							<thead>
								<tr>
									<th>Inc. #</th>
									<th>Incident Date</th>
									<th>Name</th>
									<th>PCR ID</th>
									<th>ALS Provider</th>
								</tr>
							</thead>
							<tbody>
							
							</tbody>
						</table>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal"><span class="oi oi-circle-x"></span> Cancel</button>
						<button type="button" id="assignPcr" class="btn btn-primary btn-sm"><i class="far fa-save"></i> Select</button>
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
								 Are you sure you want to delete this intercept charge?
							</div>
						</div>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
						<button id="deleteInterceptConfirm" type="button" class="btn btn-danger btn-sm">Delete</button>
					</div>
				</div>
			</div>
		</div>
		
		<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="confirmUnassignInterceptModal">
			<div class="modal-dialog  modal-sm">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">Confirm Unassign</h5>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						<div class="form-row">
							<div class="col text-center">
								 Are you sure you want to unassign this PCR?
							</div>
						</div>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
						<button id="unassignInterceptConfirm" type="button" class="btn btn-danger btn-sm">Unassign</button>
					</div>
				</div>
			</div>
		</div>
		
		<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="confirmPaymentOverrideModal">
			<div class="modal-dialog">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">Confirm Payment Override</h5>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						<div class="form-row">
							<div class="col text-center">
								 Are you sure you want to authorize payment for this intercept?
							</div>
						</div>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
						<button id="paymentOverrideConfirm" type="button" class="btn btn-danger btn-sm">Allow</button>
					</div>
				</div>
			</div>
		</div>
	</jsp:attribute>
</t:default>

<script>
	$(document).ready(function(){
		
		// Intialize tooltips
		$('[data-toggle="tooltip"]').tooltip();
		
		// Highlight suggested incident match
		$("#incidentMatchList tbody").on("click", "tr", function() {

		    var selected = $(this).hasClass("table-primary");
		    
		    $("#incidentMatchList tr").removeClass("table-primary");
		    
		    if(!selected) {
		    	$(this).addClass("table-primary");
		    }
		});
		
		// Highlight clicked row
		$("#unmatchedList tbody, #pendingList tbody, #readyForPaymentList tbody").on("click", "tr", function() {

		    var selected = $(this).hasClass("table-primary");
		    
		    $("#unmatchedList tr, #pendingList tr, #readyForPaymentList tr").removeClass("table-primary");
		    
		    if(!selected) {
		    	$(this).addClass("table-primary");
		    }
		});
		
		// Clear manage intercept form
		$("#clearIntercept").click(function(){
			clearInterceptForm();
		});
		
		// Assign PCR to intercept
		$("#assignPcr").click(function(){
			var interceptId = $("#interceptId").val();
			var pcrId = $("#incidentMatchList .table-primary").attr("pcrid");

			if(pcrId.trim() == '' || interceptId.trim() == '') {
				alert("Unable to assign PCR to intercept.");
			} else {
				$("#pcrId").val($(".table-primary").attr("pcrid"));
				assignIntercept(interceptId, pcrId);
				loadInterceptForm(interceptId);
			}
        });
		
		// Unassign PCR from intercept
		$("#unassignIntercept").click(function(){
			$("#confirmUnassignInterceptModal").modal("show");
        });
		
		// Unassign PCR from intercept confirm
		$("#unassignInterceptConfirm").click(function(){
			unassignIntercept($("#interceptId").val());
			$("#confirmUnassignInterceptModal").modal("hide");
        });
		
		// Delete intercept
		$("#deleteIntercept").click(function(){
			$("#confirmDeleteModal").modal("show");
        });
		
		// Delete intercept confirm
		$("#deleteInterceptConfirm").click(function(){
			deleteIntercept($("#interceptId").val());
		});
		
		// Approve payment override
		$("#approvePayment").click(function(){
			$("#confirmPaymentOverrideModal").modal("show");
        });
		
		// Approve payment override confirm
		$("#paymentOverrideConfirm").click(function(){
			paymentOverride($("#interceptId").val());
			$("#confirmPaymentOverrideModal").modal("hide");
		});
		
		// Search for PCRs to assign by name
		$("#searchSuggestion").click(function(){
			searchPcr($("#firstName").val(), $("#lastName").val());
		});
		
		// Approve intercepts
		$("#processIntercepts").click(function(){
			autoApprove();
		});
		
		// Create invoice and add intercepts
		$("#addToInvoice").click(function(){
			addToInvoice();
		});
		
		// Validate upload form
		$("#uploadInterceptInvoice").submit(function(event){
			validateUpload(event);
		});
		
		// Initialize unmathced list table
		$("#unmatchedList").DataTable({
			"ajax": {
				"url": '/Volytica/EMS/GetInterceptStatusList/Unmatched',
				"type": 'GET',
				"processing": true,
				"async": true,
				"data": function(d){
						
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
		
		// Initialize pending list table
		$("#pendingList").DataTable({
			"ajax": {
				"url": '/Volytica/EMS/GetInterceptStatusList/Pending',
				"type": 'GET',
				"processing": true,
				"async": true,
				"data": function(d){
						
				},
				"dataSrc": ''
			},
			"order": [[0,"asc"]],
	 		"responsive": true,
	 		"processing": true,
	        "language": {

	            "processing": '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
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
		
		// Initialize ready for payment list table
		$("#readyForPaymentList").DataTable({
			"ajax": {
				"url": '/Volytica/EMS/GetInterceptStatusList/ReadyForPayment',
				"type": 'GET',
				"processing": true,
				"async": true,
				"data": function(d){
						
				},
				"dataSrc": ''
			},
			"order": [[0,"asc"]],
	 		"responsive": true,
	 		"processing": true,
	        "language": {

	            "processing": '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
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
		
		// Populate modify form
		$("#unmatchedList tbody, #pendingList tbody, #readyForPaymentList tbody").on( 'click', 'tr', function() {
			loadInterceptForm($(this).attr("interceptid"));
		});
		
		// Load suggested match modal
		$("#matchSuggestion").click(function(){
			var interceptDate = $("#interceptDate").val();

			if(interceptDate != "") {
				$.ajax({
		            url:"/Volytica/EMS/GetPossibleInterceptPCRMatch",
		            data: { "interceptDate": $("#interceptDate").val() },
		            method: 'GET',
		            dataType: "json",
		            async: false,
		            success: function (response) {
		            	var list = "";
		            	
		            	$.each(response, function(i, item){
		            		list += "<tr pcrid=\"" + item.pcrId + "\"><td>" + item.emsIncidentNumber + "</td><td>" + item.incidentDate + "</td><td>" + item.patientName + "</td><td>" + item.externalSourceId + "</td><td>" + item.als + "</td></tr>";
		            	});
		            	
		            	$("#incidentMatchList tbody").html(list);
		            	
						$("#incidentMatchListModal").modal("show");
		            },
		            error:function(data,status,er) {
		                alert("Unable to load match suggestion list.");
		            }
		        });
			}
		});
		
		// Assign PCR to intercept
		function assignIntercept(interceptId, pcrId){
			$.ajax({
	            url:"/Volytica/EMS/AssignPCRtoIntercept",
	            data: { 
	            	"interceptId": interceptId,
	            	"pcrId": pcrId
	            },
	            method: 'POST',
	            async: false,
	            success: function (response) {
	            	if(response.returnCode == 0) {
		            	reloadInterceptStatusList();
		            	$("#assignIntercept").attr("disabled");
		            	$("#incidentMatchListModal").modal("hide");
	            	} else {
	            		alert(response.returnMessage);
	            	}
	            },
	            error:function(data,status,er) {
	                alert("Unable to save intercept.");
	            }
			});
		}
		
		// Unassign PCR from intercept
		function unassignIntercept(interceptId){
			$.ajax({
	            url:"/Volytica/EMS/UnassignPCRFromIntercept",
	            data: { 
	            	"interceptId": interceptId
	            },
	            method: 'POST',
	            async: false,
	            success: function (response) {
	            	reloadInterceptStatusList();
	            	loadInterceptForm(interceptId);
	            	$("#assignIntercept").attr("disabled","");
	            },
	            error:function(data,status,er) {
	                alert("Unable to save intercept.");
	            }
			});
		}
		
		// Delete intercept
		function deleteIntercept(interceptId){
			$.ajax({
	            url:"/Volytica/EMS/DeleteIntercept",
	            data: { 
	            	"interceptId": interceptId
	            },
	            method: 'POST',
	            async: false,
	            success: function (response) {
	            	if(response.returnCode == 0) {
		            	reloadInterceptStatusList();
		            	clearInterceptForm();
		            	$("#confirmDeleteModal").modal("hide");
	            	} else {
	            		alert(response.returnMessage);
	            	}
	            },
	            error:function(data,status,er) {
	                alert("Unable to delete intercept.");
	            }
			});
		}
		
		// Load manage intercept form
		function loadInterceptForm(interceptId){
			$.ajax({
	            url:'/Volytica/EMS/GetIntercepts',
	            data: { "interceptId": interceptId },
	            method: 'GET',
	            dataType: "json",
	            async: false,
	            success: function (response) {
	            	
	            			            	
	            	// Value form fields
	            	$('select[id="alsProvider"]').val(response[0].alsProvider);
	            	$('input[id="alsProvider"]').val(response[0].alsProvider);
	            	$('input[id="interceptDate"]').val(response[0].interceptDate);
	            	$('input[id="externalInterceptId"]').val(response[0].externalSourceID);
	            	$('input[id="patientName"]').val(response[0].patientName);
	            	$('input[id="externalPcrId"]').val(response[0].externalPcrId);
	            	$('input[id="emsIncidentNumber"]').val(response[0].emsIncidentNumber);
	            	$('input[id="charge"]').val(response[0].charge);
	            	$('input[id="claimsPayment"]').val(response[0].claimsPayment);
	            	$('input[id="interceptId"]').val(response[0].interceptId);
	            	$('input[id="pcrId"]').val(response[0].pcrId);
	            	
	            	// Enable buttons
	            	$("#assignIntercept, #unassignIntercept, #deleteIntercept, #approvePayment, #clearIntercept").removeAttr("hidden");
	            	$("#deleteIntercept").removeAttr("disabled");

	            	if(!!response[0].pcrId) {
	            		$("#unassignIntercept, #approvePayment").removeAttr("disabled");
	            	} else {
	            		//disable buttons
	            		$("#unassignIntercept, #approvePayment").attr("disabled","");
	            		// Open search modal
	            		$("#matchSuggestion").click();
	            	}
	            	
	            	if(response[0].isPaid == 1) {
	            		$("#unassignIntercept, #approvePayment").attr("disabled","");
	            	}
	            },
	            error:function(data,status,er) {
	                alert("Unable to load intercept details.");
	            }
	        });
		}
		
		// Clear intercept form
		function clearInterceptForm(){
			$("#manageInterceptForm")[0].reset();
			$("#assignIntercept, #unassignIntercept, #deleteIntercept, #approvePayment, #clearIntercept").attr("hidden","");
		}
		
		// Reload intercept status lists
		function reloadInterceptStatusList(){
			$('#unmatchedList, #pendingList, #readyForPaymentList').DataTable().ajax.reload();
		}
		
		function searchPcr(firstName, lastName){
			$.ajax({
	            url:'/Volytica/EMS/GetPCRs',
	            data: { 
	            	"firstName": firstName,
	            	"lastName": lastName
	            },
	            method: 'GET',
	            dataType: "json",
	            async: false,
	            success: function (response) {
	            	var list = "";
	            	
	            	$.each(response, function(i, item){
	            		list += "<tr pcrid=\"" + item.pcrId + "\"><td>" + item.emsIncidentNumber + "</td><td>" + item.incidentDate + "</td><td>" + item.patientName + "</td><td>" + item.externalSourceId + "</td><td>" + item.als + "</td></tr>";
	            	});
	            	
	            	$("#incidentMatchList tbody").html(list);
	            },
	            error:function(data,status,er) {
	                alert("Unable to load PCR list.");
	            }
	        });
		}
		
		// Process intercepts ready for payment and generate invoice
		function processInterceptPayment(){
			$.ajax({
	            url:'/Volytica/EMS/ProcessInterceptPayment',
	            method: 'POST',
	            async: false,
	            success: function (response) {
	            	
	            },
	            error:function(data,status,er) {
	                alert("Unable to process intercepts for payment.");
	            }
	        });
		}
		
		// Set payment override flag
		function paymentOverride(interceptId){
			$.ajax({
	            url:'/Volytica/EMS/ApprovePaymentOverride',
	            data: { 
	            	"interceptId": interceptId 
	            },
	            method: 'POST',
	            async: false,
	            success: function (response) {
	            	reloadInterceptStatusList();
	            },
	            error:function(data,status,er) {
	                alert("Unable to apply payment override.");
	            }
	        });
		}
		
		// Auto approve qualified intercepts
		function autoApprove(){
			$.ajax({
	            url:'/Volytica/EMS/AutoApprovePayments',
	            method: 'POST',
	            async: false,
	            success: function (response) {
	            	reloadInterceptStatusList();
	            },
	            error:function(data,status,er) {
	                alert("Unable to approve intercept payments.");
	            }
	        });
		}
		
		// Assign intercepts ready for payment to invoice
		function addToInvoice(){
			$.ajax({
	            url:'/Volytica/EMS/ProcessApprovedIntercepts',
	            method: 'POST',
	            async: false,
	            success: function (response) {
	            	reloadInterceptStatusList();
	            },
	            error:function(data,status,er) {
	                alert("Unable create invoice and assign intercepts.");
	            }
	        });
		}
		
		// Validate upload form
		function validateUpload(event){
			var provider = $("#uploadAlsProvider").val();
			var file = $("#interceptInvoiceFile").val();
			var isValid = 1;

			if(provider.trim() == ""){
				$("#uploadAlsProvider").addClass("is-invalid");
				isValid = 0;
			} else {
				$("#uploadAlsProvider").removeClass("is-invalid");
			}
			
			if(file.trim() == ""){
				alert("Please select a file to upload.");
				isValid = 0;
			}

			if(isValid == 0){
				event.prevenDefault();
			}
		};
	});
</script>