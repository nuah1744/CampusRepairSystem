package com.repair.service.impl;
import com.repair.entity.Building;
import com.repair.mapper.BuildingMapper;
import com.repair.service.BuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BuildingServiceImpl implements BuildingService {
    @Autowired
    private BuildingMapper buildingMapper;

    @Override
    public List<Building> getAllBuilding() { return buildingMapper.getAllBuilding(); }
    @Override
    public int addBuilding(Building building) { return buildingMapper.addBuilding(building); }
    @Override
    public int deleteBuilding(Integer id) { return buildingMapper.deleteBuilding(id); }
}