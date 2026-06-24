package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.mapper.CustomerMapper;
import com.neuedu.yyzx.pojo.Customer;
import com.neuedu.yyzx.service.CustomerService;
import com.neuedu.yyzx.vo.CustomerVo;
import org.springframework.stereotype.Service;

/**
 * 客户服务实现
 *
 * @author neuedu
 */
@Service
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer> implements CustomerService {

    @Override
    public Page<CustomerVo> getCustomerPage(String customerName, Integer manType, Integer userId, Integer page, Integer limit) {
        Page<CustomerVo> p = new Page<>(page, limit);
        // JOIN 自定义 SQL（XML）：床位号/护理级别名/管家姓名；条件与排序均在 XML 中处理。
        return (Page<CustomerVo>) baseMapper.selectCustomerVoPage(p, customerName, manType, userId);
    }

}
