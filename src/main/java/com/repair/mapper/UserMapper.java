package com.repair.mapper;
import com.repair.entity.User;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface UserMapper {
    User login(String sno);
    int register(User user);
    int updatePwd(User user);
    List<User> getAllUser();
    int addUser(User user);
    int deleteUser(Integer id);
    int resetPwd(User user);
}