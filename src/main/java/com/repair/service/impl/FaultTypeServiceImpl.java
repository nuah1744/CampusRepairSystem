package com.repair.service.impl;
import com.repair.entity.FaultType;
import com.repair.mapper.FaultTypeMapper;
import com.repair.service.FaultTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FaultTypeServiceImpl implements FaultTypeService {
    @Autowired
    private FaultTypeMapper faultTypeMapper;

    @Override
    public List<FaultType> getAllFaultType() { return faultTypeMapper.getAllFaultType(); }
    @Override
    public int addFaultType(FaultType faultType) { return faultTypeMapper.addFaultType(faultType); }
    @Override
    public int deleteFaultType(Integer id) { return faultTypeMapper.deleteFaultType(id); }
}