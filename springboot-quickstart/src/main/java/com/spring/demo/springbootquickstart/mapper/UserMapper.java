package com.spring.demo.springbootquickstart.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.spring.demo.springbootquickstart.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}