package com.entity;
import com.util.VeDate;
public class Users {
	private String usersid = "U"+VeDate.getStringId();//生成主键编号
	private String username;//用户名
	private String password;//密码
	private String realname;//姓名
	private String sex;//性别
	private String birthday;//出生日期
	private String buildingsid;//宿舍楼
	private String rooms;//宿舍
	private String contact;//联系方式
	private String status;//状态
	private String regdate;//注册日期
	private String buildingsname;// 映射数据
	public String getUsersid() { return usersid; }
	public void setUsersid(String usersid) { this.usersid = usersid; }
	public String getUsername() { return this.username; }
	public void setUsername(String username) { this.username = username; }
	public String getPassword() { return this.password; }
	public void setPassword(String password) { this.password = password; }
	public String getRealname() { return this.realname; }
	public void setRealname(String realname) { this.realname = realname; }
	public String getSex() { return this.sex; }
	public void setSex(String sex) { this.sex = sex; }
	public String getBirthday() { return this.birthday; }
	public void setBirthday(String birthday) { this.birthday = birthday; }
	public String getBuildingsid() { return this.buildingsid; }
	public void setBuildingsid(String buildingsid) { this.buildingsid = buildingsid; }
	public String getRooms() { return this.rooms; }
	public void setRooms(String rooms) { this.rooms = rooms; }
	public String getContact() { return this.contact; }
	public void setContact(String contact) { this.contact = contact; }
	public String getStatus() { return this.status; }
	public void setStatus(String status) { this.status = status; }
	public String getRegdate() { return this.regdate; }
	public void setRegdate(String regdate) { this.regdate = regdate; }
	public String getBuildingsname() { return this.buildingsname; }
	public void setBuildingsname(String buildingsname) { this.buildingsname = buildingsname; }

// 重载方法 生成JSON类型字符串 
@Override
public String toString() {
return "Users [usersid="+this.usersid+", username="+this.username+", password="+this.password+", realname="+this.realname+", sex="+this.sex+", birthday="+this.birthday+", buildingsid="+this.buildingsid+", rooms="+this.rooms+", contact="+this.contact+", status="+this.status+", regdate="+this.regdate+", buildingsname="+this.buildingsname+"]";
}



}




