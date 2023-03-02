<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>

<t:default>
	<jsp:attribute name="title">
		Home
	</jsp:attribute>

	<jsp:attribute name="content">
		<div class="row">
				<sec:authorize access="hasAnyRole('ROLE_ACTIVITY_READ','ROLE_ACTIVITY_WRITE')">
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
				</sec:authorize>
				<sec:authorize access="hasRole('ROLE_EMS_READ')">
					<a href="EMS" class="col-6 col-sm-6 col-md-4 col-lg-3 col-xl-2 pb-4">
						<div class="card bg-light">
							<div class="card-body">
								<h1 class="card-title text-center">
									<i class="fas fa-ambulance"></i>
								</h1>
								<h5 class="card-text text-center">EMS</h5>
							</div>
						</div>
					</a> 
				</sec:authorize>
				<sec:authorize access="hasRole('ROLE_FUNDRAISING_READ')">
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
				<sec:authorize access="hasAnyRole('ROLE_STAFF_READ','ROLE_STATION_ADMIN')">
					<a href="Staff" class="col-6 col-sm-6 col-md-4 col-lg-3 col-xl-2 pb-4">
						<div class="card bg-light">
							<div class="card-body">
								<h1 class="card-title text-center">
									<i class="fas fa-user"></i>
								</h1>
								<h5 class="card-text text-center">Staff</h5>
							</div>
						</div>
					</a>
				</sec:authorize>
				<sec:authorize access="hasAnyRole('ROLE_STATION_ADMIN')">
					<a href="Settings" class="col-6 col-sm-6 col-md-4 col-lg-3 col-xl-2 pb-4">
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
	</jsp:attribute>
</t:default>

<script>
	$(document).ready(function() {

	});
</script>