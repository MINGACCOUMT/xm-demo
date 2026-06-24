package com.neuedu.yyzx.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.neuedu.yyzx.pojo.Backdown;
import com.neuedu.yyzx.pojo.Bed;
import com.neuedu.yyzx.service.BackdownService;
import com.neuedu.yyzx.service.BedService;
import com.neuedu.yyzx.service.CustomerService;
import com.neuedu.yyzx.service.NurserecordService;
import com.neuedu.yyzx.service.OutwardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import javax.servlet.http.HttpSession;

/**
 * 页面跳转控制器：负责渲染登录页、主框架页与首页仪表盘。
 * <p>
 * 各业务模块的页面由其各自 Controller 渲染（如 {@code /user/list}）。
 *
 * @author neuedu
 */
@Controller
public class PageController {

    @Autowired
    private CustomerService customerService;
    @Autowired
    private BedService bedService;
    @Autowired
    private OutwardService outwardService;
    @Autowired
    private BackdownService backdownService;
    @Autowired
    private NurserecordService nurserecordService;

    /** 根路径：重定向到主框架（未登录会被拦截器转到登录页） */
    @GetMapping("/")
    public String root() {
        return "redirect:/index";
    }

    /** 主框架页：侧边栏读取 session 中的菜单树 */
    @GetMapping("/index")
    public String index(HttpSession session, Model model) {
        model.addAttribute("user", session.getAttribute("user"));
        model.addAttribute("menus", session.getAttribute("menus"));
        return "layout/main";
    }

    /** 登录页 */
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    /** 首页仪表盘：注入统计指标 */
    @GetMapping("/home")
    public String home(Model model) {
        // 在住客户数
        long customerCount = customerService.count();
        // 床位：总数 / 占用 / 空闲
        long bedTotal = bedService.count();
        long bedUsed = bedService.count(new QueryWrapper<Bed>().eq("bed_status", 1));
        long bedFree = bedTotal - bedUsed;
        // 待审申请（外出 + 退住，audit_status=0）
        long outwardPending = outwardService.count(
                new QueryWrapper<com.neuedu.yyzx.pojo.Outward>().eq("audit_status", 0));
        long backdownPending = backdownService.count(
                new QueryWrapper<Backdown>().eq("audit_status", 0));
        long auditPending = outwardPending + backdownPending;
        // 护理记录数
        long recordCount = nurserecordService.count();

        model.addAttribute("customerCount", customerCount);
        model.addAttribute("bedTotal", bedTotal);
        model.addAttribute("bedUsed", bedUsed);
        model.addAttribute("bedFree", bedFree);
        model.addAttribute("auditPending", auditPending);
        model.addAttribute("recordCount", recordCount);
        return "home";
    }

}
