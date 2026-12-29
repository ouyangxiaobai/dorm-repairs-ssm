package com.entity;
import com.util.VeDate;
public class Topic {
	private String topicid = "T"+VeDate.getStringId();//生成主键编号
	private String brokenid;//维修单
	private String usersid;//用户
	private String employid;//维修人
	private String num;//评分
	private String contents;//内容
	private String addtime;//日期
	private String bno;// 映射数据
	private String realname;// 映射数据
	private String employname;// 映射数据
	public String getTopicid() { return topicid; }
	public void setTopicid(String topicid) { this.topicid = topicid; }
	public String getBrokenid() { return this.brokenid; }
	public void setBrokenid(String brokenid) { this.brokenid = brokenid; }
	public String getUsersid() { return this.usersid; }
	public void setUsersid(String usersid) { this.usersid = usersid; }
	public String getEmployid() { return this.employid; }
	public void setEmployid(String employid) { this.employid = employid; }
	public String getNum() { return this.num; }
	public void setNum(String num) { this.num = num; }
	public String getContents() { return this.contents; }
	public void setContents(String contents) { this.contents = contents; }
	public String getAddtime() { return this.addtime; }
	public void setAddtime(String addtime) { this.addtime = addtime; }
	public String getBno() { return this.bno; }
	public void setBno(String bno) { this.bno = bno; }
	public String getRealname() { return this.realname; }
	public void setRealname(String realname) { this.realname = realname; }
	public String getEmployname() { return this.employname; }
	public void setEmployname(String employname) { this.employname = employname; }

// 重载方法 生成JSON类型字符串 
@Override
public String toString() {
return "Topic [topicid="+this.topicid+", brokenid="+this.brokenid+", usersid="+this.usersid+", employid="+this.employid+", num="+this.num+", contents="+this.contents+", addtime="+this.addtime+", bno="+this.bno+", realname="+this.realname+", employname="+this.employname+"]";
}



}




