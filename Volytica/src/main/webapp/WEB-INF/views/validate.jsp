<!DOCTYPE html>
<html lang="en">
<head>
  <title>Bootstrap Example</title>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.0/css/bootstrap.min.css">
  <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.4.1/jquery.min.js"></script>
  <script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.0/js/bootstrap.min.js"></script>
  <script type="text/javascript" charset="utf8" src="https://cdn.jsdelivr.net/npm/jquery-validation@1.19.0/dist/jquery.validate.min.js"></script>
  
  <style>
    /* Remove the navbar's default margin-bottom and rounded borders */ 
    .navbar {
      margin-bottom: 0;
      border-radius: 0;
    }
    
    /* Set height of the grid so .sidenav can be 100% (adjust as needed) */
    .row.content {height: 450px}
    
    /* Set gray background color and 100% height */
    .sidenav {
      padding-top: 20px;
      background-color: #f1f1f1;
      height: 100%;
    }
    
    /* Set black background color, white text and some padding */
    footer {
      background-color: #555;
      color: white;
      padding: 15px;
    }
    
    /* On small screens, set height to 'auto' for sidenav and grid */
    @media screen and (max-width: 767px) {
      .sidenav {
        height: auto;
        padding: 15px;
      }
      .row.content {height:auto;} 
    }
  </style>
</head>
<body>

<nav class="navbar navbar-inverse">
  <div class="container-fluid">
    <div class="navbar-header">
      <button type="button" class="navbar-toggle" data-toggle="collapse" data-target="#myNavbar">
        <span class="icon-bar"></span>
        <span class="icon-bar"></span>
        <span class="icon-bar"></span>                        
      </button>
      <a class="navbar-brand" href="#">Logo</a>
    </div>
    <div class="collapse navbar-collapse" id="myNavbar">
      <ul class="nav navbar-nav">
        <li class="active"><a href="#">Home</a></li>
        <li><a href="#">About</a></li>
        <li><a href="#">Projects</a></li>
        <li><a href="#">Contact</a></li>
      </ul>
      <ul class="nav navbar-nav navbar-right">
        <li><a href="#"><span class="glyphicon glyphicon-log-in"></span> Login</a></li>
      </ul>
    </div>
  </div>
</nav>
  
<div class="container-fluid text-center">    
  <form modelAttribute="campaignForm" id="campaignForm" name="campaignForm" method="post">
			<div class="form-row">
				<div class="form-group col-6">
					 <label for="campaignYear">Campaign Year</label>
					 <input type="text" id="campaignYear" name="campaignYear" class="form-control form-control-sm" maxlength="4" size="4" />
				</div>
				<div class="form-group col-6">
					<label for="campaignStatus">Status</label>
				 	<select class="form-control form-control-sm" id="campaignStatus">
						<option value=""></option>
						<option value="Active">Active</option>
						<option value="Completed">Completed</option>
					</select>
				</div>
			</div>
			<div class="form-row">
				<div class="form-group col-12">
					<label for="campaignDescription">Campaign Description</label>
					<input type="text" id="campaignDescription" class="form-control form-control-sm" maxlength="2000" />
				</div>
			</div>
			<input type="hidden" id="campaignId" value="0" />
			<input type="submit" value="Submit" />
		</form>
</div>

<footer class="container-fluid text-center">

</footer>

<script>
	$(document).ready(function(){
		$("#campaignForm").validate({
			rules: {
				campaignYear: {
					required: true
				}
			},
			messages: {
				campaignYear: "Required Field"
			}
		});
		
		$("#campaignForm").validate().form();
	});
</script>


</body>
</html>