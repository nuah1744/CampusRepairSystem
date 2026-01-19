package com.repair.service.impl;
import com.repair.entity.Admin;
import com.repair.mapper.AdminMapper;
import com.repair.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {
    @Autowired
    private AdminMapper adminMapper;

    @Override
    public Admin login(String workId) { return adminMapper.login(workId); }
}