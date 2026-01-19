package com.repair.service;
import com.repair.entity.Building;
import java.util.List;

public interface BuildingService {
    List<Building> getAllBuilding();
    int addBuilding(Building building);
    int deleteBuilding(Integer id);
}