package com.neuedu.yyzx.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neuedu.yyzx.dto.UserDTO;
import com.neuedu.yyzx.pojo.User;
import com.neuedu.yyzx.service.RoleService;
import com.neuedu.yyzx.service.UserService;
import com.neuedu.yyzx.utils.MD5Util;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.UserVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

/**
 * 用户控制器：登录/登出 + 用户管理（页面渲染 + AJAX JSON 接口）。
 *
 * @author neuedu
 */
@Controller
@RequestMapping("/user")
@Api(tags = "用户管理")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    // ===================== 鉴权 =====================

    @ApiOperation("用户登录")
    @PostMapping("/login")
    @ResponseBody
    public ResultVo<UserVO> login(String username, String password, HttpSession session) throws Exception {
        UserVO vo = userService.login(username, password);
        // 登录态与菜单写入 Session
        session.setAttribute("user", vo);
        session.setAttribute("menus", vo.getMenus());
        return ResultVo.success("登录成功", vo);
    }

    @ApiOperation("退出登录")
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    // ===================== 用户管理页面/接口 =====================

    @ApiOperation("用户列表页")
    @GetMapping("/list")
    public String listPage(Model model) {
        model.addAttribute("roles", roleService.listAll());
        return "user/list";
    }

    @ApiOperation("用户分页查询")
    @PostMapping("/listPage")
    @ResponseBody
    public ResultVo<Page<User>> listPage(UserDTO dto) {
        return ResultVo.success(userService.getUserPage(dto));
    }

    @ApiOperation("新增/修改用户（有 id 为修改，密码留空不修改）")
    @PostMapping("/save")
    @ResponseBody
    public ResultVo<Void> save(User user) {
        if (user.getId() != null) {
            if (org.springframework.util.StringUtils.hasText(user.getPassword())) {
                user.setPassword(MD5Util.md5(user.getPassword())); // 修改时对新密码加密
            } else {
                user.setPassword(null); // 留空则不更新密码（updateById 忽略 null）
            }
            userService.updateById(user);
        } else {
            if (org.springframework.util.StringUtils.hasText(user.getPassword())) {
                user.setPassword(MD5Util.md5(user.getPassword())); // 新增密码加密
            }
            userService.save(user);
        }
        return ResultVo.success();
    }

    @ApiOperation("修改用户")
    @PostMapping("/update")
    @ResponseBody
    public ResultVo<Void> update(User user) {
        userService.updateById(user);
        return ResultVo.success();
    }

    @ApiOperation("删除用户（逻辑删除）")
    @PostMapping("/remove")
    @ResponseBody
    public ResultVo<Void> remove(Integer id) {
        userService.removeById(id);
        return ResultVo.success();
    }

}
