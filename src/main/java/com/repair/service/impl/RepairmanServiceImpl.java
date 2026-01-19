package com.repair.service.impl;
import com.repair.entity.Repairman;
import com.repair.mapper.RepairmanMapper;
import com.repair.service.RepairmanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RepairmanServiceImpl implements RepairmanService {
    @Autowired
    private RepairmanMapper repairmanMapper;

    @Override
    public Repairman login(String workId) { return repairmanMapper.login(workId); }
    @Override
    public List<Repairman> getAllRepairman() { return repairmanMapper.getAllRepairman(); }
    @Override
    public int addRepairman(Repairman repairman) { return repairmanMapper.addRepairman(repairman); }
    @Override
    public int deleteRepairman(Integer id) { return repairmanMapper.deleteRepairman(id); }
    @Override
    public int resetPwd(Repairman repairman) { return repairmanMapper.resetPwd(repairman); }
}