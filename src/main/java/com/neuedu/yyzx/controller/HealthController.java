package com.neuedu.yyzx.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neuedu.yyzx.pojo.Customernurseitem;
import com.neuedu.yyzx.pojo.Customer;
import com.neuedu.yyzx.pojo.Nursecontent;
import com.neuedu.yyzx.pojo.Nurserecord;
import com.neuedu.yyzx.pojo.User;
import com.neuedu.yyzx.service.CustomernurseitemService;
import com.neuedu.yyzx.service.CustomerService;
import com.neuedu.yyzx.service.NursecontentService;
import com.neuedu.yyzx.service.NurserecordService;
import com.neuedu.yyzx.service.UserService;
import com.neuedu.yyzx.utils.DateUtil;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.CustNurseItemVo;
import com.neuedu.yyzx.vo.NurseRecordVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 健康管家控制器：日常护理 / 服务关注 / 服务对象设置。
 *
 * @author neuedu
 */
@Controller
@RequestMapping("/health")
@Api(tags = "健康管家")
public class HealthController {

    @Autowired
    private NurserecordService nurserecordService;

    @Autowired
    private CustomerService customerService;

    @Autowired
    private NursecontentService nursecontentService;

    @Autowired
    private UserService userService;

    @Autowired
    private CustomernurseitemService customernurseitemService;

    // ===================== 页面渲染 =====================

    @ApiOperation("日常护理录入页")
    @GetMapping("/dailyNurse")
    public String dailyNursePage(Model model) {
        model.addAttribute("customers", customerService.list());
        model.addAttribute("contents", nursecontentService.list());
        model.addAttribute("staff", userService.list());
        return "health/dailyNurse";
    }

    @ApiOperation("服务关注页")
    @GetMapping("/serviceCare")
    public String serviceCarePage(Model model) {
        model.addAttribute("customers", customerService.list());
        model.addAttribute("contents", nursecontentService.list());
        return "health/serviceCare";
    }

    @ApiOperation("服务对象设置页")
    @GetMapping("/serviceCustomerSetting")
    public String serviceCustomerSettingPage(Model model) {
        model.addAttribute("customers", customerService.list());
        model.addAttribute("staff", userService.list());
        return "health/serviceCustomerSetting";
    }

    // ===================== 日常护理接口 =====================

    @ApiOperation("护理记录分页查询")
    @PostMapping("/dailyNursePage")
    @ResponseBody
    public ResultVo<Page<NurseRecordVo>> dailyNursePage(Integer customerId, Integer page, Integer limit) {
        return ResultVo.success(nurserecordService.getNurseRecordPage(customerId, page, limit));
    }

    @ApiOperation("新增护理记录")
    @PostMapping("/saveNurseRecord")
    @ResponseBody
    public ResultVo<Void> saveNurseRecord(Nurserecord record) {
        if (record.getNurseTime() == null) {
            record.setNurseTime(new Date());
        }
        nurserecordService.save(record);
        return ResultVo.success();
    }

    @ApiOperation("删除护理记录")
    @PostMapping("/removeNurseRecord")
    @ResponseBody
    public ResultVo<Void> removeNurseRecord(Integer id) {
        nurserecordService.removeById(id);
        return ResultVo.success();
    }

    // ===================== 服务关注接口 =====================

    @ApiOperation("服务关注分页查询")
    @PostMapping("/serviceCarePage")
    @ResponseBody
    public ResultVo<Page<CustNurseItemVo>> serviceCarePage(Integer customerId, Integer page, Integer limit) {
        return ResultVo.success(customernurseitemService.getCustNurseItemPage(customerId, page, limit));
    }

    @ApiOperation("购买服务（单个/批量添加购买条目）")
    @PostMapping("/buyService")
    @ResponseBody
    public ResultVo<Void> buyService(Integer customerId, Integer[] contentIds, String expireTime, BigDecimal price) {
        if (contentIds == null || contentIds.length == 0) {
            return ResultVo.fail("请选择至少一个护理项目");
        }
        List<Customernurseitem> list = new ArrayList<>();
        Date now = new Date();
        Date expire = DateUtil.parse(expireTime);
        for (Integer contentId : contentIds) {
            Customernurseitem item = new Customernurseitem();
            item.setCustomerId(customerId);
            item.setNurseContentId(contentId);
            item.setBuyTime(now);
            item.setExpireTime(expire);
            item.setPrice(price);
            list.add(item);
        }
        customernurseitemService.saveBatch(list);
        return ResultVo.success();
    }

    @ApiOperation("判断客户是否已配置某项目")
    @PostMapping("/existsItem")
    @ResponseBody
    public ResultVo<Boolean> existsItem(Integer customerId, Integer contentId) {
        return ResultVo.success(customernurseitemService.existsItem(customerId, contentId));
    }

    @ApiOperation("续费（按传入到期时间更新）")
    @PostMapping("/renew")
    @ResponseBody
    public ResultVo<Void> renew(Integer id, String expireTime) {
        Date expire = DateUtil.parse(expireTime);
        if (expire == null) {
            expire = new Date(); // 兜底：未传则续到当前
        }
        customernurseitemService.renewItem(id, expire);
        return ResultVo.success();
    }

    @ApiOperation("删除客户护理条目")
    @PostMapping("/removeCustItem")
    @ResponseBody
    public ResultVo<Void> removeCustItem(Integer id) {
        customernurseitemService.removeById(id);
        return ResultVo.success();
    }

    @ApiOperation("移除客户指定护理级别下的全部护理项（级联移除）")
    @PostMapping("/removeByLevel")
    @ResponseBody
    public ResultVo<Integer> removeByLevel(Integer customerId, Integer levelId) {
        return ResultVo.success("已移除", customernurseitemService.removeByLevel(customerId, levelId));
    }

    // ===================== 服务对象设置接口 =====================

    @ApiOperation("设置服务对象（管家）")
    @PostMapping("/saveServiceObject")
    @ResponseBody
    public ResultVo<Void> saveServiceObject(Integer customerId, Integer userId) {
        Customer customer = customerService.getById(customerId);
        if (customer == null) {
            return ResultVo.fail("客户不存在");
        }
        customer.setUserId(userId);
        customerService.updateById(customer);
        return ResultVo.success();
    }

}
