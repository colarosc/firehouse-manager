<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>

<html>

<head>
<title>Volytica - Data Management</title>
</head>
<body>
<div>
<h3>EMS Operations Management</h3>

<c:forEach var="viewClaims" items="${claims}">
	${claims.incidentLocation} <br />
</c:forEach>

</div>
</body>
</html>