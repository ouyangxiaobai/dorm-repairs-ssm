$(function() {

$("#bno").blur(
		function() {
			$("#bno_msg").empty();
			var name = $(this).val();
			if (name == "" || name == null) {
				$("#bno").after("<span id='bno_msg' style='color: red'>报修单号不能为空</span>");
			}
	});

$("#usersid").blur(
		function() {
			$("#usersid_msg").empty();
			var name = $(this).val();
			if (name == "" || name == null) {
				$("#usersid").after("<span id='usersid_msg' style='color: red'>学生不能为空</span>");
			}
	});

$("#address").blur(
		function() {
			$("#address_msg").empty();
			var name = $(this).val();
			if (name == "" || name == null) {
				$("#address").after("<span id='address_msg' style='color: red'>地址不能为空</span>");
			}
	});

$("#cateid").blur(
		function() {
			$("#cateid_msg").empty();
			var name = $(this).val();
			if (name == "" || name == null) {
				$("#cateid").after("<span id='cateid_msg' style='color: red'>维修类型不能为空</span>");
			}
	});

$("#reason").blur(
		function() {
			$("#reason_msg").empty();
			var name = $(this).val();
			if (name == "" || name == null) {
				$("#reason").after("<span id='reason_msg' style='color: red'>故障原因不能为空</span>");
			}
	});

$("#intro").blur(
		function() {
			$("#intro_msg").empty();
			var name = $(this).val();
			if (name == "" || name == null) {
				$("#intro").after("<span id='intro_msg' style='color: red'>故障描述不能为空</span>");
			}
	});

$("#employid").blur(
		function() {
			$("#employid_msg").empty();
			var name = $(this).val();
			if (name == "" || name == null) {
				$("#employid").after("<span id='employid_msg' style='color: red'>维修人不能为空</span>");
			}
	});







$('#sub').click(function(){
var bno = $("#bno").val();
var usersid = $("#usersid").val();
var address = $("#address").val();
var cateid = $("#cateid").val();
var reason = $("#reason").val();
var intro = $("#intro").val();
var employid = $("#employid").val();
$("#bno_msg").empty();
$("#usersid_msg").empty();
$("#address_msg").empty();
$("#cateid_msg").empty();
$("#reason_msg").empty();
$("#intro_msg").empty();
$("#employid_msg").empty();
if (bno == "" || bno == null) {
	$("#bno").after("<span id='bno_msg' style='color: red'>报修单号不能为空</span>");
	return false;
}
if (usersid == "" || usersid == null) {
	$("#usersid").after("<span id='usersid_msg' style='color: red'>学生不能为空</span>");
	return false;
}
if (address == "" || address == null) {
	$("#address").after("<span id='address_msg' style='color: red'>地址不能为空</span>");
	return false;
}
if (cateid == "" || cateid == null) {
	$("#cateid").after("<span id='cateid_msg' style='color: red'>维修类型不能为空</span>");
	return false;
}
if (reason == "" || reason == null) {
	$("#reason").after("<span id='reason_msg' style='color: red'>故障原因不能为空</span>");
	return false;
}
if (intro == "" || intro == null) {
	$("#intro").after("<span id='intro_msg' style='color: red'>故障描述不能为空</span>");
	return false;
}
if (employid == "" || employid == null) {
	$("#employid").after("<span id='employid_msg' style='color: red'>维修人不能为空</span>");
	return false;
}
});
$('#res').click(function() {
$("#bno_msg").empty();
$("#usersid_msg").empty();
$("#address_msg").empty();
$("#cateid_msg").empty();
$("#reason_msg").empty();
$("#intro_msg").empty();
$("#employid_msg").empty();
});

});
