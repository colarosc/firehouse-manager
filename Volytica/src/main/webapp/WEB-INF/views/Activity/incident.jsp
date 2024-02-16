<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>


<t:default>
	<jsp:attribute name="title">
		Incidents
	</jsp:attribute>
	
	<jsp:attribute name="buttonGroup">
		<div class="">
			<button id="addNewActivity" type="button" class="btn btn-success btn-sm"><span class="oi oi-plus"></span> New</button>
		</div>
	</jsp:attribute>
	
	<jsp:attribute name="content">
		<div class="row">
			<div class="col-12">
				<ul class="nav nav-tabs">
				  <li class="nav-item">
				  	<a class="nav-link active" id="open-tab" data-toggle="tab" href="#openTab" role="tab" aria-controls="openTab" aria-selected="true">Open</a>
				  </li>
				  <li class="nav-item">
				    <a class="nav-link" id="closed-tab" data-toggle="tab" href="#closedTab" role="tab" aria-controls="closedTab" aria-selected="false">Closed</a>
				  </li>
				  <li class="nav-item">
				    <a class="nav-link" id="imported-tab" data-toggle="tab" href="#importedTab" role="tab" aria-controls="importedTab" aria-selected="false">Imported</a>
				  </li>
				</ul>
				
				<div class="tab-content" id="incidentTabContent">
					<div class="tab-pane fade show active" id="openTab" role="tabpanel" aria-labelledby="open-tab">
						<br />
						<table id="openActivities" class="table table-striped table-sm" style="width: 100%">
							<thead>
								<tr>
									<th></th>
									<th>Type</th>
									<th>Date</th>
									<th>Location</th>
									<th>City</th>
									<th>Fire Inc. #</th>
									<th>EMS Inc. #</th>
								</tr>
							</thead>
							<tbody>
							
							</tbody>
						</table>
					</div>
					<div class="tab-pane fade show" id="closedTab" role="tabpanel" aria-labelledby="closed-tab">
						<br />
						<div class="row">
							<div class="col-md-12">
								<form:form id="activitySearchForm">
									<div class="form-row">
										<div class="form-group col-md-3 col-xl-2">
											<label for="startDate">Start Date</label>
											<div class="input-group input-group-sm">
												<div class="input-group-prepend">
													<span class="input-group-text"><span class="oi oi-calendar"></span></span>
												</div>
												<input type="text" id="startDate" class="form-control form-control-sm datepicker" />
											</div>
										</div>
										<div class="form-group col-md-3 col-xl-2">
											<label for="endDate">End Date</label>
											<div class="input-group input-group-sm">
												<div class="input-group-prepend">
													<span class="input-group-text"><span class="oi oi-calendar"></span></span>
												</div>
												<input type="text" id="endDate" class="form-control form-control-sm datepicker" />
											</div>
										</div>
										<div class="form-group col-md-2 col-xl-1">
											<label for="clearSearch" style="color: #FFFFFF;">. </label>
											<button type="button" id="clearSearch" name="clearSearch" class="btn btn-sm btn-secondary btn-block">
												Clear
											</button>
										</div>
										<div class="form-group col-md-2 col-xl-1">
											<label for="searchActivity" style="color: #FFFFFF;">. </label>
											<button type="button" id="searchActivity" class="btn btn-sm btn-success btn-block">Search</button>
										</div>
									</div>
								</form:form>
							</div>
						</div>
						
						<table id="closedActivities" class="table table-striped table-sm" style="width: 100%">
							<thead>
								<tr>
									<th></th>
									<th>Type</th>
									<th>Date</th>
									<th>Location</th>
									<th>City</th>
									<th>Fire Inc. #</th>
									<th>EMS Inc. #</th>
								</tr>
							</thead>
							<tbody>
							
							</tbody>
						</table>
					</div>
					<div class="tab-pane fade show" id="importedTab" role="tabpanel" aria-labelledby="imported-tab">
						<br />
						<div class="row">
							<div class="col-md-12">
								<form:form id="importedSearchForm">
									<div class="form-row">
										<div class="form-group col-md-3 col-xl-2">
											<label for="importedStartDate">Start Date</label>
											<div class="input-group input-group-sm">
												<div class="input-group-prepend">
													<span class="input-group-text"><span class="oi oi-calendar"></span></span>
												</div>
												<input type="text" id="importedStartDate" class="form-control form-control-sm datepicker" />
											</div>
										</div>
										<div class="form-group col-md-3 col-xl-2">
											<label for="importedEndDate">End Date</label>
											<div class="input-group input-group-sm">
												<div class="input-group-prepend">
													<span class="input-group-text"><span class="oi oi-calendar"></span></span>
												</div>
												<input type="text" id="importedEndDate" class="form-control form-control-sm datepicker" />
											</div>
										</div>
										<div class="form-group col-md-2 col-xl-1">
											<label for="clearImportedSearch" style="color: #FFFFFF;">. </label>
											<button type="button" id="clearImportedSearch" name="clearImportedSearch" class="btn btn-sm btn-secondary btn-block">
												Clear
											</button>
										</div>
										<div class="form-group col-md-2 col-xl-1">
											<label for="searchActivity" style="color: #FFFFFF;">. </label>
											<button type="button" id="searchImportedActivity" class="btn btn-sm btn-success btn-block">Search</button>
										</div>
									</div>
								</form:form>
							</div>
						</div>
						
						<table id="importedActivities" class="table table-striped table-sm" style="width: 100%">
							<thead>
								<tr>
									<th>Import ID</th>
									<th>Incident Date</th>
									<th>Location</th>
									<th>Created</th>
									<th>Updated</th>
								</tr>
							</thead>
							<tbody>
							
							</tbody>
						</table>
					</div>
				</div>
				
			</div>
		</div>
			
		<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="newIncidentModal">
			<div class="modal-dialog">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">New Incident</h5>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						<form:form id="newIncidentForm">
							<div class="form-row">
								<div class="form-group col-6">
									<label for="newActivityDate">Incident Date</label>
									<div class="input-group input-group-sm">
										<div class="input-group-prepend">
											<span class="input-group-text"><span class="oi oi-calendar"></span></span>
										</div>
										<input type="text" id="newActivityDate" class="form-control form-control-sm datepicker" placeholder="MM/DD/YYYY" readonly/>
									</div>
								</div>
								<div class="form-group col-6">
									<label for="newActivityTime">Incident Time</label>
									<div class="input-group input-group-sm">
										
										<div class="input-group-prepend">
											<span class="input-group-text"><span class="oi oi-clock"></span></span>
										</div>
										<select id="newActivityTimeHour" class="form-control form-control-sm">
											<option></option>
											<option>00</option>
											<option>01</option>
											<option>02</option>
											<option>03</option>
											<option>04</option>
											<option>05</option>
											<option>06</option>
											<option>07</option>
											<option>08</option>
											<option>09</option>
											<option>10</option>
											<option>11</option>
											<option>12</option>
											<option>13</option>
											<option>14</option>
											<option>15</option>
											<option>16</option>
											<option>17</option>
											<option>18</option>
											<option>19</option>
											<option>20</option>
											<option>21</option>
											<option>22</option>
											<option>23</option>
										</select>
										<span class="pl-1 pr-1"> <b>:</b> </span>
										<select id="newActivityTimeMinute" class="form-control form-control-sm">
											<option></option>
											<option>00</option>
											<option>01</option>
											<option>02</option>
											<option>03</option>
											<option>04</option>
											<option>05</option>
											<option>06</option>
											<option>07</option>
											<option>08</option>
											<option>09</option>
											<option>10</option>
											<option>11</option>
											<option>12</option>
											<option>13</option>
											<option>14</option>
											<option>15</option>
											<option>16</option>
											<option>17</option>
											<option>18</option>
											<option>19</option>
											<option>20</option>
											<option>21</option>
											<option>22</option>
											<option>23</option>
											<option>24</option>
											<option>25</option>
											<option>26</option>
											<option>27</option>
											<option>28</option>
											<option>29</option>
											<option>30</option>
											<option>31</option>
											<option>32</option>
											<option>33</option>
											<option>34</option>
											<option>35</option>
											<option>36</option>
											<option>37</option>
											<option>38</option>
											<option>39</option>
											<option>40</option>
											<option>41</option>
											<option>42</option>
											<option>43</option>
											<option>44</option>
											<option>45</option>
											<option>46</option>
											<option>47</option>
											<option>48</option>
											<option>49</option>
											<option>50</option>
											<option>51</option>
											<option>52</option>
											<option>53</option>
											<option>54</option>
											<option>55</option>
											<option>56</option>
											<option>57</option>
											<option>58</option>
											<option>59</option>
										</select>
									</div>
								</div>
							</div>
						</form:form>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
						<button id="saveNewActivity" type="button" class="btn btn-success btn-sm">Save</button>
					</div>
				</div>
			</div>
		</div>
		
		<%@ include file="../Staff/staffActivityReportModal.jsp" %>
		
		<%@ include file="importDetailModal.jsp" %>
		
	</jsp:attribute>
