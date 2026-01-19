package com.repair.service;
import com.repair.entity.User;
import java.util.List;

public interface UserService {
    User login(String sno);
    int register(User user);
    int updatePwd(User user);
    List<User> getAllUser();
    int addUser(User user);
    int deleteUser(Integer id);
    int resetPwd(User user);
}