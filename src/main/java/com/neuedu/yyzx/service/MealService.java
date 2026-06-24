package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Meal;

/**
 * 膳食日历服务
 *
 * @author neuedu
 */
public interface MealService extends IService<Meal> {

    /**
     * 分页查询膳食日历（可按客户筛选）。
     */
    Page<Meal> getMealPage(Integer customerId, Integer page, Integer limit);

}
