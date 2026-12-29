package com.entity;
import com.util.VeDate;
public class Broken {
	private String brokenid = "B"+VeDate.getStringId();//生成主键编号
	private String bno;//报修单号
	private String usersid;//学生
	private String address;//地址
	private String cateid;//维修类型
	private String reason;//故障原因
	private String intro;//故障描述
	private String employid;//维修人
	private String status;//状态
	private String addtime;//日期
	private String realname;// 映射数据
	private String catename;// 映射数据
	private String employname;// 映射数据
	public String getBrokenid() { return brokenid; }
	public void setBrokenid(String brokenid) { this.brokenid = brokenid; }
	public String getBno() { return this.bno; }
	public void setBno(String bno) { this.bno = bno; }
	public String getUsersid() { return this.usersid; }
	public void setUsersid(String usersid) { this.usersid = usersid; }
	public String getAddress() { return this.address; }
	public void setAddress(String address) { this.address = address; }
	public String getCateid() { return this.cateid; }
	public void setCateid(String cateid) { this.cateid = cateid; }
	public String getReason() { return this.reason; }
	public void setReason(String reason) { this.reason = reason; }
	public String getIntro() { return this.intro; }
	public void setIntro(String intro) { this.intro = intro; }
	public String getEmployid() { return this.employid; }
	public void setEmployid(String employid) { this.employid = employid; }
	public String getStatus() { return this.status; }
	public void setStatus(String status) { this.status = status; }
	public String getAddtime() { return this.addtime; }
	public void setAddtime(String addtime) { this.addtime = addtime; }
	public String getRealname() { return this.realname; }
	public void setRealname(String realname) { this.realname = realname; }
	public String getCatename() { return this.catename; }
	public void setCatename(String catename) { this.catename = catename; }
	public String getEmployname() { return this.employname; }
	public void setEmployname(String employname) { this.employname = employname; }

// 重载方法 生成JSON类型字符串 
@Override
public String toString() {
return "Broken [brokenid="+this.brokenid+", bno="+this.bno+", usersid="+this.usersid+", address="+this.address+", cateid="+this.cateid+", reason="+this.reason+", intro="+this.intro+", employid="+this.employid+", status="+this.status+", addtime="+this.addtime+", realname="+this.realname+", catename="+this.catename+", employname="+this.employname+"]";
}



}




