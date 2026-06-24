package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Nurserecord;
import com.neuedu.yyzx.vo.NurseRecordVo;

/**
 * 护理记录服务
 *
 * @author neuedu
 */
public interface NurserecordService extends IService<Nurserecord> {

    /**
     * 分页查询护理记录（可按客户筛选，返回含中文名的 VO）。
     */
    Page<NurseRecordVo> getNurseRecordPage(Integer customerId, Integer page, Integer limit);

}
