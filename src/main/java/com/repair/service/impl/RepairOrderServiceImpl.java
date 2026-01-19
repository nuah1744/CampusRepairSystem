package com.repair.service.impl;
import com.repair.entity.RepairOrder;
import com.repair.mapper.RepairOrderMapper;
import com.repair.service.RepairOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RepairOrderServiceImpl implements RepairOrderService {
    @Autowired
    private RepairOrderMapper repairOrderMapper;

    @Override
    public int addOrder(RepairOrder order) { return repairOrderMapper.addOrder(order); }
    @Override
    public List<RepairOrder> getMyOrder(String sno) { return repairOrderMapper.getMyOrder(sno); }
    @Override
    public List<RepairOrder> getWaitHandle() { return repairOrderMapper.getWaitHandle(); }
    @Override
    public int updateOrder(RepairOrder order) { return repairOrderMapper.updateOrder(order); }
    @Override
    public List<RepairOrder> getAllOrder() { return repairOrderMapper.getAllOrder(); }
    @Override
    public int finishOrder(Integer id) { return repairOrderMapper.finishOrder(id); }
    @Override
    public RepairOrder getOrderById(Integer id) { return repairOrderMapper.getOrderById(id); }
}