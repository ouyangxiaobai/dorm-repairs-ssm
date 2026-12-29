package com.entity;
import com.util.VeDate;
public class Buildings {
	private String buildingsid = "B"+VeDate.getStringId();//生成主键编号
	private String buildingsname;//楼号
	private String manager;//负责人
	private String contact;//联系方式
	private String addtime;//创建日期
	private String memo;//备注
	public String getBuildingsid() { return buildingsid; }
	public void setBuildingsid(String buildingsid) { this.buildingsid = buildingsid; }
	public String getBuildingsname() { return this.buildingsname; }
	public void setBuildingsname(String buildingsname) { this.buildingsname = buildingsname; }
	public String getManager() { return this.manager; }
	public void setManager(String manager) { this.manager = manager; }
	public String getContact() { return this.contact; }
	public void setContact(String contact) { this.contact = contact; }
	public String getAddtime() { return this.addtime; }
	public void setAddtime(String addtime) { this.addtime = addtime; }
	public String getMemo() { return this.memo; }
	public void setMemo(String memo) { this.memo = memo; }

// 重载方法 生成JSON类型字符串 
@Override
public String toString() {
return "Buildings [buildingsid="+this.buildingsid+", buildingsname="+this.buildingsname+", manager="+this.manager+", contact="+this.contact+", addtime="+this.addtime+", memo="+this.memo+"]";
}



}




