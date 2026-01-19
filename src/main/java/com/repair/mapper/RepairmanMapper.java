package com.repair.mapper;
import com.repair.entity.Repairman;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface RepairmanMapper {
    Repairman login(String workId);
    List<Repairman> getAllRepairman();
    int addRepairman(Repairman repairman);
    int deleteRepairman(Integer id);
    int resetPwd(Repairman repairman);
}