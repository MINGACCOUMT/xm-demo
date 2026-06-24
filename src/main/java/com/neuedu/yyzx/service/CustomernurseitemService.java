package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Customernurseitem;
import com.neuedu.yyzx.vo.CustNurseItemVo;

import java.util.Date;

/**
 * 顾客护理条目服务
 *
 * @author neuedu
 */
public interface CustomernurseitemService extends IService<Customernurseitem> {

    /**
     * 分页查询客户的护理条目（可按客户筛选，返回含中文名的 VO）。
     */
    Page<CustNurseItemVo> getCustNurseItemPage(Integer customerId, Integer page, Integer limit);

    /**
     * 判断客户是否已配置某护理项目。
     */
    boolean existsItem(Integer customerId, Integer nurseContentId);

    /**
     * 续费：仅更新到期时间。
     */
    boolean renewItem(Integer id, Date expireTime);

    /**
     * 移除客户指定护理级别下的全部护理条目（级联移除）。
     */
    int removeByLevel(Integer customerId, Integer levelId);

}
