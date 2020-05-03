<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<%@ include file="../Template/header.html" %>
<%@ include file="../Template/leftnav.jsp" %>

	 <main role="main" class="col-md-10 ml-sm-auto px-4">
      <div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
        <h1 class="h2">Mailings</h1>
        <div class="btn-toolbar mb-2 mb-md-0">
          <div class="btn-group mr-2">
            <!-- <button type="button" class="btn btn-sm btn-outline-secondary">Share</button>
            <button type="button" class="btn btn-sm btn-outline-secondary">Export</button> -->
          </div>
        </div>
      </div>
      	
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
      	
    </main>
  </div>
</div>

<%@ include file="../Template/footer.html" %>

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