<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>

<t:default>

	<jsp:attribute name="content">
	
		<div class="row mt-5">
			<div class="col-12 text-center">
				<h1><i class="fas fa-exclamation-triangle text-danger"></i> ${errorCode}</h1>
			</div>
		</div>
		<div class="row">
			<div class="col-12 text-center">
				<h3>${errorMessage}</h3>
			</div>
		</div>
		<div class="row">
			<div class="col-12 text-center">
				<button id="back" type="button" class="btn btn-light btn-sm"><i class="far fa-arrow-alt-circle-left"></i> Previous Page</button>
			</div>
		</div>
		<div class="row">
			<div class="col-12 text-center">
				<h3>${errorDetail}</h3>
			</div>
		</div>
	</jsp:attribute>
	
</t:default>

<script>
	$("#back").click(function(){
		window.history.back();
	});
</script>