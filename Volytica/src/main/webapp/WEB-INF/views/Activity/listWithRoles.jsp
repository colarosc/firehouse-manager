<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>


<t:default>
	<jsp:attribute name="title">
		Role Assignment List
	</jsp:attribute>
	
	<jsp:attribute name="buttonGroup">

	</jsp:attribute>
	
	<jsp:attribute name="content">
		<div class="row">
			<div class="col-12">
				<table id="roleTable" class="table table-striped table-sm" style="width: 100%">
					<thead>
						<tr>
							<th>Activity ID</th>
							<th>Incident Date</th>
							<th>Fire Incident Number</th>
							<th>Staff Name</th>
							<th>Role</th>
						</tr>
					</thead>
					<tbody>
					
					</tbody>
				</table>
			</div>
		</div>
	</jsp:attribute>
</t:default>

<script>
	$(document).ready(function(){
		// Load incident role table
		$("#roleTable").dataTable({
			ajax : {
				url : "${pageContext.request.contextPath}/Activity/GetIncidentListWithRoles",
				async: true,
                dataSrc: ""
 			},
			order : [ [ 1, "desc" ] ],
			responsive : true,
			stateSave: true,
			processing: true,
			pageLength: 100,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			columns : [ 
				{
					render: function(data,type,full){return "<a href='#' id='importDetail' activityimportid='" + full["activityImportId"] + "'><i class='fas fa-external-link-alt'></i></a>"},
					orderable: false,
					responsivePriority: 1
				},
				{data: "activityDate", type: "date"}, 
				{data: "fireIncidentNumber"},
				{data: "staffName"},
				{data: "listValue",}
			],
			columnDefs: [
				{ type: 'date', 'targets': [3] }
			]
		});
	});
</script>