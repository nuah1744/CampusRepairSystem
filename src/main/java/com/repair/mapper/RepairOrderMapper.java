package com.repair.mapper;
import com.repair.entity.RepairOrder;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface RepairOrderMapper {
    int addOrder(RepairOrder order);
    List<RepairOrder> getMyOrder(String sno);
    List<RepairOrder> getWaitHandle();
    int updateOrder(RepairOrder order);
    List<RepairOrder> getAllOrder();
    int finishOrder(Integer id);
    RepairOrder getOrderById(Integer id);
}