package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Backdown;
import com.neuedu.yyzx.vo.BackdownVo;

/**
 * 退住登记服务
 *
 * @author neuedu
 */
public interface BackdownService extends IService<Backdown> {

    /**
     * 分页查询退住登记（可按客户、审批状态筛选），JOIN 返回客户姓名。
     */
    Page<BackdownVo> getBackdownPage(Integer customerId, Integer auditStatus, Integer page, Integer limit);

}
