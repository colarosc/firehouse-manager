<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>


<t:default>
	<jsp:attribute name="title">
		Staff
	</jsp:attribute>
	
	<jsp:attribute name="buttonGroup">
		<div class="">
			<button id="addNewStaff" type="button" class="btn btn-success btn-sm"><span class="oi oi-plus"></span> New</button>
		</div>
	</jsp:attribute>
	
	<jsp:attribute name="content">
		<div class="row">
			<div class="col-12">
				<ul class="nav nav-tabs">
				  <li class="nav-item">
				  	<a class="nav-link active" id="open-tab" data-toggle="tab" href="#activeStaffTab" role="tab" aria-controls="activeStaffTab" aria-selected="true">Active</a>
				  </li>
				  <li class="nav-item">
				    <a class="nav-link" id="closed-tab" data-toggle="tab" href="#inactiveStaffTab" role="tab" aria-controls="inactiveStaffTab" aria-selected="false">Inactive</a>
				  </li>
				</ul>
				
				<div class="tab-content" id="activeStaffTabContent">
					<div class="tab-pane fade show active" id="activeStaffTab" role="tabpanel" aria-labelledby="active-staff-tab">
						<br />
						<table id="activeStaffTable" class="table table-striped table-sm" style="width: 100%">
							<thead>
								<tr>
									<th></th>
									<th>Staff ID</th>
									<th>Last Name</th>
									<th>First Name</th>
									<th>MI</th>
								</tr>
							</thead>
							<tbody>
							
							</tbody>
						</table>
					</div>
					<div class="tab-pane fade show" id="inactiveStaffTab" role="tabpanel" aria-labelledby="inactive-staff-tab">
						<br />
						<table id="inactiveStaffTable" class="table table-striped table-sm" style="width: 100%">
							<thead>
								<tr>
									<th></th>
									<th>Staff ID</th>
									<th>Last Name</th>
									<th>First Name</th>
									<th>MI</th>
								</tr>
							</thead>
							<tbody>
							
							</tbody>
						</table>
					</div>
				</div>
				
			</div>
		</div>
	
		<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="staffModal">
			<div class="modal-dialog modal-lg">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">Staff</h5>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						<form:form id="newIncidentForm">
							<div class="form-row">
								<div class="form-group col-md-1"">
									<label for="staffId">ID</label> 
									<input type="text" id="staffId" class="form-control form-control-sm" value="" disabled />
								</div>
								<div class="form-group col-md-1"">
									<label for="staffPrefix">Prefix</label> 
									<input type="text" id="staffPrefix" class="form-control form-control-sm" value="" />
								</div>
								<div class="form-group col-lg-3 col-md-4"">
									<label for="staffFirstName">First Name</label> 
									<input type="text" id="staffFirstName" class="form-control form-control-sm" value="" />
								</div>
								<div class="form-group col-md-1">
									<label for="staffMI">MI</label> 
									<input type="text" id="staffMI" class="form-control form-control-sm" value="" />
								</div>
								<div class="form-group col-lg-3 col-md-4">
									<label for="staffLastName">Last Name</label> 
									<input type="text" id="staffLastName" class="form-control form-control-sm" value="" />
								</div>
								<div class="form-group col-md-1">
									<label for="staffSuffix">Suffix</label> 
									<input type="text" id="staffSuffix" class="form-control form-control-sm" value="" />
								</div>
							</div>
						</form:form>
						<hr />
						<form:form id="newIncidentForm">
							<div class="form-row">
								<div class="form-group col-xl-3 col-md-4">
									<label for="endDate">Effective Start</label>
									<div class="input-group input-group-sm">
										<div class="input-group-prepend">
											<span class="input-group-text"><span class="oi oi-calendar"></span></span>
										</div>
										<input type="text" id="endDate" class="form-control form-control-sm datepicker" />
									</div>
								</div>
								<div class="form-group col-xl-3 col-md-4">
									<label for="endDate">Effective End</label>
									<div class="input-group input-group-sm">
										<div class="input-group-prepend">
											<span class="input-group-text"><span class="oi oi-calendar"></span></span>
										</div>
										<input type="text" id="endDate" class="form-control form-control-sm datepicker" />
									</div>
								</div>
							</div>
						</form:form>
						
						<table id="staffEffectiveDates" class="table table-striped table-sm" style="width: 100%">
							<thead>
								<tr>
									<th></th>
									<th>Effective From</th>
									<th>Effective To</th>
								</tr>
							</thead>
							<tbody>
							
							</tbody>
						</table>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
						<button id="saveNewActivity" type="button" class="btn btn-success btn-sm">Save</button>
					</div>
				</div>
			</div>
		</div>
		
		<%@ include file="../Staff/staffActivityReportModal.jsp" %>
		
	</jsp:attribute>
