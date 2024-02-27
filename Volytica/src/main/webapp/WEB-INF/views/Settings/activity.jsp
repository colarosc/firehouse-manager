<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:default>
	<jsp:attribute name="title">
		Activity Settings
	</jsp:attribute>
	
	<jsp:attribute name="content">
		<div class="row">
			<div class="col-12">
				<nav>
				  <div class="nav nav-tabs" id="nav-tab" role="tablist">
				    <a class="nav-item nav-link active" id="types-tab" data-toggle="tab" href="#typesTab" role="tab" aria-controls="typesTab" aria-selected="true">Types</a>
				    <a class="nav-item nav-link" id="lists-tab" data-toggle="tab" href="#listsTab" role="tab" aria-controls="listsTab" aria-selected="false">Lists</a>
				  </div>
				</nav>
				<div class="tab-content" id="nav-tabContent">
				  <div class="tab-pane fade show active" id="typesTab" role="tabpanel" aria-labelledby="types-tab">
				  	<form id="activityTypeForm">
					  	<div class="form-row mt-3">
					  		<div class="form-group col-md-2">
					  			<label for="activityTypeString">Description</label>
						  		<input type="text" class="form-control form-control-sm" id="activityTypeString">
					  		</div>
					  		<div class="form-group col-md-2">
					  			<label for="activityTypeIsIncident">Type</label>
	      						<select id="activityTypeIsIncident" class="form-control form-control-sm">
	      							<option></option>
	      							<option value="1">Incident</option>
	      							<option value="0">Non-incident</option>
	      						</select>
					  		</div>
					  		<div class="form-group col-md-2">
					  			<label for="inputEmail4">Effective Start</label>
					  			<div class="input-group input-group-sm">
									<div class="input-group-prepend">
										<span class="input-group-text"><span class="oi oi-calendar"></span></span>
									</div>
									<input type="text" id="activityTypeEffectiveStart" class="form-control form-control-sm datepicker" name="activityTypeEffectiveStart" />
								</div>
					  		</div>
					  		<div class="form-group col-md-2">
					  			<label for="activityTypeEffectiveStart">Effective End</label>
	      						<div class="input-group input-group-sm">
									<div class="input-group-prepend">
										<span class="input-group-text"><span class="oi oi-calendar"></span></span>
									</div>
									<input type="text" id="activityTypeEffectiveEnd" class="form-control form-control-sm datepicker" name="activityTypeEffectiveEnd" />
								</div>
					  		</div>
					  		<div class="form-group col-md-2 col-xl-1">
								<label for="clearSearch" style="color: #FFFFFF;">. </label>
								<button type="button" id="clearActivityTypeForm" name="clearActivityTypeForm" class="btn btn-sm btn-secondary btn-block">
									Clear
								</button>
							</div>
							<div class="form-group col-md-2 col-xl-1">
								<label for="searchActivity" style="color: #FFFFFF;">. </label>
								<button type="button" id="saveActivityType" class="btn btn-sm btn-success btn-block">Save</button>
							</div>
					  	</div>
					  	<div class="form-row">
						  	<div class="form-group col-md-4">
						  		<div class="form-check form-check-inline">
									<input class="form-check-input" type="checkbox" id="activityTypeFireIncidentNumberRequired" value="1">
									<label class="form-check-label" for="activityTypeFireIncidentNumberRequired">Fire Incident Number Required</label>
								</div>
							</div>
							<div class="form-group col-md-4">
								<div class="form-check form-check-inline">
									<input class="form-check-input" type="checkbox" id="activityTypeEMSIncidentNumberRequired" value="1">
									<label class="form-check-label" for="activityTypeEMSIncidentNumberRequired">EMS Incident Number Required</label>
								</div>
							</div>
						</div>
						
						<input type="hidden" id="activityTypeId" value="" />
					</form>
					<hr>
					
				  	<div class="form-row">
				  		<div class="col-12">
							<table class="table table-striped table-sm table-hover" id="activityTypeTable">
								<thead>
									<tr>
										<th></th>
										<th>Type ID</th>
										<th>Name</th>
										<th>Type</th>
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
				 
				  <div class="tab-pane fade" id="listsTab" role="tabpanel" aria-labelledby="lists-tab">
				  	<div class="row">
					  	<div class="col-xl-2 mt-3">
						  	<ul class="list-group">
								<li class="list-group-item bg-warning" module="Activity" list="City">City</li>
								<li class="list-group-item" module="Activity" list="EMSOutcome">EMS Outcome</li>
								<li class="list-group-item" module="Activity" list="Destination">Destination</li>
								<li class="list-group-item" module="Activity" list="ALS">ALS</li>
								<li class="list-group-item" module="Activity" list="IncidentRole">Role</li>
							</ul>
						</div>
						<div class="col-xl-10 mt-3">
							<form id="lookupListForm">
								<div class="form-row">
					  				<div class="col-12">
					  				
					  				</div>
					  			</div>
					  			<div class="form-row mt-3">
							  		<div class="form-group col-md-4">
							  			<label for="lookupListValue">Display Value</label>
								  		<input type="text" class="form-control form-control-sm" id="lookupListValue">
							  		</div>
							  		<div class="form-group col-md-2">
							  			<label for="lookupListStartDate">Effective Start</label>
							  			<div class="input-group input-group-sm">
											<div class="input-group-prepend">
												<span class="input-group-text"><span class="oi oi-calendar"></span></span>
											</div>
											<input type="text" id="lookupListStartDate" class="form-control form-control-sm datepicker" name="lookupListStartDate" />
										</div>
							  		</div>
							  		<div class="form-group col-md-2">
							  			<label for="lookupListEndDate">Effective End</label>
			      						<div class="input-group input-group-sm">
											<div class="input-group-prepend">
												<span class="input-group-text"><span class="oi oi-calendar"></span></span>
											</div>
											<input type="text" id="lookupListEndDate" class="form-control form-control-sm datepicker" name="lookupListEndDate" />
										</div>
							  		</div>
							  		<div class="form-group col-md-2 col-xl-1">
										<label for="clearLookupListForm" style="color: #FFFFFF;">. </label>
										<button type="button" id="clearLookupListForm" name="clearLookupListForm" class="btn btn-sm btn-secondary btn-block">
											Clear
										</button>
									</div>
									<div class="form-group col-md-2 col-xl-1">
										<label for="saveLookupList" style="color: #FFFFFF;">. </label>
										<button type="button" id="saveLookupList" class="btn btn-sm btn-success btn-block">Save</button>
									</div>
							  	</div>
							  	<input type="hidden" id="lookupListModule" value="Activity">
								<input type="hidden" id="lookupListList" value="City">
								<input type="hidden" id="lookupListId" value="">
							</form>
						  	<div class="form-row">
				  				<div class="col-12">
				  					<table class="table table-striped table-sm table-hover" id="lookupListTable">
										<thead>
											<tr>
												<th></th>
												<th>Display Value</th>
												<th>Effective Start</th>
												<th>Effective End</th>
											</tr>
										</thead>
										<tbody>
										
										</tbody>
									</table>
				  				</div>
				  			</div>
						</div>
					</div>
				  </div>
				</div>
			</div>
		</div>
	</jsp:attribute>

