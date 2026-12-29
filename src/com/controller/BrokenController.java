package com.controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import com.entity.Broken;
import com.service.BrokenService;
import com.entity.Users;
import com.entity.Cate;
import com.entity.Employ;
import com.service.UsersService;
import com.service.CateService;
import com.service.EmployService;
import com.util.PageHelper;
import com.util.VeDate;

//定义为控制器
@Controller
// 设置路径
@RequestMapping(value = "/broken", produces = "text/plain;charset=utf-8")
public class BrokenController extends BaseController {
	// @Autowired的作用是自动注入依赖的ServiceBean
	@Autowired
	private BrokenService brokenService;
	@Autowired
	private UsersService usersService;
	@Autowired
	private CateService cateService;
	@Autowired
	private EmployService employService;

	// 准备添加数据
	@RequestMapping("createBroken.action")
	public String createBroken() {
		List<Users> usersList = this.usersService.getAllUsers();
		this.getRequest().setAttribute("usersList", usersList);
		List<Cate> cateList = this.cateService.getAllCate();
		this.getRequest().setAttribute("cateList", cateList);
		List<Employ> employList = this.employService.getAllEmploy();
		this.getRequest().setAttribute("employList", employList);
		return "admin/addbroken";
	}

	// 添加数据
	@RequestMapping("addBroken.action")
	public String addBroken(Broken broken) {
		broken.setStatus("");
		broken.setAddtime(VeDate.getStringDateShort());
		this.brokenService.insertBroken(broken);
		return "redirect:/broken/createBroken.action";
	}

	// 通过主键删除数据
	@RequestMapping("deleteBroken.action")
	public String deleteBroken(String id) {
		this.brokenService.deleteBroken(id);
		return "redirect:/broken/getAllBroken.action";
	}

	// 批量删除数据
	@RequestMapping("deleteBrokenByIds.action")
	public String deleteBrokenByIds() {
		String[] ids = this.getRequest().getParameterValues("brokenid");
		if (ids != null) {
			for (String brokenid : ids) {
				this.brokenService.deleteBroken(brokenid);
			}
		}
		return "redirect:/broken/getAllBroken.action";
	}

	// 更新数据
	@RequestMapping("updateBroken.action")
	public String updateBroken() {
		String brokenid = this.getRequest().getParameter("brokenid");
		Broken broken = this.brokenService.getBrokenById(brokenid);
		broken.setStatus("已分派");
		broken.setEmployid(this.getRequest().getParameter("employid"));
		this.brokenService.updateBroken(broken);
		return "redirect:/broken/getAllBroken.action";
	}

	// 更新状态
	@RequestMapping("status.action")
	public String status(String id) {
		String status = "已维修";
		Broken broken = this.brokenService.getBrokenById(id);
		broken.setStatus(status);
		this.brokenService.updateBroken(broken);
		return "redirect:/broken/getMyBroken.action";
	}

	// 显示全部数据
	@RequestMapping("getAllBroken.action")
	public String getAllBroken(String number) {
		List<Broken> brokenList = this.brokenService.getAllBroken();
		PageHelper.getPage(brokenList, "broken", null, null, 10, number, this.getRequest(), null);
		return "admin/listbroken";
	}

	@RequestMapping("getMyBroken.action")
	public String getMyBroken(String number) {
		String adminid = (String) this.getSession().getAttribute("adminid");
		Broken broken = new Broken();
		broken.setEmployid(adminid);
		List<Broken> brokenList = this.brokenService.getBrokenByCond(broken);
		PageHelper.getUserPage(brokenList, "broken", "getMyBroken", 10, number, this.getRequest());
		return "admin/xlistbroken";
	}

	// 按条件查询数据 (模糊查询)
	@RequestMapping("queryBrokenByCond.action")
	public String queryBrokenByCond(String cond, String name, String number) {
		Broken broken = new Broken();
		if (cond != null) {
			if ("bno".equals(cond)) {
				broken.setBno(name);
			}
			if ("usersid".equals(cond)) {
				broken.setUsersid(name);
			}
			if ("address".equals(cond)) {
				broken.setAddress(name);
			}
			if ("cateid".equals(cond)) {
				broken.setCateid(name);
			}
			if ("reason".equals(cond)) {
				broken.setReason(name);
			}
			if ("intro".equals(cond)) {
				broken.setIntro(name);
			}
			if ("employid".equals(cond)) {
				broken.setEmployid(name);
			}
			if ("status".equals(cond)) {
				broken.setStatus(name);
			}
			if ("addtime".equals(cond)) {
				broken.setAddtime(name);
			}
		}

		List<String> nameList = new ArrayList<String>();
		List<String> valueList = new ArrayList<String>();
		nameList.add(cond);
		valueList.add(name);
		PageHelper.getPage(this.brokenService.getBrokenByLike(broken), "broken", nameList, valueList, 10, number, this.getRequest(), "query");
		name = null;
		cond = null;
		return "admin/querybroken";
	}

	// 按主键查询数据
	@RequestMapping("getBrokenById.action")
	public String getBrokenById(String id) {
		Broken broken = this.brokenService.getBrokenById(id);
		this.getRequest().setAttribute("broken", broken);
		Employ employ = new Employ();
		employ.setCateid(broken.getCateid());
		List<Employ> employList = this.employService.getEmployByCond(employ);
		this.getRequest().setAttribute("employList", employList);
		return "admin/editbroken";
	}

}
