package com.repair.service;
import com.repair.entity.FaultType;
import java.util.List;

public interface FaultTypeService {
    List<FaultType> getAllFaultType();
    int addFaultType(FaultType faultType);
    int deleteFaultType(Integer id);
}