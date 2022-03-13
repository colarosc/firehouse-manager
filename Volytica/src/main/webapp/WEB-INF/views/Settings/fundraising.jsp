<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:default>
	<jsp:attribute name="title">
		Fundraising Settings
	</jsp:attribute>
	
	<jsp:attribute name="content">
		<div class="row">
			<div class="col-12">
				<nav>
				  <div class="nav nav-tabs" id="nav-tab" role="tablist">
				    <a class="nav-item nav-link active" id="nav-types-tab" data-toggle="tab" href="#nav-types" role="tab" aria-controls="nav-types" aria-selected="true">Types</a>
				    <a class="nav-item nav-link" id="nav-roles-tab" data-toggle="tab" href="#nav-roles" role="tab" aria-controls="nav-roles" aria-selected="false">Roles</a>
				    <a class="nav-item nav-link" id="nav-lists-tab" data-toggle="tab" href="#nav-lists" role="tab" aria-controls="nav-lists" aria-selected="false">Lists</a>
				  </div>
				</nav>
				<div class="tab-content" id="nav-tabContent">
				  <div class="tab-pane fade show active" id="nav-types" role="tabpanel" aria-labelledby="nav-atypes-tab">
				  	<div class="form-row mt-3">
				  		<div class="form-group col-md-2">
				  			<label for="inputEmail4">Type</label>
					  		<input type="text" class="form-control form-control-sm datepicker" id="inputEmail4">
				  		</div>
				  		<div class="form-group col-md-2">
				  			<label for="inputEmail4">Type</label>
      						<select id="" class="form-control form-control-sm">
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
								<input type="text" id="startDate" class="form-control form-control-sm datepicker" name="startDate" />
							</div>
				  		</div>
				  		<div class="form-group col-md-2">
				  			<label for="inputEmail4">Effective End</label>
      						<div class="input-group input-group-sm">
								<div class="input-group-prepend">
									<span class="input-group-text"><span class="oi oi-calendar"></span></span>
								</div>
								<input type="text" id="startDate" class="form-control form-control-sm datepicker" name="startDate" />
							</div>
				  		</div>
				  		<div class="form-group col-md-1">
				  			<label for="inputEmail4">Display Order</label>
      						<select id="" class="form-control form-control-sm">
      							<option></option>
      							<option value="1">Incident</option>
      							<option value="0">Non-incident</option>
      						</select>
				  		</div>
				  	</div>
				  	<div class="form-row">
					  	<div class="form-group col-md-2">
					  		<div class="form-check form-check-inline">
								<input class="form-check-input" type="checkbox" id="inlineCheckbox1" value="1">
								<label class="form-check-label" for="inlineCheckbox1">Fire Incident Number Required</label>
							</div>
						</div>
						<div class="form-group col-md-2">
							<div class="form-check form-check-inline">
								<input class="form-check-input" type="checkbox" id="inlineCheckbox2" value="1">
								<label class="form-check-label" for="inlineCheckbox2">EMS Incident Number Required</label>
							</div>
						</div>
					</div>
				  	<div class="row">
				  		<div class="col-12">
							<table class="table table-striped table-sm table-hover" id="">
								<thead>
									<tr>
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
				  <div class="tab-pane fade" id="nav-roles" role="tabpanel" aria-labelledby="nav-roles-tab">...</div>
				  <div class="tab-pane fade" id="nav-lists" role="tabpanel" aria-labelledby="nav-lists-tab">...</div>
				</div>
			</div>
		</div>
	</jsp:attribute>

</t:default>
	
<script>
	$(document).ready(function() {
		
	});
</script>

