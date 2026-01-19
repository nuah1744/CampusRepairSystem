package com.repair.service;
import com.repair.entity.Repairman;
import java.util.List;

public interface RepairmanService {
    Repairman login(String workId);
    List<Repairman> getAllRepairman();
    int addRepairman(Repairman repairman);
    int deleteRepairman(Integer id);
    int resetPwd(Repairman repairman);
}