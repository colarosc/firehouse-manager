<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>

<table>
	<tr>
		<th>ID</th>
		<th>Location</th>
	</tr>
		<c:forEach var="viewClaims" items="${inclist}">
			<tr>
				<td>${viewClaims.incidentId}</td>
				<td>${viewClaims.incidentLocation}</td>
			<tr> 
		</c:forEach>
</table>

</html>