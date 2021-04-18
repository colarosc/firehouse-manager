<%@tag description="Overall print template" pageEncoding="UTF-8"%>
<%@attribute name="title" fragment="true"%>
<%@attribute name="buttonGroup" fragment="true"%>
<%@attribute name="content" fragment="true"%>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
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
		<link rel="stylesheet" type="text/css" href="//cdn.datatables.net/1.10.19/css/jquery.dataTables.min.css">
		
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
		
		<style>
			.courier {
				font-family: Courier New,Courier,Lucida Sans Typewriter,Lucida Typewriter,monospace;
			}
		</style>
		
	</head>
	<body style="font-size: 1.5rem;">
		<div  class="row">
			<div class="col-12 text-center">
				<jsp:invoke fragment="title"/>
			</div>
		</div>
		
		<jsp:invoke fragment="content"/>
	</body>
</html>