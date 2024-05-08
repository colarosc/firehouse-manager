<%@tag description="Overall Page template" pageEncoding="UTF-8"%>
<%@attribute name="title" fragment="true"%>
<%@attribute name="buttonGroup" fragment="true"%>
<%@attribute name="content" fragment="true"%>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>

<!doctype html>
<html lang="en">
	<head>
		<meta charset="utf-8">
		<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, shrink-to-fit=no">
		<meta name="description" content="">

		<link rel="icon" href="${pageContext.request.contextPath}/resources/images/favicon.ico">
		
		<title>FHM - Firehouse Manager</title>
		
		<!-- Bootstrap core CSS -->
		<link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css" integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
		<!--<link rel="stylesheet" type="text/css" href="//cdn.datatables.net/1.10.19/css/jquery.dataTables.min.css">-->
		<!--<link rel="stylesheet" type="text/css" href="https://cdn.datatables.net/responsive/1.0.7/css/responsive.dataTables.min.css">-->
		<link rel="stylesheet" type="text/css" href="//cdn.datatables.net/1.10.24/css/jquery.dataTables.min.css">
		
		<link href="https://cdnjs.cloudflare.com/ajax/libs/open-iconic/1.1.1/font/css/open-iconic-bootstrap.css" rel="stylesheet">
		
		<link rel="stylesheet" href="//code.jquery.com/ui/1.12.1/themes/base/jquery-ui.css">
		<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap-datepicker/1.9.0/css/bootstrap-datepicker.css" />
		<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/override.css" />
		
		<script src="https://kit.fontawesome.com/82e885f270.js" crossorigin="anonymous"></script>
		
		<script src="https://cdn.jsdelivr.net/npm/chart.js@2.8.0"></script>
		<!--  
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
			
			[role="main"] {
			    padding-top: 48px;
			}
			
			
		</style>
		-->
	</head>
	<body>
		<div class="overlay" style="display: none">
			<div id="spinner">
				<div class="spinner-border text-warning" role="status">
					<span class="sr-only">Loading...</span>
				</div>
			</div>
		</div>
		
		<nav class="navbar navbar-dark sticky-top bg-dark navbar-expand-md flex-md-nowrap p-0 shadow d-print-none">
			<a class="navbar-brand col-md-2 mr-0 px-3" href="${pageContext.request.contextPath}"><i class="fas fa-database" style="color: orange"></i> FHM<span style="color:#B3B3B3;">4</span></a>
			
			<button class="navbar-toggler position-absolute d-md-none  ml-auto" type="button" data-toggle="collapse" data-target="#sidebarMenu" aria-controls="sidebarMenu" aria-expanded="false" aria-label="Toggle navigation">
				<span class="navbar-toggler-icon"></span>
			</button>
			<div class="collapse navbar-collapse" id="menu">
				<ul class="navbar-nav mr-auto">
						<sec:authorize access="hasRole('ROLE_ACTIVITY_READ')">
							<li class="nav-item d-none d-xl-block"><a href="${pageContext.request.contextPath}/Activity" class="nav-link">Activity</a></li>
						</sec:authorize>
						<sec:authorize access="hasRole('ROLE_EMS_READ')">
							<li class="nav-item d-none d-xl-block"><a href="${pageContext.request.contextPath}/EMS" class="nav-link">EMS</a></li>
						</sec:authorize>
						<sec:authorize access="hasRole('ROLE_FUNDRAISING_READ')">
							<li class="nav-item d-none d-xl-block"><a href="${pageContext.request.contextPath}/Fundraising" class="nav-link">Fundraising</a></li>
						</sec:authorize>
						<sec:authorize access="hasAnyRole('ROLE_STAFF_READ','ROLE_STATION_ADMIN')">
							<li class="nav-item d-none d-xl-block"><a href="${pageContext.request.contextPath}/Staff" class="nav-link">Staff</a></li>
						</sec:authorize>
						<sec:authorize access="hasRole('ROLE_STATION_ADMIN')">
							<li class="nav-item d-none d-xl-block"><a href="${pageContext.request.contextPath}/Settings" class="nav-link">Settings</a></li>
						</sec:authorize>
				</ul>
				<ul class="navbar-nav mr-2">
					<li class="nav-item">
						<span class="nav-link">Department:</span>
					</li>
					<li class="nav-item mt-1 mr-2">
						<select class="form-control-sm" disabled>
							<option>Clarks Summit Fire Co.</option>
						</select>
					</li>
					<li class="nav-item mr-2">
						<span class="nav-link">Station:</span>
					</li>
					<li class="nav-item mt-1 mr-2">
						<select class="form-control-sm" disabled>
							<option>Headquarters</option>
						</select>
					</li>
					<li class="nav-item">
						<a href="#" id="signOut" class="nav-link">Sign Out</a>
					</li>
				</ul>
			</div>
		</nav>
		<div class="container-fluid">
			<div class="row">
				<nav id="sidebarMenu" class="col-md-2 d-md-block bg-light sidebar collapse d-print-none">
					<div class="sidebar-sticky">
						<ul class="nav flex-column">
							
							<jsp:include page="leftnav.jsp" />
							
							<li class="nav-item mt-3 d-md-none">
								<span class="nav-link">Department:</span>
							</li>
							<li class="nav-item  ml-3 d-md-none">
								<select class="form-control-sm" disabled>
									<option>Clarks Summit Fire Co.</option>
								</select>
							</li>
							<li class="nav-item d-md-none">
								<span class="nav-link">Station:</span>
							</li>
							<li class="nav-item ml-3 d-md-none">
								<select class="form-control-sm" disabled>
									<option>Headquarters</option>
								</select>
							</li>
							<li class="nav-item d-md-none">
								<a href="#" id="signOutLeft" class="nav-link">Sign Out</a>
							</li>
						</ul>
					</div>
				</nav>
			</div>
		</div>
		<main role="main" class="col-md-10 ml-sm-auto px-4">
			<div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
				<h1 class="h2"><jsp:invoke fragment="title"/></h1>
				<div class="btn-toolbar mb-2 mb-md-0">
					<div class="btn-group mr-2">
						<jsp:invoke fragment="buttonGroup"/>
					</div>
				</div>
			</div>

			<jsp:invoke fragment="content"/>
			
			<div class="p-3"></div>
			
			<div id="alertToast" style="position: fixed; top: 4.5em; right: 1em;"></div>
			
			<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="signOutModal">
				<div class="modal-dialog  modal-sm">
					<div class="modal-content">
						<div class="modal-header">
							<h5 class="modal-title">Sign Out</h5>
							<button type="button" class="close" data-dismiss="modal"
								aria-label="Close">
								<span aria-hidden="true">&times;</span>
							</button>
						</div>
						<div class="modal-body">
							<div class="form-row">
								<div class="col text-center">
									 Are you sure you want to sign out?
								</div>
							</div>
						</div>
						<div class="modal-footer">
							<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
							<button type="button" class="btn btn-danger btn-sm" onclick="window.location.href='${pageContext.request.contextPath}/logout'">Sign Out</button>
						</div>
					</div>
				</div>
			</div>
			
			<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="sessionExpiredModal">
				<div class="modal-dialog  modal-sm">
					<div class="modal-content">
						<div class="modal-header">
							<h5 class="modal-title">Session Expired</h5>
							<button type="button" class="close" data-dismiss="modal"
								aria-label="Close">
								<span aria-hidden="true">&times;</span>
							</button>
						</div>
						<div class="modal-body">
							<div class="form-row">
								<div class="col text-center">
									Your session has expired. Please log in.
								</div>
							</div>
						</div>
						<div class="modal-footer">
							<button type="button" class="btn btn-danger btn-sm" onclick="window.location.href='${pageContext.request.contextPath}'">Login</button>
						</div>
					</div>
				</div>
			</div>

		</main>
	
		<script src="https://code.jquery.com/jquery-3.4.1.min.js" integrity="sha256-CSXorXvZcTkaix6Yvo6HppcZGetbYMGWSFlBw8HfCJo=" crossorigin="anonymous"></script>
		<script>
			window.jQuery || document.write('<script src="/docs/4.3/assets/js/vendor/jquery.min.js"><\/script>')
		</script>
		<script src="https://getbootstrap.com/docs/4.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-xrRywqdh3PHs8keKZN+8zzc5TX0GRTLCcmivcbNJWm2rs5C8PRhcEn3czEjhAO9o" crossorigin="anonymous"></script>
		<script type="text/javascript" charset="utf8" src="https://cdn.jsdelivr.net/npm/jquery-validation@1.19.0/dist/jquery.validate.min.js"></script>
		<script src="https://cdnjs.cloudflare.com/ajax/libs/feather-icons/4.9.0/feather.min.js"></script>
		<script src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.7.3/Chart.min.js"></script>
		<script src="https://getbootstrap.com/docs/4.3/examples/dashboard/dashboard.js"></script>
		<!--<script type="text/javascript" charset="utf8" src="https://cdn.datatables.net/1.10.19/js/jquery.dataTables.min.js"></script>-->
		<script type="text/javascript" charset="utf8" src="//cdn.datatables.net/1.10.24/js/jquery.dataTables.min.js"></script>
		<script src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap-datepicker/1.9.0/js/bootstrap-datepicker.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath}/resources/js/global.js"></script>
		<script>
			$(document).ready(function(){
				$("#signOut, #signOutLeft").click(function(){
					showModal("#signOutModal");
				});
				
				window.setInterval(function(){
					$.get("${pageContext.request.contextPath}/SessionCheck")
				}, 1260000);
			});
		</script>
		
		<script type="text/javascript">
		    $(document).ajaxComplete(function (event, xhr, settings) {
		        if(xhr.responseText.indexOf("LOGIN_PAGE_IDENTIFIER") != -1)
		        	showModal("#sessionExpiredModal");
		    });
		</script>
				
	
	</body>
</html>