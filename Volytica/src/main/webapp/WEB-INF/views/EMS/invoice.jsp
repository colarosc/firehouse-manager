<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<%@ include file="../Template/header.html" %>
<%@ include file="../Template/leftnav.jsp" %>

	 <main role="main" class="col-lg-9 ml-sm-auto col-lg-10 px-4">
		<div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
			<h1 class="h2">Intercept Invoices</h1>
			<div class="btn-toolbar mb-2 mb-md-0">
				<div class="btn-group mr-2">

				</div>
			</div>
		</div>

      		<div class="row">
				<div class="col-lg-8">
					<table class="table table-striped table-sm table-hover" id="invoiceList" width="100%">
						<thead>
							<tr>
								<th>Invoice ID</th>
								<th>ALS Provider</th>
								<th>Total Due</th>
								<th>Check Amount</th>
								<th>Check Number</th>
								<th>Paid Date</th>
							</tr>
						</thead>
						<tbody>
	
						</tbody>
					</table>
				</div>
			</div>
			<br />
			<div class="row">
				<div class="col-lg-12">
						<div class="card">
						<div class="card-header">Invoice Detail</div>
						<div class="card-body">
							<form id="manageInterceptInvoiceForm">
								<div class="form-row">
									<div class="form-group col-lg-2">
										<label for="invoiceNumber">Invoice #</label> 
										<input type="text" id="invoiceNumber" class="form-control form-control-sm" disabled />
									</div>
									<div class="form-group col-lg-4">
										<label for="alsProvider">ALS Provider</label> 
										<input type="text" id="alsProvider" class="form-control form-control-sm" disabled />
									</div>
									<div class="form-group col-lg-3 col-xl-2">
										<label for="created">Created</label> 
										<input type="text" id="created" class="form-control form-control-sm" disabled />
									</div>
									<div class="form-group col-lg-3 col-xl-2">
										<label for="updated">Updated</label> 
										<input type="text" id="updated" class="form-control form-control-sm" disabled />
									</div>
									<div class="form-group col-lg-2">
										<label for="invoiceTotal">Total</label> 
										<input type="text" id="invoiceTotal" class="form-control form-control-sm" disabled />
									</div>
									<div class="form-group col-lg-2">
										<label for="checkAmount">Check Amount</label> 
										<input type="text" id="checkAmount" class="form-control form-control-sm" />
									</div>
									<div class="form-group col-lg-2">
										<label for="checkNumber">Check Number</label> 
										<input type="text" id="checkNumber" class="form-control form-control-sm" />
									</div>
									<div class="form-group col-lg-3 col-xl-2">
										<label for="paidDate">Paid Date</label> 
										<input type="text" id="paidDate" readonly="readonly" class="form-control form-control-sm" />
									</div>
									<div class="form-group col-lg-1">
										<label for="saveInterceptInvoiceForm" style="color: #FFFFFF;">. </label>
										<button type="button" id="saveInterceptInvoiceForm" class="btn btn-sm btn-success btn-block" disabled >
											Save
										</button>
									</div>
									<div class="form-group col-lg-1">
										<label for="printInterceptInvoice" style="color: #FFFFFF;">. </label>
										<button type="button" id="printInterceptInvoice" class="btn btn-sm btn-secondary btn-block" disabled >
											Print
										</button>
									</div>
								</div>
								<input type="hidden" id="interceptInvoiceId" value="-1" />
							</form>
							<div class="row">
								<div class="col-lg-12">
									<table class="table table-striped table-sm table-hover" id="interceptList" width="100%">
										<thead>
											<tr>
												<th>Date</th>
												<th>Intercept ID</th>
												<th>Patient Name</th>
												<th>Charge</th>
												<th>PCR ID</th>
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
						
    </main>


<%@ include file="../Template/footer.html" %>

