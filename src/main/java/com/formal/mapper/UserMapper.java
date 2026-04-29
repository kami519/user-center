package com.formal.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.formal.model.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户 Mapper
 * 讲解：继承 BaseMapper，直接拥有 CRUD 能力，不用写 XML
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
    //mapper接口，继承BaseMapper，直接拥有CRUD能力，不用写XML
}