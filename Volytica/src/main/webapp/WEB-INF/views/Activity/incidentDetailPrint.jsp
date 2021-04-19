<%@page import="java.util.function.Predicate"%>
<%@page import="org.hibernate.dialect.function.PositionSubstringFunction"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Iterator"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>


<t:print>
	<jsp:attribute name="title">
		<h3><b>Incident Report</b></h3>
	</jsp:attribute>

	<jsp:attribute name="content">
		
		<div class="row">
			<div class="col-12 text-center"><b>Incident Type:</b> ${activityDetail.activityType}</div>
		</div>
		
		<br>
		
		<div class="row">
			<div class="col-4 pb-2 pt-2 border border-dark"><b>Date:</b> <span class="courier pl-3">${activityDetail.activityDate} ${activityDetail.activityTime}</span></div>
			<div class="col-4 pb-2 pt-2 border border-dark"><b>Fire Inc. #:</b> <span class="courier pl-3">${activityDetail.fireIncidentNumber}</span></div>
			<div class="col-4 pb-2 pt-2 border border-dark"><b>EMS Inc. #:</b> <span class="courier pl-3">${activityDetail.emsIncidentNumber}</span></div>
		</div>
		
		<div class="row">
			<div class="col-8 pb-2 pt-2 border border-dark"><b>Location:</b> <span class="courier pl-3">${activityDetail.incidentLocation}</span></div>
			<div class="col-4 pb-2 pt-2 border border-dark"><b>City:</b> <span class="courier pl-3">${activityDetail.city}</span></div>
		</div>
		
		<div class="row">
			<div class="col-12 pb-2 pt-2 border border-dark"><b>Comment:</b> <span class="courier pl-3">${activityDetail.comment}</span></div>
		</div>
		
		<div class="row">
			<div class="col-4 pb-2 pt-2 border border-dark"><b>Outcome:</b> <span class="courier pl-3">${activityDetail.outcome}</span></div>
			<div class="col-4 pb-2 pt-2 border border-dark"><b>Destination:</b> <span class="courier pl-3">${activityDetail.destination}</span></div>
			<div class="col-4 pb-2 pt-2 border border-dark"><b>ALS:</b> <span class="courier pl-3">${activityDetail.als}</span></div>
		</div>
		
		<br>
		
		<div class="row">
			<c:forEach items="${apparatus}" var="app">
				<c:if test="${app.isApparatus == 1}">
					<div class="col-4 mb-4"><h4 class="text-center bg-secondary text-white p-2">${app.assignmentName}</h4>
					<c:forEach items="${positions}" var="pos">
						<c:if test="${app.assignmentId == pos.assignmentId}">
							<div class="row">
								<div class="col-2">${pos.positionAbbreviation}</div>
								<div class="col-10"><span class="courier">${pos.staffName}</span></div>
							</div>
						</c:if>
					</c:forEach>
					</div>
				</c:if>
			</c:forEach>
		</div>
		
		<hr />

		<div class="row">
			<div class="col-8">
				<c:forEach items="${apparatus}" var="app">
					<c:if test="${app.isApparatus == 0}">
						<div class="col-12 mb-4"><h4 class="text-center bg-secondary text-white p-2">${app.assignmentName}</h4>
							<div class="row">
								<c:forEach items="${assignments}" var="a">
									<c:if test="${app.positionName == a.positionName}">
										<div class="col-4"><span class="courier">${a.staffName}</span></div>
									</c:if>
								</c:forEach>
							</div>
						</div>
					</c:if>
				</c:forEach>
			</div>
		</div>
		
		<div class="row">
			<div class="col-4 pb-2 pt-2 border border-dark"><b>Record Status:</b>
				<span class="courier pl-3">
					${activityDetail.locked == 1 ? "Locked" : "Unlocked"}
				</span>
			</div>
			<div class="col-4 pb-2 pt-2 border border-dark"><b>Created:</b> <span class="courier pl-3">${activityDetail.created}</span></div>
			<div class="col-4 pb-2 pt-2 border border-dark"><b>Updated:</b> <span class="courier pl-3">${activityDetail.updated}</span></div>
		</div>
		
	</jsp:attribute>
</t:print>