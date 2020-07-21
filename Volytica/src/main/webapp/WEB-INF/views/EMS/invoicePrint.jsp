<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!doctype html>
<html lang="en">
  <head>
    <!-- Required meta tags -->
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">

    <!-- Bootstrap CSS -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css" integrity="sha384-Vkoo8x4CGsO3+Hhxv8T/Q5PaXtkKtu6ug5TOeNV6gBiFeWPGFN9MuhOf23Q9Ifjh" crossorigin="anonymous">

    <title>Intercept Invoice - Print</title>
  </head>
  <body>
  	<div class="row">
	  	<div class="col-12">
	    	<h1 style="text-align: center"><b>Intercept Invoice</b></h1>
	    </div>
		<div class="col-5"> 
			<table class="table table-sm table-borderless" style="width: 100%">
				<tr>
					<td><b>ALS Provider:</b></td>
					<td>${invoice[0].alsProvider}</td>
				</tr>
				<tr>
					<td><b>Invoice Number:</b></td>
					<td>${invoice[0].invoiceNumber}</td>
				</tr>
				<tr>
					<td><b>Created:</b></td>
					<td>${invoice[0].created}</td>
				</tr>
			</table>
		</div>
		<div class="col-12">
			<table class="table table-sm table-striped" style="width: 100%">
				<tr style="text-align: left">
					<th>Date</th>
					<th>Intercept ID</th>
					<th> Patient Name</th>
					<th>Charge</th>
					<th>PCR ID</th>
				</tr>
				<c:forEach items="${payments}" var="payment">
					<tr>
						<td>${payment.interceptDate}</td>
						<td>${payment.externalSourceId}</td>
						<td>${payment.patientName}</td>
						<td>${payment.payment}</td>
						<td>${payment.externalPcrId}</td>
					</tr>
				</c:forEach>
				<tr>
					<td></td>
					<td></td>
					<td></td>
					<td><b>Total Payment:</b></td>
					<td><b>${invoice[0].invoiceTotal}</b></td>
				</tr>
			</table>
			
		</div>
	</div>
    <!-- Optional JavaScript -->
    <!-- jQuery first, then Popper.js, then Bootstrap JS -->
    <script src="https://code.jquery.com/jquery-3.4.1.slim.min.js" integrity="sha384-J6qa4849blE2+poT4WnyKhv5vZF5SrPo0iEjwBvKU7imGFAV0wwj1yYfoRSJoZ+n" crossorigin="anonymous"></script>
    <script src="https://cdn.jsdelivr.net/npm/popper.js@1.16.0/dist/umd/popper.min.js" integrity="sha384-Q6E9RHvbIyZFJoft+2mJbHaEWldlvI9IOYy5n3zV9zzTtmI3UksdQRVvoxMfooAo" crossorigin="anonymous"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/js/bootstrap.min.js" integrity="sha384-wfSDF2E50Y2D1uUdj0O3uMBJnjuUD4Ih7YwaYd1iqfktj0Uod8GCExl3Og8ifwB6" crossorigin="anonymous"></script>
  </body>
</html>
