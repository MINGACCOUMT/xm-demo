package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.mapper.MenuMapper;
import com.neuedu.yyzx.pojo.Menu;
import com.neuedu.yyzx.service.MenuService;
import com.neuedu.yyzx.vo.MenuVO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 菜单服务实现：将按角色查出的平铺菜单构建为树。
 *
 * @author neuedu
 */
@Service
public class MenuServiceImpl extends ServiceImpl<MenuMapper, Menu> implements MenuService {

    @Override
    public List<MenuVO> getMenuTreeByRoleId(Integer roleId) {
        // 1. 取平铺菜单（每条含 parentId）
        List<Menu> menus = baseMapper.selectMenusByRoleId(roleId);
        // 2. 以 Menu 构建树（顶级 parentId==0）
        List<Menu> tree = buildTree(menus, 0);
        // 3. 转为 MenuVO 树
        return convert(tree);
    }

    /** 递归构建子树 */
    private List<Menu> buildTree(List<Menu> all, Integer parentId) {
        List<Menu> children = new ArrayList<>();
        for (Menu m : all) {
            if (parentId.equals(m.getParentId())) {
                m.setChildren(buildTree(all, m.getId()));
                children.add(m);
            }
        }
        return children;
    }

    /** Menu 树转 MenuVO 树 */
    private List<MenuVO> convert(List<Menu> menus) {
        List<MenuVO> result = new ArrayList<>();
        if (menus == null) {
            return result;
        }
        for (Menu m : menus) {
            MenuVO vo = new MenuVO();
            vo.setId(m.getId());
            vo.setTitle(m.getTitle());
            vo.setPath(m.getPath());
            vo.setIcon(m.getIcon());
            vo.setSortOrder(m.getSortOrder());
            vo.setChildren(convert(m.getChildren()));
            result.add(vo);
        }
        return result;
    }

}
