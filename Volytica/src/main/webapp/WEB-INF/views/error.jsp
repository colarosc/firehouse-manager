<%@ include file="Template/header.html" %>

<main role="main">

<div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 m-5">
  <h1 class="h2"></h1>
  <div class="btn-toolbar mb-2 mb-md-0">
    <div class="btn-group mr-2">

    </div>    
  </div>
</div>

<div class="row m-100">
	<div class="col-12 text-center">
		<h1><i class="fas fa-exclamation-triangle text-danger"></i> ${errorCode}</h1>
	</div>
</div>
<div class="row">
	<div class="col-12 text-center">
		<h3>${errorMessage}</h3>
	</div>
</div>
<div class="row">
	<div class="col-12 text-center">
		<p>${errorDetail}</p>
	</div>
</div>

</main>

<%@ include file="Template/footer.html" %>