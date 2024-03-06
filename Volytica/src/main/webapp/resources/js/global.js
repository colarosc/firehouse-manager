// Enable date picker
$(".datepicker").datepicker({
	format: 'mm/dd/yyyy',
	autoclose: true,
	todayHighlight: true
});

// Alert toast
function alertToast(alertType, alertMessage, timeout){
	
	var id = Date.now();
	var alertClass;
	
	if(alertType == null){
		alertClass = "";
	} else {
		alertClass = "bg-" + alertType;
	}
	
	if(timeout == null){
		timeout = 1000;
	} else {
		timeout = timeout * 1000;
	}
	
	var toast = ""
		+ "<div id='" + id + "' class='toast w-100' role='alert' style='z-index: 9999;'>"
		+ "<div class='toast-header " + alertClass + "'>"
		+ alertType.toUpperCase()
		+ "<button type='button' class='ml-2 mb-1 close' data-dismiss='toast'>&times;</button>"
		+ "</div>"
		+ "<div class='toast-body'>"
		+ alertMessage
		+ "</div>"
		+ "</div>"
		
	$("#alertToast").append(toast);
		
	$("#" + id).toast({ delay: timeout });
	$("#" + id).toast('show');
}

// Generic show modal
function showModal(modalSelector){
	$(modalSelector).modal("show");
}

// Clear form
function clearForm(form){
	$(form)[0].reset();
}

function requiredFieldsValidation(fields){
	
	
	
	var isValid = 1;
	
	for(let i = 0; i < fields.length; i++){
		if($(fields[i]).val() == ''){
			$(fields[i]).addClass('is-invalid');
			isValid = 0;
		} else {
			$(fields[i]).removeClass('is-invalid');
		}
	}
	
	return isValid;
}

function requiredTimesValidation(fields){
	
	var isValid = 1;
	
	var time;
	
	for(let i = 0; i < fields.length; i++){
		time = this.formatTime($(fields[i]).val());
		
		if(!time){
			$(fields[i]).addClass('is-invalid');
			isValid = 0;
		} else {
			$(fields[i]).removeClass('is-invalid');
		}
	}
	
	return isValid;
}