package com.repair.mapper;
import com.repair.entity.Building;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface BuildingMapper {
    List<Building> getAllBuilding();
    int addBuilding(Building building);
    int deleteBuilding(Integer id);
}