<script>
	$(document).ready(function(){
		
		$("#manageInterceptInvoiceForm").keyup(function(){
			if(event.keyCode === 13){
				$("#saveInterceptInvoiceForm").click();
			}
		});

		// Date picker
		$("#paidDate").datepicker({
			format: 'mm/dd/yyyy',
			autoclose: true
		});
		
		// Populate invoice detail header and table
		$("#invoiceList tbody").on("click","tr",function(){
			var interceptInvoiceId = $(this).attr("interceptinvoiceid");
			
			loadInvoiceDetail(interceptInvoiceId);
			loadPaymentTable(interceptInvoiceId);
		});
		
		// Save intercept changes and refresh list
		$("#saveInterceptInvoiceForm").click(function(){
			var validated = validateInteceptInvoiceForm();
			
			if(validated == 1) {
				saveInterceptInvoice();
			}
		});
		
		// Print invoice
		$("#printInterceptInvoice").click(function(){
			open("/Volytica/EMS/PrintInterceptInvoice?interceptInvoiceId=" + $("#interceptInvoiceId").val()).print(); return false;
		});
		
		// Initialize invoice list
		$("#invoiceList").DataTable({
			ajax : {
				url : "/Volytica/EMS/GetInterceptInvoices",
				dataSrc : ""
			},
			order : [ [ 0, "desc" ] ],
			responsive : true,
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			createdRow: function (row, data, index) {
				$(row).attr('interceptInvoiceId',data.interceptInvoiceId);
				$(row).css('cursor','pointer');
	       	},
			columns : [ {
				data : "invoiceNumber",
				orderable : true
			}, {
				data : "alsProvider",
				orderable : true
			}, {
				data : "invoiceTotal",
				orderable : true
			},{
				data : "paidAmount",
				orderable : true
			},{
				data : "checkNumber",
				orderable : true
			},{
				data : "paidDate",
				orderable : true
			}  ]
		});
		
		// Initialize intercept payment table
		$("#interceptList").DataTable({
			ajax : {
				url : "/Volytica/EMS/GetInterceptPayments",
				dataSrc : "",
				data: function(d){
					d.interceptInvoiceId = $("#interceptInvoiceId").val();
				}
			},
			order : [ [ 0, "desc" ] ],
			responsive : true,
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			paging: false,
			
			columns : [ {
				data : "interceptDate",
				orderable : true
			}, {
				data : "externalSourceId",
				orderable : true
			}, {
				data : "patientName",
				orderable : true
			}, {
				data : "payment",
				orderable : true
			},{
				data : "externalPcrId",
				orderable : true
			}  ]
		});
		
		// Load invoice payment table
		function loadPaymentTable(interceptInvoiceId) {
			$("#interceptList").DataTable().ajax.reload();
		}
		
		// Populate invoice detail and intercept list
		function loadInvoiceDetail(interceptInvoiceId){
			// Populate header detail
			$.ajax({
	            url:"/Volytica/EMS/GetInterceptInvoices",
	            data: { 
	            	"interceptInvoiceId": interceptInvoiceId
	            },
	            method: 'GET',
	            async: false,
	            success: function (response) {
	            	$("#alsProvider").val(response[0].alsProvider);
	            	$("#created").val(response[0].created);
	            	$("#invoiceTotal").val(response[0].invoiceTotal);
	            	$("#updated").val(response[0].updated);
	            	$("#invoiceNumber").val(response[0].invoiceNumber);
	            	$("#checkNumber").val(response[0].checkNumber);
	            	$("#checkAmount").val(response[0].paidAmount);
	            	$("#paidDate").val(response[0].paidDate);
	            	$("#interceptInvoiceId").val(response[0].interceptInvoiceId);
	            	$("#saveInterceptInvoiceForm, #printInterceptInvoice").removeAttr("disabled");
	            },
	            error:function(data,status,er) {
	                alert("Unable to get intercept invoice details.");
	            }
			});
		}
		
		// Save intercept invoive detail
		function saveInterceptInvoice() {
			$.ajax({
	            url:"/Volytica/EMS/SaveInterceptInvoice",
	            data: { 
	            	"interceptInvoiceId": $("#interceptInvoiceId").val(),
	            	"paidDate": $("#paidDate").val(),
	            	"paidAmount": $("#checkAmount").val().replace("$","").replace(",",""),
	            	"checkNumber": $("#checkNumber").val()
	            },
	            method: 'POST',
	            async: false,
	            success: function (response) {
	            	if(response.returnCode == 0) {
	            		$("#invoiceList").DataTable().ajax.reload();
	            		loadInvoiceDetail($("#interceptInvoiceId").val());
	            	} else {
	            		alert(response.returnMessage);
	            	}
	            },
	            error:function(data,status,er) {
	                alert("Unable to save invoice details.");
	            }
			});
		}
		
		// Validate form fields
		function validateInteceptInvoiceForm(){
			var validated = 1;
			
			var interceptInvoiceId = $("#interceptInvoiceId").val();
			var checkAmount = $("#checkAmount").val();
			var paidDate = $("#paidDate").val();
			var checkNumber = $("#checkNumber").val();
			
			if(!interceptInvoiceId) {
				alert("Invalid invoice number!");
				validated = 0;
			}
			
			if(isNaN(Date.parse(paidDate))) {
				$("#paidDate").addClass("is-invalid");
				validated = 0;
			} else {
				$("#paidDate").removeClass("is-invalid");
			}
			
			if(!checkAmount.trim()) {
				$("#checkAmount").addClass("is-invalid");
				validated = 0;
			} else {
				$("#checkAmount").removeClass("is-invalid");
			}
			
			if(!checkNumber.trim()) {
				$("#checkNumber").addClass("is-invalid");
				validated = 0;
			} else {
				$("#checkNumber").removeClass("is-invalid");
			}

			return validated;
		}
				
	});
</script>