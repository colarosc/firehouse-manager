<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<%@ include file="../Template/header.html" %>
<%@ include file="../Template/leftnav.jsp" %>

	 <main role="main" class="col-md-9 ml-sm-auto col-lg-10 px-4">
		<div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
			<h1 class="h2">Intercept Invoice</h1>
			<div class="btn-toolbar mb-2 mb-md-0">
				<div class="btn-group mr-2">

				</div>
			</div>
		</div>
      		<div class="row">
				<div class="col-md-6">
					<table class="table table-striped table-sm table-hover" id="invoiceList" width="100%">
						<thead>
							<tr>
								<th>Invoice ID</th>
								<th>ALS Provider</th>
								<th>Total Due</th>
								<th>Paid Date</th>
								<th>Check Number</th>
							</tr>
						</thead>
						<tbody>
	
						</tbody>
					</table>
				</div>
			</div>
			<div class="row">
				<div class="col-md-12">
						<div class="card">
						<div class="card-header">Manage Intercept Invoice</div>
						<div class="card-body">
							<form id="manageInterceptInvoiceForm">
								<div class="form-row">
									<div class="form-group col-4">
										<label for="alsProvider">ALS Provider</label> 
										<input type="text" id="alsProvider" class="form-control form-control-sm" disabled />
									</div>
									<div class="form-group col-2">
										<label for="createdby">Created By</label> 
										<input type="text" id="createdby" class="form-control form-control-sm" disabled />
									</div>
									<div class="form-group col-2">
										<label for="created">Created</label> 
										<input type="text" id="created" class="form-control form-control-sm" disabled />
									</div>
									<div class="form-group col-2">
										<label for="updatedBy">Updated By</label> 
										<input type="text" id="updatedBy" class="form-control form-control-sm" disabled />
									</div>
									<div class="form-group col-2">
										<label for="updated">Updated</label> 
										<input type="text" id="updated" class="form-control form-control-sm" disabled />
									</div>
								</div>
								<div class="form-row">
									<div class="form-group col-2">
										<label for="invoiceNumber">Invoice #</label> 
										<input type="text" id="invoiceNumber" class="form-control form-control-sm" disabled />
									</div>
									
									<div class="form-group col-2">
										<label for="checkNumber">Check Number</label> 
										<input type="text" id="checkNumber" class="form-control form-control-sm" />
									</div>
									<div class="form-group col-2">
										<label for="checkAmount">Check Amount</label> 
										<input type="text" id="checkAmount" class="form-control form-control-sm" />
									</div>
									<div class="form-group col-2">
										<label for="paidDate">Paid Date</label> 
										<input type="text" id="paidDate" class="form-control form-control-sm" />
									</div>
									<div class="form-group col-md-2">
										<label for="saveInterceptInvoiceForm" style="color: #FFFFFF;">. </label>
										<button type="button" id="saveInterceptInvoiceForm" class="btn btn-sm btn-success btn-block">
											<i class="far fa-save"></i> Save
										</button>
									</div>
									<div class="form-group col-md-2">
										<label for="printInterceptInvoice" style="color: #FFFFFF;">. </label>
										<button type="button" id="printInterceptInvoice" class="btn btn-sm btn-secondary btn-block">
											<i class="fas fa-print"></i> Print
										</button>
									</div>
								</div>
							</form>
							<div class="row">
								<div class="col-md-12">
									<table class="table table-striped table-sm table-hover" id="invoiceList" width="100%">
										<thead>
											<tr>
												<th>Invoice ID</th>
												<th>ALS Provider</th>
												<th>Total Due</th>
												<th>Paid Date</th>
												<th>Check Number</th>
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

		// Date picker
		$("#paidDate").datepicker({
			format: 'mm/dd/yyyy',
			autoclose: true
		});
				
	});
</script>