</t:default>

<script type="text/javascript" src="${pageContext.request.contextPath}/resources/js/staff.js"></script>

<script>
	$(document).ready(function() {
		
		//staff = new staff();
		
		$("#addNewStaff").click(function(){
			showModal("#staffModal");
		});
		
		$(document).on("click", "#openmemberdetail", function(){
			showModal("#staffModal");
		});
		
		// Load open incident table
		$("#activeStaffTable").dataTable({
			ajax : {
				url : "${pageContext.request.contextPath}/Staff/GetStaff/Active",
				//data: function(d){
				//	d.isIncident = 1	
				//},
				dataSrc : ""
			},
			order : [ [ 2, "asc" ] ],
			responsive : true,
			stateSave: true,
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			columns : [ 
				{
					render: function(data,type,full){return "<a href='#' id='openstaffdetail' staffid='" + full["staffId"] + "'><i class='fas fa-external-link-alt'></i></a>"},
					orderable: false,
					respoonsivePriority: 1
				},
				{data : "staffId", responsivePriority: 1}, 
				{data : "lastName", responsivePriority: 2}, 
				{data : "firstName", responsivePriority: 3}, 
				{data : "mi", responsivePriority: 4}
			]
		});
		
		// Load open incident table
		$("#inactiveStaffTable").dataTable({
			ajax : {
				url : "${pageContext.request.contextPath}/Staff/GetStaff/Inactive",
				//data: function(d){
				//	d.isIncident = 1	
				//},
				dataSrc : ""
			},
			order : [ [ 2, "asc" ] ],
			responsive : true,
			stateSave: true,
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			columns : [ 
				{
					render: function(data,type,full){return "<a href='${pageContext.request.contextPath}/Activity/IncidentDetail?activityId=" + full["activityId"] + "'><i class='fas fa-external-link-alt'></i></a>"},
					orderable: false,
					respoonsivePriority: 1
				},
				{data : "staffId", responsivePriority: 1}, 
				{data : "lastName", responsivePriority: 2}, 
				{data : "firstName", responsivePriority: 3}, 
				{data : "mi", responsivePriority: 4}
			]
		});
		
		
		$(document).on("click", "#openstaffdetail", function(){
			var staffId = $(this).attr("staffid")
			
			$.ajax({
	            url:'${pageContext.request.contextPath}/Staff/GetStaffDetail/' + staffId,
	            method: 'GET',
	            dataType: "json",
	            async: true,
	            success: function (response) {
	            	$('input[id="staffId"]').val(response.staffId);
	            	$('input[id="staffPrefix"]').val(response.prefix);
	            	$('input[id="staffFirstName"]').val(response.firstName);
	            	$('input[id="staffLastName"]').val(response.lastName);
	            	$('input[id="staffSuffix"]').val(response.suffix);
	            	showModal("#staffModal");
	            },
	            error:function(data,status,er) {
	                showErrorModal("Unable to staff detail.", "ERROR: Unable to load requested staff details.");
	            }
	        });
		});
	});
</script>