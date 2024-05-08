<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>


<t:default>
	<jsp:attribute name="title">
		Incomplete NFIRS
	</jsp:attribute>
	
	<jsp:attribute name="buttonGroup">
		<div class="">
			<button id="addNewActivity" type="button" class="btn btn-success btn-sm"><span class="oi oi-plus"></span> New</button>
		</div>
	</jsp:attribute>
	
	<jsp:attribute name="content">
		<div class="row">
			<div class="col-12">
				<table class="table table-striped table-sm" style="width: 100%">
					<thead>
						<tr>
							<th>Incident Number</th>
							<th>Responsible Staff</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach items="${nfirs}" var="nfirs">
							<tr>
								<td>${nfirs.fireIncidentNumber}</td>
								<td>${nfirs.staffName}</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</div>
	</jsp:attribute>
</t:default>

<script>
	$(document).ready(function(){
		
	});
</script>