package com.controller;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import com.entity.Buildings;
import com.service.BuildingsService;
import com.util.PageHelper;
import com.util.VeDate;
//定义为控制器
@Controller
// 设置路径
@RequestMapping(value = "/buildings" , produces = "text/plain;charset=utf-8")
public class BuildingsController extends BaseController {
	// @Autowired的作用是自动注入依赖的ServiceBean
	@Autowired
	private BuildingsService buildingsService;

	// 准备添加数据
	@RequestMapping("createBuildings.action")
	public String createBuildings() {
		return "admin/addbuildings";
	}
	// 添加数据
	@RequestMapping("addBuildings.action")
	public String addBuildings(Buildings buildings) {
		buildings.setAddtime(VeDate.getStringDateShort());
		this.buildingsService.insertBuildings(buildings);
		return "redirect:/buildings/createBuildings.action";
	}

	// 通过主键删除数据
	@RequestMapping("deleteBuildings.action")
	public String deleteBuildings(String id) {
		this.buildingsService.deleteBuildings(id);
		return "redirect:/buildings/getAllBuildings.action";
	}

	// 批量删除数据
	@RequestMapping("deleteBuildingsByIds.action")
	public String deleteBuildingsByIds() {
		String[] ids = this.getRequest().getParameterValues("buildingsid");
		if (ids != null) {
			for (String buildingsid : ids) {
				this.buildingsService.deleteBuildings(buildingsid);
			}
		}
		return "redirect:/buildings/getAllBuildings.action";
	}

	// 更新数据
	@RequestMapping("updateBuildings.action")
	public String updateBuildings(Buildings buildings) {
		this.buildingsService.updateBuildings(buildings);
		return "redirect:/buildings/getAllBuildings.action";
	}

	// 显示全部数据
	@RequestMapping("getAllBuildings.action")
	public String getAllBuildings(String number) {
		List<Buildings> buildingsList = this.buildingsService.getAllBuildings();
		PageHelper.getPage(buildingsList, "buildings", null, null, 10, number, this.getRequest(), null);
		return "admin/listbuildings";
	}

	// 按条件查询数据 (模糊查询)
	@RequestMapping("queryBuildingsByCond.action")
	public String queryBuildingsByCond(String cond, String name, String number) {
		Buildings buildings = new Buildings();
		if(cond != null){
			if ("buildingsname".equals(cond)) {
				buildings.setBuildingsname(name);
			}
			if ("manager".equals(cond)) {
				buildings.setManager(name);
			}
			if ("contact".equals(cond)) {
				buildings.setContact(name);
			}
			if ("addtime".equals(cond)) {
				buildings.setAddtime(name);
			}
			if ("memo".equals(cond)) {
				buildings.setMemo(name);
			}
		}

		List<String> nameList = new ArrayList<String>();
		List<String> valueList = new ArrayList<String>();
		nameList.add(cond);
		valueList.add(name);
		PageHelper.getPage(this.buildingsService.getBuildingsByLike(buildings), "buildings", nameList, valueList, 10, number, this.getRequest(), "query");
		name = null;
		cond = null;
		return "admin/querybuildings";
	}

	// 按主键查询数据
	@RequestMapping("getBuildingsById.action")
	public String getBuildingsById(String id) {
		Buildings buildings = this.buildingsService.getBuildingsById(id);
		this.getRequest().setAttribute("buildings", buildings);
		return "admin/editbuildings";
	}


}
