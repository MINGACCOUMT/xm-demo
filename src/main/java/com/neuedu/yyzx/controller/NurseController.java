package com.neuedu.yyzx.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neuedu.yyzx.pojo.Nursecontent;
import com.neuedu.yyzx.pojo.Nurselevel;
import com.neuedu.yyzx.pojo.Nurserecord;
import com.neuedu.yyzx.service.NursecontentService;
import com.neuedu.yyzx.service.NurselevelService;
import com.neuedu.yyzx.service.NurserecordService;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.NurseRecordVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 护理模块控制器：护理项目 / 护理等级 / 护理记录（页面渲染 + AJAX JSON 接口）。
 *
 * @author neuedu
 */
@Controller
@RequestMapping("/nurse")
@Api(tags = "护理管理")
public class NurseController {

    @Autowired
    private NursecontentService nursecontentService;

    @Autowired
    private NurselevelService nurselevelService;

    @Autowired
    private NurserecordService nurserecordService;

    // ===================== 护理项目 =====================

    @ApiOperation("护理项目页")
    @GetMapping("/nurseItem")
    public String nurseItemPage() {
        return "nurse/nurseItem";
    }

    @ApiOperation("护理项目分页查询")
    @PostMapping("/contentPage")
    @ResponseBody
    public ResultVo<Page<Nursecontent>> contentPage(String keyword, Integer page, Integer limit) {
        return ResultVo.success(nursecontentService.getNurseContentPage(keyword, page, limit));
    }

    @ApiOperation("新增/修改护理项目（有 id 为修改）")
    @PostMapping("/saveContent")
    @ResponseBody
    public ResultVo<Void> saveContent(Nursecontent content) {
        if (content.getId() != null) {
            nursecontentService.updateById(content);
        } else {
            nursecontentService.save(content);
        }
        return ResultVo.success();
    }

    @ApiOperation("删除护理项目（逻辑删除）")
    @PostMapping("/removeContent")
    @ResponseBody
    public ResultVo<Void> removeContent(Integer id) {
        nursecontentService.removeById(id);
        return ResultVo.success();
    }

    // ===================== 护理等级 =====================

    @ApiOperation("护理等级页")
    @GetMapping("/nurseLevel")
    public String nurseLevelPage(Model model) {
        model.addAttribute("allContents", nursecontentService.list());
        return "nurse/nurseLevel";
    }

    @ApiOperation("护理等级分页查询")
    @PostMapping("/levelPage")
    @ResponseBody
    public ResultVo<Page<Nurselevel>> levelPage(String keyword, Integer page, Integer limit) {
        return ResultVo.success(nurselevelService.getNurseLevelPage(keyword, page, limit));
    }

    @ApiOperation("新增/修改护理等级（有 id 为修改）")
    @PostMapping("/saveLevel")
    @ResponseBody
    public ResultVo<Void> saveLevel(Nurselevel level) {
        if (level.getId() != null) {
            nurselevelService.updateById(level);
        } else {
            nurselevelService.save(level);
        }
        return ResultVo.success();
    }

    @ApiOperation("删除护理等级（逻辑删除）")
    @PostMapping("/removeLevel")
    @ResponseBody
    public ResultVo<Void> removeLevel(Integer id) {
        nurselevelService.removeById(id);
        return ResultVo.success();
    }

    @ApiOperation("为护理等级配置项目")
    @PostMapping("/configLevelItems")
    @ResponseBody
    public ResultVo<Void> configLevelItems(Integer levelId, @RequestParam(value = "contentIds", required = false) List<Integer> contentIds) {
        nurselevelService.saveLevelItems(levelId, contentIds);
        return ResultVo.success();
    }

    @ApiOperation("查询护理等级已配置的项目")
    @GetMapping("/contentsByLevel")
    @ResponseBody
    public ResultVo<List<Nursecontent>> contentsByLevel(Integer levelId) {
        return ResultVo.success(nurselevelService.listContentsByLevel(levelId));
    }

    // ===================== 护理记录 =====================

    @ApiOperation("护理记录页")
    @GetMapping("/nurseRecord")
    public String nurseRecordPage(Model model) {
        model.addAttribute("contents", nursecontentService.list());
        return "nurse/nurseRecord";
    }

    @ApiOperation("护理记录分页查询")
    @PostMapping("/recordPage")
    @ResponseBody
    public ResultVo<Page<NurseRecordVo>> recordPage(Integer customerId, Integer page, Integer limit) {
        return ResultVo.success(nurserecordService.getNurseRecordPage(customerId, page, limit));
    }

    @ApiOperation("新增/修改护理记录（有 id 为修改）")
    @PostMapping("/saveRecord")
    @ResponseBody
    public ResultVo<Void> saveRecord(Nurserecord record) {
        if (record.getId() != null) {
            nurserecordService.updateById(record);
        } else {
            nurserecordService.save(record);
        }
        return ResultVo.success();
    }

    @ApiOperation("删除护理记录（逻辑删除）")
    @PostMapping("/removeRecord")
    @ResponseBody
    public ResultVo<Void> removeRecord(Integer id) {
        nurserecordService.removeById(id);
        return ResultVo.success();
    }

}
