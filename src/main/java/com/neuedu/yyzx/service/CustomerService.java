package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Customer;
import com.neuedu.yyzx.vo.CustomerVo;

/**
 * 客户服务
 *
 * @author neuedu
 */
public interface CustomerService extends IService<Customer> {

    /**
     * 分页查询客户（可按姓名模糊、老人类型、管家筛选），JOIN 返回床位号/护理级别名/管家姓名。
     */
    Page<CustomerVo> getCustomerPage(String customerName, Integer manType, Integer userId, Integer page, Integer limit);

}
