package com.repair.service.impl;
import com.repair.entity.User;
import com.repair.mapper.UserMapper;
import com.repair.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public User login(String sno) { return userMapper.login(sno); }
    @Override
    public int register(User user) { return userMapper.register(user); }
    @Override
    public int updatePwd(User user) { return userMapper.updatePwd(user); }
    @Override
    public List<User> getAllUser() { return userMapper.getAllUser(); }
    @Override
    public int addUser(User user) { return userMapper.addUser(user); }
    @Override
    public int deleteUser(Integer id) { return userMapper.deleteUser(id); }
    @Override
    public int resetPwd(User user) { return userMapper.resetPwd(user); }
}