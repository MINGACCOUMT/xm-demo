package com.neuedu.yyzx.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neuedu.yyzx.pojo.*;
import com.neuedu.yyzx.service.*;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.BackdownVo;
import com.neuedu.yyzx.vo.CustomerVo;
import com.neuedu.yyzx.vo.OutwardVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 客户控制器：入住/退住/外出/膳食/喜好（页面渲染 + AJAX JSON 接口）。
 *
 * @author neuedu
 */
@Controller
@RequestMapping("/customer")
@Api(tags = "客户管理")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private OutwardService outwardService;

    @Autowired
    private BackdownService backdownService;

    @Autowired
    private FoodService foodService;

    @Autowired
    private CustomerpreferenceService customerpreferenceService;

    @Autowired
    private MealService mealService;

    @Autowired
    private BedService bedService;

    @Autowired
    private BeddetailsService beddetailsService;

    @Autowired
    private NurselevelService nurselevelService;

    @Autowired
    private UserService userService;

    // ===================== 页面渲染 =====================

    @ApiOperation("入住登记页")
    @GetMapping("/checkin")
    public String checkinPage(Model model) {
        model.addAttribute("customers", customerService.list());
        // 空闲床位：bed_status=0
        QueryWrapper<Bed> bedWrapper = new QueryWrapper<>();
        bedWrapper.eq("bed_status", 0);
        model.addAttribute("freeBeds", bedService.list(bedWrapper));
        model.addAttribute("levels", nurselevelService.list());
        model.addAttribute("staff", userService.list());
        // 床位/等级/管家 名称映射（id→name），供表格 templet 显示
        model.addAttribute("bedMap", toBedMap(bedService.list()));
        model.addAttribute("levelMap", toLevelMap(nurselevelService.list()));
        model.addAttribute("staffMap", toStaffMap(userService.list()));
        return "customer/checkin";
    }

    @ApiOperation("退住登记页")
    @GetMapping("/checkout")
    public String checkoutPage(Model model) {
        model.addAttribute("customers", customerService.list());
        model.addAttribute("customerMap", toCustomerMap(customerService.list()));
        return "customer/checkout";
    }

    @ApiOperation("外出记录页")
    @GetMapping("/outRecords")
    public String outRecordsPage(Model model) {
        model.addAttribute("customers", customerService.list());
        model.addAttribute("customerMap", toCustomerMap(customerService.list()));
        return "customer/outRecords";
    }

    @ApiOperation("膳食日历页")
    @GetMapping("/meal")
    public String mealPage(Model model) {
        model.addAttribute("foods", foodService.list());
        model.addAttribute("customers", customerService.list());
        model.addAttribute("foodMap", toFoodMap(foodService.list()));
        model.addAttribute("customerMap", toCustomerMap(customerService.list()));
        return "customer/meal";
    }

    @ApiOperation("饮食喜好页")
    @GetMapping("/preference")
    public String preferencePage(Model model) {
        model.addAttribute("foods", foodService.list());
        model.addAttribute("customers", customerService.list());
        model.addAttribute("foodMap", toFoodMap(foodService.list()));
        model.addAttribute("customerMap", toCustomerMap(customerService.list()));
        return "customer/preference";
    }

    // ===================== 分页查询 =====================

    @ApiOperation("客户分页查询")
    @PostMapping("/customerPage")
    @ResponseBody
    public ResultVo<Page<CustomerVo>> customerPage(String customerName, Integer manType, Integer userId,
                                                   Integer page, Integer limit) {
        return ResultVo.success(customerService.getCustomerPage(customerName, manType, userId, page, limit));
    }

    @ApiOperation("外出登记分页查询")
    @PostMapping("/outwardPage")
    @ResponseBody
    public ResultVo<Page<OutwardVo>> outwardPage(Integer customerId, Integer auditStatus,
                                                 Integer page, Integer limit) {
        return ResultVo.success(outwardService.getOutwardPage(customerId, auditStatus, page, limit));
    }

    @ApiOperation("退住登记分页查询")
    @PostMapping("/backdownPage")
    @ResponseBody
    public ResultVo<Page<BackdownVo>> backdownPage(Integer customerId, Integer auditStatus,
                                                   Integer page, Integer limit) {
        return ResultVo.success(backdownService.getBackdownPage(customerId, auditStatus, page, limit));
    }

    @ApiOperation("食品分页查询")
    @PostMapping("/foodPage")
    @ResponseBody
    public ResultVo<Page<Food>> foodPage(String keyword, Integer page, Integer limit) {
        return ResultVo.success(foodService.getFoodPage(keyword, page, limit));
    }

    @ApiOperation("膳食日历分页查询")
    @PostMapping("/mealPage")
    @ResponseBody
    public ResultVo<Page<Meal>> mealPage(Integer customerId, Integer page, Integer limit) {
        return ResultVo.success(mealService.getMealPage(customerId, page, limit));
    }

    // ===================== 客户增删改 =====================

    @ApiOperation("新增/修改客户（有 id 为修改）")
    @PostMapping("/saveCustomer")
    @ResponseBody
    public ResultVo<Void> saveCustomer(Customer customer) {
        if (customer.getId() != null) {
            customerService.updateById(customer);
        } else {
            customerService.save(customer);
        }
        // 联动床位使用详情：入住占用 / 换床 / 解除（bedId 为空）
        if (customer.getId() != null) {
            beddetailsService.ensureOccupying(customer.getId(), customer.getBedId());
        }
        return ResultVo.success();
    }

    @ApiOperation("删除客户（逻辑删除）")
    @PostMapping("/removeCustomer")
    @ResponseBody
    public ResultVo<Void> removeCustomer(Integer id) {
        customerService.removeById(id);
        return ResultVo.success();
    }

    // ===================== 外出登记 =====================

    @ApiOperation("新增/修改外出登记")
    @PostMapping("/saveOutward")
    @ResponseBody
    public ResultVo<Void> saveOutward(Outward outward) {
        if (outward.getId() != null) {
            outwardService.updateById(outward);
        } else {
            outwardService.save(outward);
        }
        return ResultVo.success();
    }

    @ApiOperation("外出审批（修改 audit_status）")
    @PostMapping("/auditOutward")
    @ResponseBody
    public ResultVo<Void> auditOutward(Integer id, Integer auditStatus, String auditRemark) {
        Outward outward = new Outward();
        outward.setId(id);
        outward.setAuditStatus(auditStatus);
        outward.setAuditRemark(auditRemark);
        outwardService.updateById(outward);
        return ResultVo.success();
    }

    // ===================== 退住登记 =====================

    @ApiOperation("新增/修改退住登记")
    @PostMapping("/saveBackdown")
    @ResponseBody
    public ResultVo<Void> saveBackdown(Backdown backdown) {
        if (backdown.getId() != null) {
            backdownService.updateById(backdown);
        } else {
            backdownService.save(backdown);
        }
        return ResultVo.success();
    }

    @ApiOperation("退住审批（修改 audit_status）")
    @PostMapping("/auditBackdown")
    @ResponseBody
    public ResultVo<Void> auditBackdown(Integer id, Integer auditStatus, String auditRemark) {
        Backdown backdown = new Backdown();
        backdown.setId(id);
        backdown.setAuditStatus(auditStatus);
        backdown.setAuditRemark(auditRemark);
        backdownService.updateById(backdown);
        // 审批通过：释放该客户占用的床位（结束 beddetails + 床位置空闲）
        if (Integer.valueOf(1).equals(auditStatus)) {
            Backdown bd = backdownService.getById(id);
            if (bd != null && bd.getCustomerId() != null) {
                beddetailsService.releaseBedByCustomer(bd.getCustomerId());
            }
        }
        return ResultVo.success();
    }

    // ===================== 食品 =====================

    @ApiOperation("新增/修改食品")
    @PostMapping("/saveFood")
    @ResponseBody
    public ResultVo<Void> saveFood(Food food) {
        if (food.getId() != null) {
            foodService.updateById(food);
        } else {
            foodService.save(food);
        }
        return ResultVo.success();
    }

    @ApiOperation("删除食品")
    @PostMapping("/removeFood")
    @ResponseBody
    public ResultVo<Void> removeFood(Integer id) {
        foodService.removeById(id);
        return ResultVo.success();
    }

    // ===================== 客户喜好 =====================

    @ApiOperation("新增/修改客户喜好")
    @PostMapping("/savePreference")
    @ResponseBody
    public ResultVo<Void> savePreference(Customerpreference preference) {
        if (preference.getId() != null) {
            customerpreferenceService.updateById(preference);
        } else {
            customerpreferenceService.save(preference);
        }
        return ResultVo.success();
    }

    @ApiOperation("删除客户喜好")
    @PostMapping("/removePreference")
    @ResponseBody
    public ResultVo<Void> removePreference(Integer id) {
        customerpreferenceService.removeById(id);
        return ResultVo.success();
    }

    @ApiOperation("查询客户喜好列表")
    @PostMapping("/preferenceList")
    @ResponseBody
    public ResultVo<List<Customerpreference>> preferenceList(Integer customerId) {
        return ResultVo.success(customerpreferenceService.listByCustomer(customerId));
    }

    // ===================== 膳食日历 =====================

    @ApiOperation("新增/修改膳食日历")
    @PostMapping("/saveMeal")
    @ResponseBody
    public ResultVo<Void> saveMeal(Meal meal) {
        if (meal.getId() != null) {
            mealService.updateById(meal);
        } else {
            mealService.save(meal);
        }
        return ResultVo.success();
    }

    @ApiOperation("删除膳食日历")
    @PostMapping("/removeMeal")
    @ResponseBody
    public ResultVo<Void> removeMeal(Integer id) {
        mealService.removeById(id);
        return ResultVo.success();
    }

    // ===================== 名称映射辅助方法 =====================

    private Map<Integer, String> toBedMap(List<Bed> beds) {
        Map<Integer, String> map = new HashMap<>();
        for (Bed b : beds) {
            map.put(b.getId(), b.getBedNo());
        }
        return map;
    }

    private Map<Integer, String> toLevelMap(List<Nurselevel> levels) {
        Map<Integer, String> map = new HashMap<>();
        for (Nurselevel l : levels) {
            map.put(l.getId(), l.getLevelName());
        }
        return map;
    }

    private Map<Integer, String> toStaffMap(List<User> users) {
        Map<Integer, String> map = new HashMap<>();
        for (User u : users) {
            map.put(u.getId(), u.getNickname());
        }
        return map;
    }

    private Map<Integer, String> toFoodMap(List<Food> foods) {
        Map<Integer, String> map = new HashMap<>();
        for (Food f : foods) {
            map.put(f.getId(), f.getFoodName());
        }
        return map;
    }

    private Map<Integer, String> toCustomerMap(List<Customer> customers) {
        Map<Integer, String> map = new HashMap<>();
        for (Customer c : customers) {
            map.put(c.getId(), c.getCustomerName());
        }
        return map;
    }

}
