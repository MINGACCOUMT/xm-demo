package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Beddetails;

/**
 * 床位详情服务。
 * <p>
 * 提供床位使用详情的分页查询，以及入住/退住/调换时的床位状态联动：
 * 占用床位(bed_status=1 + 写 beddetails)、释放床位(写 end_time + bed_status=0)、调换(结束旧+开新)。
 *
 * @author neuedu
 */
public interface BeddetailsService extends IService<Beddetails> {

    /** 分页查询床位使用详情 */
    Page<Beddetails> getBeddetailsPage(Integer page, Integer limit);

    /**
     * 确保客户占用指定床位：无占用则占用；已占用同床位则仅校正状态；占用不同床位则换床；
     * bedId 为空则释放当前占用。用于入住/编辑客户。
     */
    void ensureOccupying(Integer customerId, Integer bedId);

    /** 释放客户当前占用的所有床位（退住时调用） */
    void releaseBedByCustomer(Integer customerId);

    /** 客户换床：结束旧床位使用 + 占用新床位 + 更新客户 bed_id */
    void exchangeBed(Integer customerId, Integer newBedId);

}
