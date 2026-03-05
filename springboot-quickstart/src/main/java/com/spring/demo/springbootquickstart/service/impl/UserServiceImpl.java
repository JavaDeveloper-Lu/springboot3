package com.spring.demo.springbootquickstart.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.spring.demo.springbootquickstart.entity.User;
import com.spring.demo.springbootquickstart.mapper.UserMapper;
import com.spring.demo.springbootquickstart.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
}