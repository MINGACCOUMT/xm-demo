package com.neuedu.yyzx.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neuedu.yyzx.pojo.Bed;
import com.neuedu.yyzx.pojo.Beddetails;
import com.neuedu.yyzx.pojo.Customer;
import com.neuedu.yyzx.pojo.Room;
import com.neuedu.yyzx.service.BedService;
import com.neuedu.yyzx.service.BeddetailsService;
import com.neuedu.yyzx.service.CustomerService;
import com.neuedu.yyzx.service.RoomService;
import com.neuedu.yyzx.utils.ResultVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * 床位控制器：床位示意图 + 床位管理（房间/床位/床位详情）。
 *
 * @author neuedu
 */
@Controller
@RequestMapping("/bed")
@Api(tags = "床位管理")
public class BedController {

    @Autowired
    private RoomService roomService;

    @Autowired
    private BedService bedService;

    @Autowired
    private BeddetailsService beddetailsService;

    @Autowired
    private CustomerService customerService;

    // ===================== 页面渲染 =====================

    @ApiOperation("床位示意图页")
    @GetMapping("/bedMap")
    public String bedMapPage(Model model) {
        model.addAttribute("rooms", roomService.list());
        model.addAttribute("beds", bedService.list());
        return "bed/bedMap";
    }

    @ApiOperation("床位管理页")
    @GetMapping("/bedManage")
    public String bedManagePage(Model model) {
        model.addAttribute("rooms", roomService.list());
        return "bed/bedManage";
    }

    // ===================== 分页接口 =====================

    @ApiOperation("房间分页查询")
    @PostMapping("/roomPage")
    @ResponseBody
    public ResultVo<Page<Room>> roomPage(String roomNo, Integer page, Integer limit) {
        return ResultVo.success(roomService.getRoomPage(roomNo, page, limit));
    }

    @ApiOperation("床位分页查询")
    @PostMapping("/bedPage")
    @ResponseBody
    public ResultVo<Page<Bed>> bedPage(String bedNo, Integer roomId, Integer page, Integer limit) {
        return ResultVo.success(bedService.getBedPage(bedNo, roomId, page, limit));
    }

    @ApiOperation("床位详情分页查询")
    @PostMapping("/beddetailsPage")
    @ResponseBody
    public ResultVo<Page<Beddetails>> beddetailsPage(Integer page, Integer limit) {
        return ResultVo.success(beddetailsService.getBeddetailsPage(page, limit));
    }

    // ===================== 增删改 =====================

    @ApiOperation("新增/修改房间（有 id 为修改）")
    @PostMapping("/saveRoom")
    @ResponseBody
    public ResultVo<Void> saveRoom(Room room) {
        if (room.getId() != null) {
            roomService.updateById(room);
        } else {
            roomService.save(room);
        }
        return ResultVo.success();
    }

    @ApiOperation("新增/修改床位（有 id 为修改）")
    @PostMapping("/saveBed")
    @ResponseBody
    public ResultVo<Void> saveBed(Bed bed) {
        if (bed.getId() != null) {
            bedService.updateById(bed);
        } else {
            bedService.save(bed);
        }
        return ResultVo.success();
    }

    @ApiOperation("删除房间（逻辑删除）")
    @PostMapping("/removeRoom")
    @ResponseBody
    public ResultVo<Void> removeRoom(Integer id) {
        roomService.removeById(id);
        return ResultVo.success();
    }

    @ApiOperation("删除床位（逻辑删除）")
    @PostMapping("/removeBed")
    @ResponseBody
    public ResultVo<Void> removeBed(Integer id) {
        bedService.removeById(id);
        return ResultVo.success();
    }

    // ===================== 床位使用详情（beddetails） =====================

    @ApiOperation("新增/修改床位使用详情")
    @PostMapping("/saveBeddetails")
    @ResponseBody
    public ResultVo<Void> saveBeddetails(Beddetails beddetails) {
        if (beddetails.getStartTime() == null) {
            beddetails.setStartTime(new Date());
        }
        if (beddetails.getId() != null) {
            beddetailsService.updateById(beddetails);
        } else {
            beddetailsService.save(beddetails);
        }
        return ResultVo.success();
    }

    @ApiOperation("更新床位使用详情-只能修改使用结束时间（结束床位占用）")
    @PostMapping("/closeBeddetails")
    @ResponseBody
    public ResultVo<Void> closeBeddetails(Integer id) {
        Beddetails d = new Beddetails();
        d.setId(id);
        d.setEndTime(new Date());
        beddetailsService.updateById(d);
        // 同步释放对应床位
        Beddetails full = beddetailsService.getById(id);
        if (full != null && full.getBedId() != null) {
            Bed b = new Bed();
            b.setId(full.getBedId());
            b.setBedStatus(0);
            bedService.updateById(b);
        }
        return ResultVo.success();
    }

    @ApiOperation("删除床位使用详情（逻辑删除）")
    @PostMapping("/removeBeddetails")
    @ResponseBody
    public ResultVo<Void> removeBeddetails(Integer id) {
        beddetailsService.removeById(id);
        return ResultVo.success();
    }

    // ===================== 床位调换 =====================

    @ApiOperation("床位调换页")
    @GetMapping("/exchange")
    public String exchangePage(Model model) {
        // 当前占用床位的客户（bed_id 不为空）
        model.addAttribute("customers", customerService.list(
                new QueryWrapper<Customer>().isNotNull("bed_id")));
        // 空闲床位
        model.addAttribute("freeBeds", bedService.list(
                new QueryWrapper<Bed>().eq("bed_status", 0)));
        // 客户→当前床位号、床位→号 映射，供前端展示
        model.addAttribute("bedMap", toBedMap(bedService.list()));
        return "bed/exchange";
    }

    @ApiOperation("执行床位调换（结束旧床位使用 + 占用新床位 + 更新客户床号）")
    @PostMapping("/exchange")
    @ResponseBody
    public ResultVo<Void> exchange(Integer customerId, Integer newBedId) {
        if (customerId == null || newBedId == null) {
            return ResultVo.fail("请选择客户与新床位");
        }
        beddetailsService.exchangeBed(customerId, newBedId);
        return ResultVo.success();
    }

    private java.util.Map<Integer, String> toBedMap(List<Bed> beds) {
        java.util.Map<Integer, String> map = new java.util.HashMap<>();
        for (Bed b : beds) {
            map.put(b.getId(), b.getBedNo());
        }
        return map;
    }

}
