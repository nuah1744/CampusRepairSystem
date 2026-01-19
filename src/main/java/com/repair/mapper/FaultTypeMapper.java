package com.repair.mapper;
import com.repair.entity.FaultType;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface FaultTypeMapper {
    List<FaultType> getAllFaultType();
    int addFaultType(FaultType faultType);
    int deleteFaultType(Integer id);
}