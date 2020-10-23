<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>


<t:default>
	<jsp:attribute name="title">
		Activity
	</jsp:attribute>
	
	<jsp:attribute name="buttonGroup">
		<div class="">
			<button type="button" class="btn btn-success btn-sm" <c:if test="${activityDetail.locked == 1}">disabled</c:if>><i class="far fa-save" aria-hidden="true"></i> Save</button>
			<c:if test="${activityDetail.locked == 0}"><button id="lockActivity"  type="button" class="btn btn-primary btn-sm"><span class="oi oi-lock-locked"></span> Lock</button></c:if>
			<c:if test="${activityDetail.locked == 1}"><button id="unlockActivity" type="button" class="btn btn-warning btn-sm"><span class="oi oi-lock-unlocked"></span> Unlock</button></c:if>
			<button type="button" class="btn btn-secondary btn-sm"><span class="oi oi-print"></span> Print</button>
			<button type="button" class="btn btn-danger btn-sm" <c:if test="${activityDetail.locked == 1}">disabled</c:if>><span class="oi oi-trash"></span> Delete</button>
		</div>
	</jsp:attribute>
	
	<jsp:attribute name="content">
		<form:form id="nonIncidentForm">
			<fieldset id="disable" <c:if test="${activityDetail.locked == 1}">disabled</c:if>>
				<div class="row">
					<div class="form-group col-lg-2 col-md-3">
						<label for="activityType">Activity Type</label> 
						<select id="activityType" class="form-control form-control-sm" >
							<option value=""></option>
							<c:forEach items="${activityType}" var="type">
								<option value="${type.activityTypeId}" ${type.activityTypeId == activityDetail.activityTypeId ? 'selected="selected"' : ''}>${type.activityType}</option>
							</c:forEach>
						</select>
					</div>
					<div class="form-group col-lg-2 col-md-3 col-6">
						<label for="activityDate">Date</label> 
						<input type="text" id="activityDate" class="form-control form-control-sm datepicker" value="${activityDetail.activityDate}" />
					</div>
					<div class="form-group col-lg-2 col-md-3 col-6">
						<label for="activityTime">Time</label> 
						<input type="text" id="activityTime" class="form-control form-control-sm" value="${activityDetail.activityTime}" />
					</div>
					<div class="form-group col-lg-2 col-md-3 col-6">
						<label for="activityTime">Point Hours</label> 
						<input type="text" id="activityHours" class="form-control form-control-sm" value="" />
					</div>
					<div class="form-group col-12">
						<label for="comment">Comment</label> <input type="text"
							id="comment" class="form-control form-control-sm" value="${activityDetail.comment}" />
					</div>
				</div>
				<hr>
				<div class="row">
					<c:forEach items="${staff}" var="s">
						<div class="col-xl-2 col-lg-3 col-md-4 col-sm-6 p-3 highlight">
							<div class="form-check form-check-inline">
							 	<input class="form-check-input" type="checkbox" id="inlineCheckbox${s.staffId}" value="option1">
							 	<label class="form-check-label ml-3" for="inlineCheckbox${s.staffId}"> ${s.displayName}</label>
							</div>
						</div>
					</c:forEach>
				</div>
			</fieldset>
		</form:form>
	</jsp:attribute>
</t:default>

<script>
	$(document).ready(function() {
		
		// Set tab on page load
		var url = document.location.toString();
		if (url.match('#')) {
			$('.nav-tabs a[href="#' + url.split('#')[1] + '"]').tab('show');
		} 	
				
		$('.nav-tabs a').on('shown.bs.tab', function (e) {
			window.location.hash = e.target.hash;
		})
		
		// Clear search form
		$("#clearSearch").click(function(){
			$("#activitySearchForm")[0].reset();
		});
		
		// Enable date picker
		$(".datepicker").datepicker({
			format: 'mm/dd/yyyy',
			autoclose: true,
			todayHighlight: true
		});
		
		// Highlight selected
		$(':checkbox').change(function(){
			var x = $(this).prop("checked");
			
			if(x == true){
				$(this).closest(".highlight").addClass("bg-warning");
			} else {
				$(this).closest(".highlight").removeClass("bg-warning");
			}
		});
	});
</script>