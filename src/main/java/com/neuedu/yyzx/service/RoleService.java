package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Role;

import java.util.List;

/**
 * 角色服务
 *
 * @author neuedu
 */
public interface RoleService extends IService<Role> {

    /** 查询全部角色（下拉用） */
    List<Role> listAll();

}
