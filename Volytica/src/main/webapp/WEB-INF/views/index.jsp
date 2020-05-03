<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<%@ include file="Template/header.html"%>
<%@ include file="Template/leftnav.jsp"%>

<main role="main" class="col-md-10 ml-sm-auto col-lg-10 px-4">
<div
	class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
	<h1 class="h2">Home</h1>
	<div class="btn-toolbar mb-2 mb-md-0">
		<div class="btn-group mr-2">
			<!-- <button type="button" class="btn btn-sm btn-outline-secondary">Share</button>
            <button type="button" class="btn btn-sm btn-outline-secondary">Export</button> -->
		</div>
	</div>
</div>
<div class="row">
	<a href="Activity" class="col-6 col-sm-6 col-md-4 col-lg-3 col-xl-2 pb-4">
		<div class="card bg-light">
			<div class="card-body">
				<h1 class="card-title text-center">
					<i class="fas fa-fire"></i>
				</h1>
				<h5 class="card-text text-center">Activity</h5>
			</div>
		</div>
	
	
	</a>
	<sec:authorize access="hasRole('ROLE_EMS_ADMIN')">
	<a href="EMS" class="col-6 col-sm-6 col-md-4 col-lg-3 col-xl-2 pb-4">
		<div class="card bg-light">
			<div class="card-body">
				<h1 class="card-title text-center">
					<i class="fas fa-ambulance"></i>
				</h1>
				<h5 class="card-text text-center">EMS</h5>
			</div>
		</div>
	
	
	</a> </sec:authorize>
	<sec:authorize access="hasRole('ROLE_FUNDRAISING_ADMIN')">
	<a href="Fundraising" class="col-6 col-sm-6 col-md-4 col-lg-3 col-xl-2 pb-4">
		<div class="card bg-light">
			<div class="card-body">
				<h1 class="card-title text-center">
					<i class="fas fa-hand-holding-usd"></i>
				</h1>
				<h5 class="card-text text-center">Fundraising</h5>
			</div>
		</div>
	
	</a> 
	</sec:authorize>

	<sec:authorize access="hasRole('ROLE_ADMIN')">
	<a href="#" class="col-6 col-sm-6 col-md-4 col-lg-3 col-xl-2 pb-4">
		<div class="card bg-light">
			<div class="card-body">
				<h1 class="card-title text-center">
					<i class="fas fa-cogs"></i>
				</h1>
				<h5 class="card-text text-center">Settings</h5>
			</div>
	</div>
</a>
</sec:authorize>
</div>
</main>
</div>
</div>

<%@ include file="Template/footer.html"%>

<script>
	$(document).ready(function() {

	});
</script>