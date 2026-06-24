package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.mapper.FoodMapper;
import com.neuedu.yyzx.pojo.Food;
import com.neuedu.yyzx.service.FoodService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 食品服务实现
 *
 * @author neuedu
 */
@Service
public class FoodServiceImpl extends ServiceImpl<FoodMapper, Food> implements FoodService {

    @Override
    public Page<Food> getFoodPage(String keyword, Integer page, Integer limit) {
        Page<Food> p = new Page<>(page, limit);
        QueryWrapper<Food> wrapper = new QueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like("food_name", keyword);
        }
        wrapper.orderByDesc("id");
        return baseMapper.selectPage(p, wrapper);
    }

}
