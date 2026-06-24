package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.dto.UserDTO;
import com.neuedu.yyzx.pojo.User;
import com.neuedu.yyzx.vo.UserVO;

/**
 * 用户服务
 *
 * @author neuedu
 */
public interface UserService extends IService<User> {

    /**
     * 登录校验：账号密码正确则返回用户及菜单，否则抛异常。
     */
    UserVO login(String username, String password) throws Exception;

    /**
     * 分页查询用户（可按姓名/账号模糊）。
     */
    Page<User> getUserPage(UserDTO dto);

}
