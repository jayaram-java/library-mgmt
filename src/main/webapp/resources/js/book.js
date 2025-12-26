$(document).ready(function() {
	
	const token = localStorage.getItem("accessToken");

    if (token) {
        $.ajaxSetup({
            headers: {
                "Authorization": "Bearer " + token
            }
        });
    }


	bookdataTable();

   let $loading = $('#loading').hide();

	$(document).ajaxStart(function() {
		$loading.show();
	}).ajaxStop(function() {
		$loading.hide();
	});
	
	$('#refreshPage').click(function() {
		window.location.reload();
	});
	
	$('#addBookDetails').click(function() {
		$("#myForm").show();
	});
	
	$('#saveBookDetails').click(function() {

		let id = $("#bookid").val();
		let title = $("#bookName").val();
		let author = $("#author").val();
		let available = $("#available").val();
		let category = $("#category").val();
	

		if (title != "" && title != null && author != "" && author != null && category != "" && category != null) {

			let details = {
				"id": id,
				"title": title,
				"author": author,
				"available": available,
				"category": category
				
			}

			if (id == "") {

				$.ajax({
					url: "api/book/add",
					type: "POST",
					dataType: 'json',
					contentType: "application/json",
					data: JSON.stringify(details),

					success: function(data) {

						swal({
							title: "",
							text: "Save Successfully.",
							type: "success",
							confirmButtonColor: '#DD6B55',
							confirmButtonText: 'Ok',
						}, function(isConfirm) {

							if (isConfirm) {
								window.location.reload();
							} else {

							}
						});

					}
				});

			} else {
				$.ajax({
					url: "api/book/update",
					type: "PUT",
					dataType: 'json',
					contentType: "application/json",
					data: JSON.stringify(details),
					success: function(data) {
						swal({
							title: "",
							text: "updated Successfully.",
							type: "success",
							confirmButtonColor: '#DD6B55',
							confirmButtonText: 'Ok',
						}, function(isConfirm) {
							if (isConfirm) window.location.reload();
						});
					},
					error: function(xhr, status, error) {
						console.error("Update failed:", status, error);
					}
				});
			}


		} else {
			swal({
				title: "",
				text: "Please enter a mandatory fields",
				type: "warning",
			});

		}
	});
	
});
function bookdataTable() {

	$('#bookdataTable').dataTable(
		{
			//http://localhost:8084/library-mgmt/api/book/all
			"ajax": {
				"url": "api/book/all",
				"type": 'GET',
				"datatype": "json",
				"dataSrc": ""
			},
			"columns": [
				{
					"data": "id"
				},
				{
					"data": "title"
				},
				{
					"data": "author"
				},
				{
					"data": "category"
				},
				{
					"data": "available"
				},
				 {
					'mRender': function(data, type, row, meta) {
						let id = row.id;
						return '<a href="#" type="buttonclick" class="button" onclick="getbyID(' + id + ')">Edit</a>';
					}
				}


			],

		});

}


function getbyID(id){

	$("#bookid").val(id);
	
	// http://localhost:8084/library-mgmt/api/book/id=1
	
	$.ajax({
		url : "api/book/"+id,
		type :"GET",
		data :{
			'id' : id,
		},
		success : function(data) {
			
			$("#bookName").val(data.title);
			$("#author").val(data.author);
			$("#category").val(data.category);
			$("#available").val(data.available.toString());
			
			$("#saveBookDetails").val("Update");

			$( "#myForm" ).show();

		}
	});

}

function refreshPage(){
    window.location.reload();
} 


