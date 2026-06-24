package com.neuedu.yyzx.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neuedu.yyzx.pojo.Menu;
import com.neuedu.yyzx.service.MenuService;
import com.neuedu.yyzx.utils.ResultVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 菜单管理控制器：维护菜单（树形结构），驱动侧边栏与权限。
 *
 * @author neuedu
 */
@Controller
@RequestMapping("/menu")
@Api(tags = "菜单管理")
public class MenuController {

    @Autowired
    private MenuService menuService;

    @ApiOperation("菜单管理页")
    @GetMapping("/list")
    public String listPage(Model model) {
        // 全部菜单供新增/编辑时选择父菜单，以及显示父菜单名
        List<Menu> all = menuService.list();
        model.addAttribute("menus", all);
        return "menu/list";
    }

    @ApiOperation("菜单分页查询")
    @PostMapping("/listPage")
    @ResponseBody
    public ResultVo<Page<Menu>> listPage(String title, Integer parentId, Integer page, Integer limit) {
        Page<Menu> p = new Page<>(page == null ? 1 : page, limit == null ? 100 : limit);
        QueryWrapper<Menu> wrapper = new QueryWrapper<>();
        if (StringUtils.hasText(title)) {
            wrapper.like("title", title);
        }
        if (parentId != null) {
            wrapper.eq("parent_id", parentId);
        }
        wrapper.orderByAsc("parent_id", "sort_order", "id");
        return ResultVo.success(menuService.page(p, wrapper));
    }

    @ApiOperation("新增/修改菜单（有 id 为修改）")
    @PostMapping("/save")
    @ResponseBody
    public ResultVo<Void> save(Menu menu) {
        if (menu.getParentId() == null) {
            menu.setParentId(0); // 默认顶级
        }
        if (menu.getId() != null) {
            menuService.updateById(menu);
        } else {
            menuService.save(menu);
        }
        return ResultVo.success();
    }

    @ApiOperation("删除菜单")
    @PostMapping("/remove")
    @ResponseBody
    public ResultVo<Void> remove(Integer id) {
        menuService.removeById(id);
        return ResultVo.success();
    }

}
