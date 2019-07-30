<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<%@ include file="../Template/header.html" %>
<%@ include file="../Template/leftnav.html" %>

    <main role="main" class="col-md-9 ml-sm-auto col-lg-10 px-4">
      <div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
        <h1 class="h2">Donors</h1>
        <div class="btn-toolbar mb-2 mb-md-0">
          <div class="btn-group mr-2">
            <!-- <button type="button" class="btn btn-sm btn-outline-secondary">Share</button>
            <button type="button" class="btn btn-sm btn-outline-secondary">Export</button> -->
          </div>
        </div>
      </div>
      		<div class="row">
				<div class="col-xl">
					<div id="donorSearch">
						<form id="donorSearchForm" name="donorSearchForm">
							<div class="form-row">
								<div class="form-group col-md-1">
									<label for="searchDonorId">Donor ID</label>
									<input type="text" id="searchDonorId" name="donorId" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-2">
									<label for="searchDonors" style="color: #FFFFFF;">. </label>
									<button type="button" id="searchDonors" name="searchDonors" class="btn btn-sm btn-primary btn-block">
										Search
									</button>
								</div>
								<div class="form-group col-md-2">
									<label for="clearSearch" style="color: #FFFFFF;">. </label>
									<button type="button" id="clearSearch" name="clearSearch" class="btn btn-sm btn-secondary btn-block">
										Clear Search
									</button>
								</div>
								<div class="form-group col-md-2">
									<label for="addDonor" style="color: #FFFFFF;">. </label>
									<button type="button" id="addDonor" class="btn btn-sm btn-success btn-block">Add Donor</button>
								</div>
							</div>
							<div class="form-row">
								<div class="form-group col-md-3">
									<label for="searchBusinessName">Business Name</label>
									<input type="text" id="searchBusinessName" name="businessName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-2">
									<label for="searchPhoneNumber">Phone Number</label>
									<input type="text" id="searchPhoneNumber" name="phoneNumber" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-6">
									<label for="searchAddress1">Address 1</label>
									<input type="text" id="searchAddress1" name="address1" class="form-control form-control-sm" />
								</div>
							</div>
							<div class="form-row">
								<div class="form-group col-md-2">
									<label for="searchFirstName">FirstName</label>
									<input type="text" id="searchFirstName" name="firstName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-1">
									<label for="searchMiddleInitial">MI</label>
									<input type="text" id="searchMiddleInitial" name="middleInitial" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-2">
									<label for="searchLastName">Last Name</label>
									<input type="text" id="searchLastName" name="LastName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-6">
									<label for="searchAddress1">Address 2</label>
									<input type="text" id="searchAddress2" name="address2" class="form-control form-control-sm" />
								</div>
							</div>
							<div class="form-row">
								<div class="form-group col-md-2">
									<label for="searchOtherFirstName">Other First Name</label>
									<input type="text" id="searchOtherFirstName" name="otherFirstName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-1">
									<label for="searchOtherMiddleInitial">Other MI</label>
									<input type="text" id="searchOtherMiddleInitial" name="otherMiddleInitial" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-2">
									<label for="searchOtherLastName">Other Last Name</label>
									<input type="text" id="searchOtherLastName" name="otherLastName" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-2">
									<label for="searchCity">City</label>
									<input type="text" id="searchCity" name="city" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-2">
									<label for="searchState">State</label>
									<input type="text" id="searchState" name="state" class="form-control form-control-sm" />
								</div>
								<div class="form-group col-md-2">
									<label for="searchZipCode">Zip Code</label>
									<input type="text" id="searchZipCode" name="zipCode" class="form-control form-control-sm" />
								</div>
							</div>
						</form>
					</div>
				</div>
			</div>
			<br />
			<div class="row">
				<div class="col-xl">
					<table id="donorList" class="table table-striped table-sm table-hover table-bordered">
						<thead>
							<tr>
								<th>ID</th>
								<th>Name</th>
								<th>Address</th>
								<th>City</th>
								<th>State</th>
							</tr>
						</thead>
						<tbody>
						
						</tbody>
					</table>
				</div>
			</div>

    </main>
  </div>
</div>

		<%@ include file="donorModal.jsp" %>
		
		<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="confirmDeleteModal">
			<div class="modal-dialog  modal-sm">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">Confirm Delete</h5>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						<div class="form-row">
							<div class="col text-center">
								 Are you sure you want to delete this donor?
							</div>
						</div>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal">Close</button>
						<button id="deleteDonorConfirm" type="button" class="btn btn-danger btn-sm">Delete</button>
					</div>
				</div>
			</div>
		</div>

		<div class="modal fade" tabindex="-1" role="dialog" aria-hidden="true" id="confirmDeleteCommentModal">
			<div class="modal-dialog  modal-sm">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">Confirm Delete</h5>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						<div class="form-row">
							<div class="col text-center">
								 Are you sure you want to delete this donor comment?
							</div>
						</div>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary btn-sm" data-dismiss="modal" id="closeDeleteDonorComment">Close</button>
						<button id="deleteDonorCommentConfirm" type="button" class="btn btn-danger btn-sm">Delete</button>
					</div>
				</div>
			</div>
		</div>


<%@ include file="../Template/footer.html" %>

<script src="${pageContext.request.contextPath}/js/donor.js"></script>