</t:default>

<script type="text/javascript" src="${pageContext.request.contextPath}/resources/js/activity.js"></script>

<script>
	$(document).ready(function() {
		$('#spinner').show();
		
		activity = new activity();
		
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
		
		// Clear import search form
		$("#clearImportedSearch").click(function(){
			$("#importedSearchForm")[0].reset();
		});
		
		// Submit search
		$("#activitySearchForm").keyup(function(){
			if(event.keyCode === 13){
				$("#searchActivity").click();
			}
		});
		
		// Submit search
		$("#importedSearchForm").keyup(function(){
			if(event.keyCode === 13){
				$("#searchImportedActivity").click();
			}
		});
		
		// Open new activity modal
		$("#addNewActivity").click(function(){
			$("#newIncidentModal").modal("show");
		});
		
		// Load open incident table
		$("#openActivities").dataTable({
			ajax : {
				url : "${pageContext.request.contextPath}/Activity/GetOpenActivities",
				data: function(d){
					d.isIncident = 1	
				},
				dataSrc : ""
			},
			order : [ [ 2, "desc" ] ],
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
				{data : "activityType", responsivePriority: 1}, 
				{data : "activityDate", responsivePriority: 2, type: "date"}, 
				{data : "incidentLocation", responsivePriority: 3},
				{data : "city", responsivePriority: 4},
				{data : "fireIncidentNumber", responsivePriority: 5},
				{data : "emsIncidentNumber", responsivePriority: 6}
			]
		});
		
		// Load closed incident table
		$("#closedActivities").dataTable({
			ajax : {
				url : "${pageContext.request.contextPath}/Activity/GetClosedActivities",
				async: true,
				data: function(d){
					d.startDate = $("#startDate").val();
					d.endDate = $("#endDate").val();
					d.isIncident = 1;
				},
                dataSrc: ""
 			},
			order : [ [ 2, "desc" ] ],
			responsive : true,
			stateSave: true,
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			columns : [ 
				{
					render: function(data,type,full){return "<a href='${pageContext.request.contextPath}/Activity/IncidentDetail?activityId=" + full["activityId"] + "'><i class='fas fa-external-link-alt'></i></a>"},
					orderable: false
				},
				{data: "activityType"}, 
				{data: "activityDate", type: "date"}, 
				{data: "incidentLocation"},
				{data: "city"},
				{data: "fireIncidentNumber"},
				{data: "emsIncidentNumber"}
			],
			columnDefs: [
				{ type: 'date', 'targets': [2] }
			]
		});
		
		// Load imported incident table
		$("#importedActivities").dataTable({
			ajax : {
				url : "${pageContext.request.contextPath}/Activity/GetImportedActivities",
				async: true,
				data: function(d){
					d.startDate = $("#importedStartDate").val();
					d.endDate = $("#importedEndDate").val();
				},
                dataSrc: ""
 			},
			order : [ [ 2, "desc" ] ],
			responsive : true,
			stateSave: true,
			processing: true,
	        language: {

	            processing: '<div class="spinner-border text-primary"><span class="sr-only"> </span></div>'
	        },
			columns : [ 
				{
					render: function(data,type,full){return "<a href='#' id='importDetail' activityimportid='" + full["activityImportId"] + "'><i class='fas fa-external-link-alt'></i></a>"},
					orderable: false,
					respoonsivePriority: 1
				},
				{data: "incidentDate", type: "date"}, 
				{data: "incidentLocation"},
				{data: "created", type: "date"},
				{data: "updated", type: "date"}
			],
			columnDefs: [
				{ type: 'date', 'targets': [2] }
			]
		});
		
		// Search closed activies
		$("#searchActivity").click(function(){
			$("#closedActivities").DataTable().ajax.reload();
		});
		
		// Search imported activies
		$("#searchImportedActivity").click(function(){
			$("#importedActivities").DataTable().ajax.reload();
		});
		
		// Save new activity
		$("#saveNewActivity").click(function(){
			activity.addNewActivity($("#newActivityDate").val(), $("#newActivityTimeHour").val(), $("#newActivityTimeMinute").val(),1);
		});
		
		// Run staff activity report
		$("#runStaffActivityReport").click(function(){
			var startDate = $("#staffActivityReportStartDate").val();
			var startHour = activity.formatTime($("#staffActivityReportStartTime").val());
			var endDate = $("#staffActivityReportEndDate").val();
			var endHour = activity.formatTime($("#staffActivityReportEndTime").val());
			
			var isValid1 = 0;
			var isValid2 = 0;
			
			isValid1 = activity.checkRequiredFields(["#staffActivityReportStartDate","#staffActivityReportEndDate"]);
			isValid2 = activity.checkRequiredTimes(["#staffActivityReportStartTime","#staffActivityReportEndTime"]);
			
			if(isValid1 == 1 && isValid2 == 1){
				
				startDate = startDate + " " + startHour;
				endDate = endDate + " " + endHour;
				
				open("${pageContext.request.contextPath}/Activity/PrintStaffActivity?startDate=" + startDate + "&endDate=" + endDate);
			}
		});
		
		// Show import detail modal
		$(document).on("click", "#importDetail", function() {
			
			var activityImportId = $(this).attr("activityimportid");
			
			importDetail = activity.getActivityImportDetail(activityImportId);
			$("#messageText").html(importDetail);
			$("#importDetailModal").modal("show");
		});
	});
</script>