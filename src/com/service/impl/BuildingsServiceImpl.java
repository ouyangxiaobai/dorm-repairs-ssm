package com.service.impl;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.dao.BuildingsDAO;
import com.entity.Buildings;
import com.service.BuildingsService;

@Service("buildingsService")
public class BuildingsServiceImpl implements BuildingsService {
	@Autowired
	private BuildingsDAO buildingsDAO;
	@Override // 继承接口的新增 返回值0(失败),1(成功)
	public int insertBuildings(Buildings buildings) {
		return this.buildingsDAO.insertBuildings(buildings);
	}

	@Override // 继承接口的更新 返回值0(失败),1(成功)
	public int updateBuildings(Buildings buildings) {
		return this.buildingsDAO.updateBuildings(buildings);
	}

	@Override // 继承接口的删除 返回值0(失败),1(成功)
	public int deleteBuildings(String buildingsid) {
		return this.buildingsDAO.deleteBuildings(buildingsid);
	}

	@Override // 继承接口的查询全部
	public List<Buildings> getAllBuildings() {
		return this.buildingsDAO.getAllBuildings();
	}

	@Override // 继承接口的按条件精确查询
	public List<Buildings> getBuildingsByCond(Buildings buildings) {
		return this.buildingsDAO.getBuildingsByCond(buildings);
	}

	@Override // 继承接口的按条件模糊查询
	public List<Buildings> getBuildingsByLike(Buildings buildings) {
		return this.buildingsDAO.getBuildingsByLike(buildings);
	}

	@Override // 继承接口的按主键查询 返回Entity实例
	public Buildings getBuildingsById(String buildingsid) {
		return this.buildingsDAO.getBuildingsById(buildingsid);
	}

}

