package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.mapper.MealMapper;
import com.neuedu.yyzx.pojo.Meal;
import com.neuedu.yyzx.service.MealService;
import org.springframework.stereotype.Service;

/**
 * 膳食日历服务实现
 *
 * @author neuedu
 */
@Service
public class MealServiceImpl extends ServiceImpl<MealMapper, Meal> implements MealService {

    @Override
    public Page<Meal> getMealPage(Integer customerId, Integer page, Integer limit) {
        Page<Meal> p = new Page<>(page, limit);
        QueryWrapper<Meal> wrapper = new QueryWrapper<>();
        if (customerId != null) {
            wrapper.eq("customer_id", customerId);
        }
        wrapper.orderByDesc("id");
        return baseMapper.selectPage(p, wrapper);
    }

}
