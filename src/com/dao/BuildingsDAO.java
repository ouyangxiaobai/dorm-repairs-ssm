package com.dao;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;
import com.entity.Buildings;

@Repository("buildingsDAO") // Repository标签定义数据库连接的访问 Spring中直接
@Mapper
public interface BuildingsDAO {

	/**
* BuildingsDAO 接口 可以按名称直接调用buildings.xml配置文件的SQL语句
 */

	// 插入数据 调用entity包buildings.xml里的insertBuildings配置 返回值0(失败),1(成功)
	public int insertBuildings(Buildings buildings);

	// 更新数据 调用entity包buildings.xml里的updateBuildings配置 返回值0(失败),1(成功)
	public int updateBuildings(Buildings buildings);

	// 删除数据 调用entity包buildings.xml里的deleteBuildings配置 返回值0(失败),1(成功)
	public int deleteBuildings(String buildingsid);

	// 查询全部数据 调用entity包buildings.xml里的getAllBuildings配置 返回List类型的数据
	public List<Buildings> getAllBuildings();

	// 按照Buildings类里面的值精确查询 调用entity包buildings.xml里的getBuildingsByCond配置 返回List类型的数据
	public List<Buildings> getBuildingsByCond(Buildings buildings);

	// 按照Buildings类里面的值模糊查询 调用entity包buildings.xml里的getBuildingsByLike配置 返回List类型的数据
	public List<Buildings> getBuildingsByLike(Buildings buildings);

	// 按主键查询表返回单一的Buildings实例 调用entity包buildings.xml里的getBuildingsById配置
	public Buildings getBuildingsById(String buildingsid);

}


