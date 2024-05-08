<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!doctype html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport"
	content="width=device-width, initial-scale=1, maximum-scale=1, shrink-to-fit=no">
<meta name="description" content="">
<meta name="author"
	content="Mark Otto, Jacob Thornton, and Bootstrap contributors">
<meta name="generator" content="Jekyll v3.8.5">
<title>FHM - Firehouse Manager</title>

<link rel="canonical"
	href="https://getbootstrap.com/docs/4.3/examples/dashboard/">

<!-- Bootstrap core CSS -->
<link rel="stylesheet"
	href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
	integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
	crossorigin="anonymous">
<link rel="stylesheet" type="text/css"
	href="//cdn.datatables.net/1.10.19/css/jquery.dataTables.min.css">

<link
	href="https://cdnjs.cloudflare.com/ajax/libs/open-iconic/1.1.1/font/css/open-iconic-bootstrap.css"
	rel="stylesheet">

<link rel="stylesheet"
	href="//code.jquery.com/ui/1.12.1/themes/base/jquery-ui.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap-datepicker/1.9.0/css/bootstrap-datepicker.css" />
	
	<script src="https://kit.fontawesome.com/82e885f270.js" crossorigin="anonymous"></script>

<style>
.bd-placeholder-img {
	font-size: 1.125rem;
	text-anchor: middle;
	-webkit-user-select: none;
	-moz-user-select: none;
	-ms-user-select: none;
	user-select: none;
}

@media ( min-width : 768px) {
	.bd-placeholder-img-lg {
		font-size: 3.5rem;
	}
}

</style>
<!-- Custom styles for this template -->
<link
	href="https://getbootstrap.com/docs/4.3/examples/dashboard/dashboard.css"
	rel="stylesheet">
</head>
<body style="background-color: #f4f4f4;">

	<div class="container">
		<div class="col-md-8 col-lg-6 col-xl-4 offset-md-2 offset-lg-3 offset-xl-4">
			<div class="col-12 text-center mt-5">
				<h3><i class="fas fa-database" style="color: orange"></i> FHM<span style="color:#B3B3B3;">4</span></h3>
				<p style="font-size: 0.85em; margin-top: -.85em; letter-spacing: .11em">Firehouse Manager</p>
			</div>
			<div class="card  mt-4">
				<div class="card-header">Login</div>
				<div class="card-body">
					<form:form action="AuthenticateUser" method="POST">
						<c:if test="${param.error == 1}"> 
							<div class="row">
								<div class="col-md">
									<div class="alert alert-danger bg-danger text-white" role="alert">
										<i class="fas fa-exclamation-triangle"></i> Invalid user name or password.
									</div>
								</div>
							</div>
						</c:if>
						<div class="form-group row">
							<div class="col-md">
								<label for="username">User Name</label>
								<input type="text" name="username" class="form-control form-control-sm" />
							</div>
						</div>
						<div class="form-group row">
							<div class="col-md">
								<label for="password">Password</label>
								<input type="password" name="password" class="form-control form-control-sm" />
							</div>
						</div>
						<div class="form-group row">
							<div class="col-md">
								<input type="submit" value="Login" class="btn btn-primary" />
							</div>
						</div>
					</form:form>
				</div>
			</div>
			<div class="col-12 text-center mt-5">
				Tracking ${stats.incidentCount} incidents and ${stats.staffMemberResponses} staff member responses since 2015.
			</div>
		</div>
	</div>
	
	<div style="display:none">LOGIN_PAGE_IDENTIFIER</div>
	
	<script src="https://code.jquery.com/jquery-3.4.1.min.js"
		integrity="sha256-CSXorXvZcTkaix6Yvo6HppcZGetbYMGWSFlBw8HfCJo="
		crossorigin="anonymous"></script>
	<script>
		window.jQuery
				|| document
						.write('<script src="/docs/4.3/assets/js/vendor/jquery.min.js"><\/script>')
	</script>
	<script src="https://getbootstrap.com/docs/4.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-xrRywqdh3PHs8keKZN+8zzc5TX0GRTLCcmivcbNJWm2rs5C8PRhcEn3czEjhAO9o" crossorigin="anonymous"></script>
	<script type="text/javascript" charset="utf8" src="https://cdn.jsdelivr.net/npm/jquery-validation@1.19.0/dist/jquery.validate.min.js"></script>
	<script src="https://cdnjs.cloudflare.com/ajax/libs/feather-icons/4.9.0/feather.min.js"></script>
	<script src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.7.3/Chart.min.js"></script>
	<script src="https://getbootstrap.com/docs/4.3/examples/dashboard/dashboard.js"></script>
	<script type="text/javascript" charset="utf8" src="https://cdn.datatables.net/1.10.19/js/jquery.dataTables.min.js"></script>

</body>
</html>