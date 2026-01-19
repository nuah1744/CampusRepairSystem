package com.repair.service;
import com.repair.entity.RepairOrder;
import java.util.List;

public interface RepairOrderService {
    int addOrder(RepairOrder order);
    List<RepairOrder> getMyOrder(String sno);
    List<RepairOrder> getWaitHandle();
    int updateOrder(RepairOrder order);
    List<RepairOrder> getAllOrder();
    int finishOrder(Integer id);
    RepairOrder getOrderById(Integer id);
}