package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Outward;
import com.neuedu.yyzx.vo.OutwardVo;

/**
 * 外出登记服务
 *
 * @author neuedu
 */
public interface OutwardService extends IService<Outward> {

    /**
     * 分页查询外出登记（可按客户、审批状态筛选），JOIN 返回客户姓名。
     */
    Page<OutwardVo> getOutwardPage(Integer customerId, Integer auditStatus, Integer page, Integer limit);

}
