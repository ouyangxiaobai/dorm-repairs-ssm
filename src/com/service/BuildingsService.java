package com.service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.entity.Buildings;
@Service("buildingsService")
public interface BuildingsService {
	// 插入数据 调用buildingsDAO里的insertBuildings配置
	public int insertBuildings(Buildings buildings);

	// 更新数据 调用buildingsDAO里的updateBuildings配置
	public int updateBuildings(Buildings buildings);

	// 删除数据 调用buildingsDAO里的deleteBuildings配置
	public int deleteBuildings(String buildingsid);

	// 查询全部数据 调用buildingsDAO里的getAllBuildings配置
	public List<Buildings> getAllBuildings();

	// 按照Buildings类里面的字段名称精确查询 调用buildingsDAO里的getBuildingsByCond配置
	public List<Buildings> getBuildingsByCond(Buildings buildings);

	// 按照Buildings类里面的字段名称模糊查询 调用buildingsDAO里的getBuildingsByLike配置
	public List<Buildings> getBuildingsByLike(Buildings buildings);

	// 按主键查询表返回单一的Buildings实例 调用buildingsDAO里的getBuildingsById配置
	public Buildings getBuildingsById(String buildingsid);

}

