<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:default>
	<jsp:attribute name="title">
		Assignment Settings
	</jsp:attribute>
	
	<jsp:attribute name="content">
		<div class="row">
			<div class="col-12">
			  	<div class="row">
			  		<div class="col-12">
						<table class="table table-striped table-sm table-hover" id="apparatusTable">
							<thead>
								<tr>
									<th></th>
									<th>Name</th>
									<th>Abbreviation</th>
									<th>Display in Incident</th>
									<th>Display Order</th>
									<th>Start</th>
									<th>End</th>
								</tr>
							</thead>
							<tbody>
							
							</tbody>
						</table>
					</div>
				</div>
			</div>
		</div>
	</jsp:attribute>

</t:default>
	
<script>
	$(document).ready(function() {
		// Load activity type table
		$("#apparatusTable").dataTable({
			ajax : {
				url : "${pageContext.request.contextPath}/Settings/Assignment/GetAssignments",
				dataSrc : ""
			},
			order: [[3,"asc"]],
			responsive: true,
			stateSave: true,
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			columns : [ 
				{
					render: function(data,type,full){return "<a href='#' id='editAssignment' assignmentId='" + full["assignmentId"] + "'><i class='fas fa-edit'></i></a>"},
					orderable: false
				},
				{data : "assignmentName"}, 
				{data : "assignmentAbbreviation"}, 
				{data : "showInIncident"},
				{data : "displayOrder"},
				{data : "effectiveStart"},
				{data : "effectiveEnd"}
			]
		});
	});
</script>