</t:default>
	
<script>
	$(document).ready(function() {
		var url = document.location.toString();
		
		if (url.match('#')) {
			$('.nav-tabs a[href="#' + url.split('#')[1] + '"]').tab('show');
		} 	
				
		$('.nav-tabs a').on('shown.bs.tab', function (e) {
			window.location.hash = e.target.hash;
		})
		
		$(".list-group-item").click(function(){
			var module = $(this).attr("module");
			var list = $(this).attr("list");
			
			$("#lookupListModule").val(module);
			$("#lookupListList").val(list);
			
			clearLookupListForm();
			
			$(".list-group-item").removeClass("bg-warning");
			$(this).addClass("bg-warning");
			
			$("#lookupListTable").DataTable().ajax.reload();
		});
		
		// Clear activity type form
		$("#clearActivityTypeForm").click(function(){
			clearActivityTypeForm();
		});
		
		// Clear lookup list form
		$("#clearLookupListForm").click(function(){
			clearLookupListForm();
		});
		
		$("#activityTypeFireIncidentNumberRequired,#activityTypeEMSIncidentNumberRequired").prop("disabled",true);

		// Load activity type table
		$("#activityTypeTable").dataTable({
			ajax : {
				url : "${pageContext.request.contextPath}/Settings/Activity/GetActivityTypes",
				dataSrc : ""
			},
			order : [ [ 1, "desc" ] ],
			responsive : true,
			stateSave: true,
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			columns : [ 
				{
					render: function(data,type,full){return "<a href='#' id='editActivityType' activityTypeId='" + full["activityTypeId"] + "'><i class='fas fa-edit'></i></a>"},
					orderable: false
				},
				{data : "activityTypeId"}, 
				{data : "activityTypeString"}, 
				{data : "isIncident"},
				{data : "effectiveStart"},
				{data : "effectiveEnd"}
			]
		});
		
		// Load lookup list table
		$("#lookupListTable").dataTable({
			ajax : {
				url : "${pageContext.request.contextPath}/Settings/LookupList/GetLookupListValues",
				data: function(d){
					d.module = $("#lookupListModule").val();
					d.list = $("#lookupListList").val();
				},
				dataSrc : ""
			},
			order : [ [ 1, "desc" ] ],
			responsive : true,
			stateSave: true,
			processing: true,
			autoWidth: false,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			columns : [ 
				{
					render: function(data,type,full){return "<a href='#' id='editLookupList' lookupListId='" + full["lookupListId"] + "'><i class='fas fa-edit'></i></a>"},
					orderable: false
				}, 
				{data : "listValue"},
				{data : "startDate"},
				{data : "endDate"}
				
			]
		});
		
		// Edit activity type
		$(document).on("click","#editActivityType",function(){
			$("#activityTypeEffectiveStart,#activityTypeString,#activityTypeIsIncident,#activityTypeFireIncidentNumberRequired,#activityTypeEMSIncidentNumberRequired").prop("disabled",true);
			
			$.ajax({
				url: "/FHM/Settings/Activity/GetActivityType",
				method: "GET",
				async: false,
				data: {
					activityTypeId: $(this).attr("activityTypeId")
				},
				success: function(data){
					$("#activityTypeId").val(data.activityTypeId).change();
					$("#activityTypeString").val(data.activityTypeString).change();
					$("#activityTypeIsIncident").val(data.isIncidentBool).change();
					$("#activityTypeEffectiveStart").val(data.effectiveStart).change();
					$("#activityTypeEffectiveEnd").val(data.effectiveEnd).change();
					if(data.fireIncidentNumberRequired == true){
						$("#activityTypeFireIncidentNumberRequired").prop("checked", "checked");
					} else {
						$("#activityTypeFireIncidentNumberRequired").prop("checked", "");
					}
					if(data.emsIncidentNumberRequired == true){
						$("#activityTypeEMSIncidentNumberRequired").prop("checked", "checked");
					} else {
						$("#activityTypeEMSIncidentNumberRequired").prop("checked", "");
					}
				},
				error: function(data){
					alertToast("danger","Error retrieving import data.",10);
				}
			});
		});
		
		$("#activityTypeIsIncident").change(function(){
			var isIncident = $("#activityTypeIsIncident").val();
			var activityTypeId = $("#activityTypeId").val();
			
			if(isIncident == 1 && activityTypeId == ""){
				$("#activityTypeFireIncidentNumberRequired,#activityTypeEMSIncidentNumberRequired").prop("disabled",false);
			} else {
				$("#activityTypeFireIncidentNumberRequired,#activityTypeEMSIncidentNumberRequired").prop("disabled",true);
			}
		});
		
		// Save activity type
		$("#saveActivityType").click(function(){
			
			var isValid = validateActivityTypeForm()
			
			if(isValid == 1){
				$.ajax({
					url: "/FHM/Settings/Activity/SaveActivityType",
					method: "POST",
					async: false,
					data: {
						activityTypeId: $("#activityTypeId").val(),
						effectiveEnd: $("#activityTypeEffectiveEnd").val()
					},
					success: function(data){
						if(data.returnCode == 0){
							$("#activityTypeTable").DataTable().ajax.reload();
						} else {
							alertToast("warning",data.returnMessage,30);	
						}
						
						returnCode = data.returnCode;
					},
					error: function(data){
						alertToast("danger","Error saving activity type.",15);
						
						returnCode = data.returnCode;
					}
				});
				
				clearActivityTypeForm();
			}
		});
		
		// Edit lookup list value
		$(document).on("click","#editLookupList",function(){
			
			$("#lookupListValue,#lookupListStartDate").prop("disabled",true)
			
			$.ajax({
				url: "/FHM/Settings/LookupList/GetLookupListValue",
				method: "GET",
				async: false,
				data: {
					lookupListId: $(this).attr("lookupListId")
				},
				success: function(data){
					$("#lookupListId").val(data.lookupListId).change();
					$("#lookupListValue").val(data.listValue).change();
					$("#lookupListStartDate").val(data.startDate).change();
					$("#lookupListEndDate").val(data.endDate).change();
				},
				error: function(data){
					alertToast("danger","Error retrieving import data.",10);
				}
			});
		});
		
		// Save lookup list
		$("#saveLookupList").click(function(){
			
			var isValid = validateLookupListForm();
			
			if(isValid == 1){
				$.ajax({
					url: "/FHM/Settings/LookupList/SaveLookupList",
					method: "POST",
					async: false,
					data: {
						lookupListId: $("#lookupListId").val(),
						module: $("#lookupListModule").val(),
						list: $("#lookupListList").val(),
						listCode: $("#lookupListValue").val(),
						listValue: $("#lookupListValue").val(),
						startDate: $("#lookupListStartDate").val(),
						endDate:  $("#lookupListEndDate").val()
					},
					success: function(data){
						if(data.returnCode == 0){
							$("#lookupListTable").DataTable().ajax.reload();
						} else {
							alertToast("warning",data.returnMessage,30);	
						}
						
						returnCode = data.returnCode;
					},
					error: function(data){
						alertToast("danger","Error saving lookup list value.",15);
						
						returnCode = data.returnCode;
					}
				});
				
				clearLookupListForm();
			}
		});
		
		function clearActivityTypeForm(){
			$("#activityTypeForm")[0].reset();
			$("#activityTypeId").val("");
			$("#activityTypeEffectiveStart,#activityTypeString,#activityTypeIsIncident").prop("disabled",false);
			$("#activityTypeFireIncidentNumberRequired,#activityTypeEMSIncidentNumberRequired").prop("disabled",true);
		}
		
		function clearLookupListForm(){
			$("#lookupListForm")[0].reset();
			$("#lookupListId").val("");
			$("#lookupListValue,#lookupListStartDate").prop("disabled",false)
		}
		
		function validateActivityTypeForm(){
			return requiredFieldsValidation(["#activityTypeString","#activityTypeIsIncident","#activityTypeEffectiveStart"]);
		}
		
		function validateLookupListForm(){
			return requiredFieldsValidation(["#lookupListValue","#lookupListStartDate"]);
		}
	});
</script>

