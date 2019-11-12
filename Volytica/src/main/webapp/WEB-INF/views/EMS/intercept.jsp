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
				<div class="col-md-4">
				col 1
				</div>
				<div class="col-md-4">
				col 2
				</div>
				<div class="col-md-4">
				col 3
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
		
	});
</script>