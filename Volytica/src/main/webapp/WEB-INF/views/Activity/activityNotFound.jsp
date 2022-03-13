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
				<button onlcick="window.history.back();"><i class="fas fa-sync-alt"></i> Previous Page</button>
			</div>
		</div>
	</jsp:attribute>
	
</t:default>