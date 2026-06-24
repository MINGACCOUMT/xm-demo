package com.neuedu.yyzx.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neuedu.yyzx.pojo.Menu;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 菜单 Mapper
 *
 * @author neuedu
 */
@Mapper
public interface MenuMapper extends BaseMapper<Menu> {

    /**
     * 按角色查询其可访问的菜单（平铺列表，业务层构建树）。
     */
    List<Menu> selectMenusByRoleId(@Param("roleId") Integer roleId);

}
