<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>

<t:default>

	<jsp:attribute name="title">
		EMS Settings
	</jsp:attribute>
  
  	<jsp:attribute name="buttonGroup">
  		
  	</jsp:attribute>
  
	<jsp:attribute name="content">	
	    <div class="row">
			<div class="col-12 pb-5">
				<ul class="nav nav-tabs">
					<li class="nav-item">
				  		<a class="nav-link active" id="pcr-progress-tab" data-toggle="tab" href="#pcrProgressTab" role="tab" aria-controls="pcrProgress" aria-selected="true">PCR Progress</a>
				  	</li>
				  	<li class="nav-item">
				  		<a class="nav-link" id="intercept-tab" data-toggle="tab" href="#interceptTab" role="tab" aria-controls="intercept" aria-selected="true">Intercept</a>
				  	</li>
				</ul>
				<div class="tab-content" id="myTabContent">
					<div class="tab-pane fade show active" id="pcrProgressTab" role="tabpanel" aria-labelledby="pcr-progress-tab">
						<div class="card mt-4">
							progress name,
							date start,
							date end,
							activity type,
							fire number incident number valued,
							ems number incident valued,
							outcomes to include
						</div>
					</div>
					<div class="tab-pane fade" id="interceptTab" role="tabpanel" aria-labelledby="intercept-tab">
						<div class="form-row pt-3">
							<div class="col-xl-3">
								<label for="selectInterceptTemplate">Template</label>
						    	<select id="selectInterceptTemplate" class="form-control form-control-sm">
						    		<option value="">(Create New Template)</option>
						    		<c:forEach items="${interceptTemplates}" var="template">
										<option value="${template.interceptImportSettingsId}">${template.alsProvider} - ${template.externalSourceSystem}</option>
									</c:forEach>
						    	</select>
						    </div>
						</div>

						<div class="card mt-4">
							<div class="card-header">Template Settings</div>
							<div class="card-body">
								<form id="interceptImportSettingsForm">	
									<div class="form-row">
										<div class="col-12">
											<h5>File Settings</h5>
										</div>
										<div class="col-xl-3">
											<label for="alsProvider">ALS Provider</label>
											<select id="alsProvider" class="form-control form-control-sm required">
												<option></option>
										    	<c:forEach items="${alsProviders}" var="als">
													<option value="${als.listValue}">${als.listValue}</option>
												</c:forEach>
											</select>
									    </div>
									    <div class="col-xl-3">
											<label for="externalSourceSystem">File Source</label>
									    	<input id="externalSourceSystem" type="text" class="form-control form-control-sm required">
									    </div>
									</div>
									<div class="form-row pt-3">
									    <div class="col-6 col-xl-2">
								    		<label for="headerRowsToSkip">Header Rows to Skip</label>
									    	<select id="headerRowsToSkip" class="form-control form-control-sm required">
									    		<option></option>
									    		<c:forEach var="i" begin="0" end="20">
									    			<option value="${i}">${i}</option>
									    		</c:forEach>
									    	</select>
									    </div>			    	
									    <div class="col-6 col-xl-2">
									    	<label for="footerRowsToSkip">Footer Rows to Skip</label>
									    	<select id="footerRowsToSkip" class="form-control form-control-sm required">
									    		<option></option>
									    		<c:forEach var="i" begin="0" end="20">
									    			<option value="${i}">${i}</option>
									    		</c:forEach>
									    	</select>
									    </div>
									    <div class="col-6 col-xl-2">
									    	<label for="ignoreBlankRows">Ignore Blank Rows</label>
							    			<select id="ignoreBlankRows" class="form-control form-control-sm required">
						    					<option></option>
						    					<option value="0">No</option>
						    					<option value="1">Yes</option>
						    				</select>	
									    </div>
									</div>
									<div class="form-row pt-3">
										<div class="col-12">
											<h5>Column Mappings</h5>
										</div>
									    <div class="col-6 col-xl-2">
								    		<label for="interceptDateIndex">Intercept Date</label>
									    	<select id="interceptDateIndex" class="form-control form-control-sm required">
									    		<option></option>
									    		<c:forEach var="i" begin="0" end="50">
									    			<option value="${i}">${i + 1}</option>
									    		</c:forEach>
									    	</select>
									    </div>			    	
									    <div class="col-6 col-xl-2">
									    	<label for="patientNameIndex">Patient Name</label>
									    	<select id="patientNameIndex" class="form-control form-control-sm required">
									    		<option></option>
									    		<c:forEach var="i" begin="0" end="50">
									    			<option value="${i}">${i + 1}</option>
									    		</c:forEach>
									    	</select>
									    </div>
									    <div class="col-6 col-xl-2">
									    	<label for="chargeIndex">Charge</label>
									    	<select id="chargeIndex" class="form-control form-control-sm required">
									    		<option></option>
									    		<c:forEach var="i" begin="0" end="50">
									    			<option value="${i}">${i + 1}</option>
									    		</c:forEach>
									    	</select>
									    </div>
									    <div class="col-6 col-xl-2">
									    	<label for="externalSourceIdIndex">Source ID</label>
									    	<select id="externalSourceIdIndex" class="form-control form-control-sm required">
									    		<option></option>
									    		<c:forEach var="i" begin="0" end="50">
									    			<option value="${i}">${i + 1}</option>
									    		</c:forEach>
									    	</select>
									    </div>
									</div>
									<div class="form-row pt-5">
										<div class="col-6 col-xl-2">
									    	<button type="button" id="saveInterceptTemplate" class="btn btn-success btn-sm btn-block">Save</button>
									    </div>
									    <div class="col-6 col-xl-2">
									    	<button type="button" id="deleteInterceptTemplate" class="btn btn-danger btn-sm btn-block">Delete</button>
									    </div>
									    <input type="hidden" id="interceptImportSettingsId" value="" />
									</div>
								</form>
							</div>
						</div>

					</div>
				</div>
			</div>
		</div>
		
		<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="deleteInterceptTemplateModal">
			<div class="modal-dialog  modal-sm">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">Confirm Delete</h5>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						<div class="form-row">
							<div class="col text-center">
								 Are you sure you want to delete this template?
							</div>
						</div>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
						<button id="deleteInterceptTemplateConfirm" type="button" class="btn btn-danger btn-sm">Delete</button>
					</div>
				</div>
			</div>
		</div>
	</jsp:attribute>
