$(function() {

$("#buildingsname").blur(
		function() {
			$("#buildingsname_msg").empty();
			var name = $(this).val();
			if (name == "" || name == null) {
				$("#buildingsname").after("<span id='buildingsname_msg' style='color: red'>楼号不能为空</span>");
			}
	});

$("#manager").blur(
		function() {
			$("#manager_msg").empty();
			var name = $(this).val();
			if (name == "" || name == null) {
				$("#manager").after("<span id='manager_msg' style='color: red'>负责人不能为空</span>");
			}
	});

$("#contact").blur(
		function() {
			$("#contact_msg").empty();
			var name = $(this).val();
			if (name == "" || name == null) {
				$("#contact").after("<span id='contact_msg' style='color: red'>联系方式不能为空</span>");
			}
	});

$("#memo").blur(
		function() {
			$("#memo_msg").empty();
			var name = $(this).val();
			if (name == "" || name == null) {
				$("#memo").after("<span id='memo_msg' style='color: red'>备注不能为空</span>");
			}
	});







$('#sub').click(function(){
var buildingsname = $("#buildingsname").val();
var manager = $("#manager").val();
var contact = $("#contact").val();
var memo = $("#memo").val();
$("#buildingsname_msg").empty();
$("#manager_msg").empty();
$("#contact_msg").empty();
$("#memo_msg").empty();
if (buildingsname == "" || buildingsname == null) {
	$("#buildingsname").after("<span id='buildingsname_msg' style='color: red'>楼号不能为空</span>");
	return false;
}
if (manager == "" || manager == null) {
	$("#manager").after("<span id='manager_msg' style='color: red'>负责人不能为空</span>");
	return false;
}
if (contact == "" || contact == null) {
	$("#contact").after("<span id='contact_msg' style='color: red'>联系方式不能为空</span>");
	return false;
}
if (memo == "" || memo == null) {
	$("#memo").after("<span id='memo_msg' style='color: red'>备注不能为空</span>");
	return false;
}
});
$('#res').click(function() {
$("#buildingsname_msg").empty();
$("#manager_msg").empty();
$("#contact_msg").empty();
$("#memo_msg").empty();
});

});
