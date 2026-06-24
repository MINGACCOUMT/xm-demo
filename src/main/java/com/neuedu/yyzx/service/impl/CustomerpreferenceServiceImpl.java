package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.mapper.CustomerpreferenceMapper;
import com.neuedu.yyzx.pojo.Customerpreference;
import com.neuedu.yyzx.service.CustomerpreferenceService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 客户喜好服务实现
 *
 * @author neuedu
 */
@Service
public class CustomerpreferenceServiceImpl extends ServiceImpl<CustomerpreferenceMapper, Customerpreference> implements CustomerpreferenceService {

    @Override
    public List<Customerpreference> listByCustomer(Integer customerId) {
        QueryWrapper<Customerpreference> wrapper = new QueryWrapper<>();
        if (customerId != null) {
            wrapper.eq("customer_id", customerId);
        }
        wrapper.orderByDesc("id");
        return baseMapper.selectList(wrapper);
    }

}