</t:default>

<script>
	$(document).ready(function(){
		
		// Open tab on page load
		var url = document.location.toString();
		if (url.match('#')) {
		    $('.nav-tabs a[href="#' + url.split('#')[1] + '"]').tab('show');
		} 	
		
		$('.nav-tabs a').on('shown.bs.tab', function (e) {
		    window.location.hash = e.target.hash;
		})
		
		$("#selectInterceptTemplate").change(function(){
			loadTemplate();
			
		});
		
		// Save intercept form
		$("#saveInterceptTemplate").click(function(){
			saveInterceptSettings();
			
		});
		
		// Delete intercept template settings confirm modal
		$("#deleteInterceptTemplate").click(function(){
			$("#deleteInterceptTemplateModal").modal("show");
		});
		
		// Delete intercept template settings
		$("#deleteInterceptTemplateConfirm").click(function(){
			deleteInterceptImportSettings();
		});
		
		function loadTemplate(){
			var templateId = $("#selectInterceptTemplate").val();
			
			if(templateId != ''){
				$.ajax({
		            url:'InterceptImportSettings?interceptImportSettingsId=' + templateId,
		            method: 'GET',
		            dataType: "json",
		            async: true,
		            success: function (response) {
		            	$("#interceptImportSettingsId").val(response.interceptImportSettingsId);
		            	$("#alsProvider").val(response.alsProvider),
		            	$("#externalSourceSystem").val(response.externalSourceSystem),
		            	$("#headerRowsToSkip").val(response.headerRowsToSkip),
		            	$("#footerRowsToSkip").val(response.footerRowsToSkip),
		            	$("#ignoreBlankRows").val(response.ignoreBlankRows),
		            	$("#interceptDateIndex").val(response.interceptDateIndex),
		            	$("#patientNameIndex").val(response.patientNameIndex),
		            	$("#chargeIndex").val(response.chargeIndex),
		            	$("#externalSourceIdIndex").val(response.externalSourceIdIndex),
		            	$("#externalSourceSystem").val(response.externalSourceSystem),
		            	
		            	validateInterceptTemplate()
		            },
		            error:function(data,status,er) {
		                alert("Unable to load settings.");
		            }
		        });
			} else {
				$("#interceptImportSettingsForm")[0].reset();
				$("#interceptImportSettingsId").val("");
			}
		}
		
		function saveInterceptSettings(){
			var isValid = validateInterceptTemplate();
			
			if(isValid == 1){
				$.ajax({
		            url:'/Volytica/EMS/SaveInterceptImportSettings',
		            method: 'POST',
		            data: {
		            	interceptImportSettingsId: $("#interceptImportSettingsId").val(),
		            	alsProvider: $("#alsProvider").val(),
		            	externalSourceSystem: $("#externalSourceSystem").val(),
		            	headerRowsToSkip: $("#headerRowsToSkip").val(),
		            	footerRowsToSkip: $("#footerRowsToSkip").val(),
		            	ignoreBlankRows: $("#ignoreBlankRows").val(),
		            	interceptDateIndex: $("#interceptDateIndex").val(),
		            	patientNameIndex: $("#patientNameIndex").val(),
		            	chargeIndex: $("#chargeIndex").val(),
		            	externalSourceIdIndex: $("#externalSourceIdIndex").val()
		            },
		            dataType: 'json',
		            async: false,
		            success: function (response) {
		            	if(response.returnCode == 1){
		            		alert(returnMessage);
		            	} else {
		            		$("#interceptImportSettingsId").val(response.interceptImportSettingsId);
		            		reloadInterceptTemplateSelect(response.interceptImportSettingsId);
		            	}
		            },
		            error:function(data,status,er) {
		                alert("Unable to save intercept settings.");
		            }
		        });
			}
		}
		
		function validateInterceptTemplate(){
			
			var isValid = 1;
			
			$("form#interceptImportSettingsForm .required").each(function(){
				if($(this).val() == ""){
					isValid = 0;
					$(this).addClass("is-invalid");
				} else {
					$(this).removeClass("is-invalid");
				}
			});
			
			return isValid;
		};
		
		function deleteInterceptImportSettings(){
			$.ajax({
	            url:'/Volytica/EMS/DeleteInterceptImportSettings',
	            method: 'POST',
	            data: {
	            	interceptImportSettingsId: $("#interceptImportSettingsId").val()
	            },
	            dataType: 'json',
	            async: false,
	            success: function (response) {
	            	if(response.returnCode == 1){
	            		alert(returnMessage);
	            	} else {
	            		$("#interceptImportSettingsForm")[0].reset();
	            		$("#interceptImportSettingsId").val("");
	            		reloadInterceptTemplateSelect("");
	            		$("#deleteInterceptTemplateModal").modal("hide");
	            	}
	            },
	            error:function(data,status,er) {
	            	$("#deleteInterceptTemplateModal").modal("hide");
	                alert("Unable to delete intercept settings.");
	            }
	        });
		}
		
		function reloadInterceptTemplateSelect(interceptImportSettingsId){
			$.ajax({
	            url:'/Volytica/EMS/GetInterceptImportProviders',
	            method: 'GET',
	            async: false,
	            success: function (response) {
	            	$("#selectInterceptTemplate").empty();
	            	
	            	$("#selectInterceptTemplate").append("<option value=''>(Create New Template)</option>");
	            	
	            	$.each(response, function(i, d){
	            		
	            		$("#selectInterceptTemplate").append("<option value='" + d.interceptImportSettingsId + "'>" + d.alsProvider + " - " + d.externalSourceSystem + "</option>");
	            	});
	            	
	            	$('#selectInterceptTemplate option[value=' + interceptImportSettingsId + ']').attr('selected','selected');
	            },
	            error:function(data,status,er) {
	                alert("Unable to update intercept template list.");
	            }
	        });
		}
	});
</script>