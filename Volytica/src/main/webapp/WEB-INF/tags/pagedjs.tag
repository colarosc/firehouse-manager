<%@tag description="Overall print template" pageEncoding="UTF-8"%>
<%@attribute name="title" fragment="true"%>
<%@attribute name="buttonGroup" fragment="true"%>
<%@attribute name="content" fragment="true"%>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>

<!doctype html>
<html lang="en">
	<head>
	
		<link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css" integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
		
		<script src="https://unpkg.com/pagedjs/dist/paged.polyfill.js"></script>
		
		<style>
					
			#title {
				string-set: title element(text);
			}
			
			#subtitle {
				string-set: subtitle content(text);
			}
			
			@media print{
				h4 {
					font-size: 12px;
				}
				
				@page {
					size: letter;
					font-size: 10px;
					margin: 0.5in;
					
					@top-center {
						content: string(title);
					}
					
					@bottom-center {
						content: counter(page) " of " counter(pages);
					}
				}
			}
			
			.courier {
				font-family: Courier New,Courier,Lucida Sans Typewriter,Lucida Typewriter,monospace;
				font-weight: bold;
			}
		</style>
		
	</head>
	<body>
		<div  class="row">
			<div class="col-12 text-center d-none">
				<jsp:invoke fragment="title"/>
			</div>
		</div>
		
		<jsp:invoke fragment="content"/>
		
		<script src="https://code.jquery.com/jquery-3.4.1.min.js" integrity="sha256-CSXorXvZcTkaix6Yvo6HppcZGetbYMGWSFlBw8HfCJo=" crossorigin="anonymous"></script>
	</body>
</html>