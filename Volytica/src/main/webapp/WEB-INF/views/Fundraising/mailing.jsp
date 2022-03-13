<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>


<t:default>
	<jsp:attribute name="title">
		Mailings
	</jsp:attribute>

	<jsp:attribute name="content">
      	
      	<div class="row">
      		<div class="col-12">
				<form>
					<div class="form-row">
						<div class="form-group col-6 col-lg-3">
							<label for="mailingType">Mailing Type</label>
							<select id="mailingType" class="form-control form-control-sm">
								<option value="Initial">Initial Mailing</option>
								<option value="Second">Second Mailing</option>
							</select>
						</div>
						
					</div>
					<div class="form-row" id="campaignRow" hidden>
						<div class="form-group col-6 col-lg-3">
							<label for="campaignId">Campaign <span class="badge badge-secondary" data-toggle="tooltip" data-placement="right" title="Only displays active campaigns.">?</span></label>
							<select id="campaignId" class="form-control form-control-sm">
								<option value=""></option>
								<c:forEach items="${campaignList}" var="campaign">
									<option value="${campaign.campaignId}">${campaign.campaignYear}
										- ${campaign.campaignDescription}</option>
								</c:forEach>
							</select>
						</div>
					</div>
					<div class="form-row">
						<div class="form-group col-6 col-lg-3">
							<button type="button" class="btn btn-sm btn-success" id="createMailingList"><i class="fas fa-envelope-open-text"></i> Create Mailing List</button>
						</div>
					</div>
				</form>
			</div>
		</div>
      	
	</jsp:attribute>
</t:default>
		

<script>
	//Set menu link as active
	$("#mailingMenu").addClass("active");

	$(document).ready(function(){
		$('[data-toggle="tooltip"]').tooltip();
		
		$("#mailingType").change(function(){
			if($("#mailingType").val() == "Second") {
				$("#campaignRow").removeAttr("hidden");
			} else {
				$("#campaignRow").attr("hidden","hidden")
			}
		})
		
		$("#createMailingList").click(function(){
			var mailingType = $("#mailingType").val();
			var campaignId = $("#campaignId").val();
			var validate = 1;
			
			if(mailingType == "Second") {
				if(campaignId == ""){
					$("#campaignId").addClass("is-invalid");
					validate = 0;
				} else {
					$("#campaignId").removeClass("is-invalid");
					validate = 1
				}
			} else if(mailingType == "Initial") {
				validate = 1;
			}
			
			if(validate == 1) {
				window.location.href = "/Volytica/Fundraising/Mailing/CreateMailingFile?mailingType=" + mailingType + "&campaignId=" + campaignId;
			}
		});
	});
</script>