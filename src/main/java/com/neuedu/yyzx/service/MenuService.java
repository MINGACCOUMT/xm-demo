package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Menu;
import com.neuedu.yyzx.vo.MenuVO;

import java.util.List;

/**
 * 菜单服务
 *
 * @author neuedu
 */
public interface MenuService extends IService<Menu> {

    /**
     * 按角色构建菜单树（顶级菜单 + 子菜单）。
     */
    List<MenuVO> getMenuTreeByRoleId(Integer roleId);

}
