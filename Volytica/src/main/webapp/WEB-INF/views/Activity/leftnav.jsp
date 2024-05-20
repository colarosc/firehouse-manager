<li class="nav-item">
	<a id="incidentMenu" class="nav-link" href="${pageContext.request.contextPath}/Activity/Incidents"><i class="fas fa-burn" style="color: red"></i> Incidents</a>
</li>
<li class="nav-item">
	<a id="nonIncidentMenu" class="nav-link" href="${pageContext.request.contextPath}/Activity/NonIncidents"><i class="far fa-bookmark" style="color: #1B4F72"></i> Activities</a>
</li>
<li class="nav-item">
	<a id="staffActivityReportLink" class="nav-link" href="#" onclick="$('#staffActivityReportModal').modal('show')"><i class="fas fa-running" style="color: green"></i> Staff Activity Report</a>
</li>
<li class="nav-item">
	<a id="listWithRoles" class="nav-link" href="${pageContext.request.contextPath}/Activity/IncidentListWithRoles"><i class="fas fa-clipboard-check" style="color: #9db70c"></i> Role Assignment List</a>
</li>
<li class="nav-item">
	<a id="exportIncidentData" class="nav-link" href="#" onclick="location.href='${pageContext.request.contextPath}/Activity/ExportIncidentData'"><i class="fas fa-file-export" style="color: #1dcc2a"></i> Export Incident Data</a>
</li>
<li class="nav-item">
	<a id="activitySettings" class="nav-link" href="${pageContext.request.contextPath}/Settings/Activity"><i class="fas fa-cog" style="color: #000000"></i> Settings</a>
</li>