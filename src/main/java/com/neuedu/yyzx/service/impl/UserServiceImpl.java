package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.dto.UserDTO;
import com.neuedu.yyzx.mapper.UserMapper;
import com.neuedu.yyzx.pojo.Role;
import com.neuedu.yyzx.pojo.User;
import com.neuedu.yyzx.service.MenuService;
import com.neuedu.yyzx.service.RoleService;
import com.neuedu.yyzx.service.UserService;
import com.neuedu.yyzx.utils.MD5Util;
import com.neuedu.yyzx.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 用户服务实现
 *
 * @author neuedu
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private MenuService menuService;

    @Autowired
    private RoleService roleService;

    @Override
    public UserVO login(String username, String password) throws Exception {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", username);
        User user = baseMapper.selectOne(wrapper);
        if (user == null) {
            throw new Exception("账号不存在");
        }
        // 密码 MD5（加盐）校验
        if (!MD5Util.matches(password, user.getPassword())) {
            throw new Exception("密码错误");
        }
        // 组装返回对象
        UserVO vo = new UserVO();
        vo.setId(user.getId());
        vo.setNickname(user.getNickname());
        vo.setUsername(user.getUsername());
        vo.setRoleId(user.getRoleId());
        if (user.getRoleId() != null) {
            Role role = roleService.getById(user.getRoleId());
            if (role != null) {
                vo.setRoleName(role.getRoleName());
            }
            vo.setMenus(menuService.getMenuTreeByRoleId(user.getRoleId()));
        }
        return vo;
    }

    @Override
    public Page<User> getUserPage(UserDTO dto) {
        Page<User> page = new Page<>(dto.getPage(), dto.getLimit());
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        if (StringUtils.hasText(dto.getNickname())) {
            wrapper.like("nickname", dto.getNickname());
        }
        if (StringUtils.hasText(dto.getUsername())) {
            wrapper.like("username", dto.getUsername());
        }
        if (dto.getRoleId() != null) {
            wrapper.eq("role_id", dto.getRoleId());
        }
        wrapper.orderByDesc("id");
        return baseMapper.selectPage(page, wrapper);
    }

}
