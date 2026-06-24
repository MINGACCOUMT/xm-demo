package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Food;

/**
 * 食品服务
 *
 * @author neuedu
 */
public interface FoodService extends IService<Food> {

    /**
     * 分页查询食品（可按名称模糊）。
     */
    Page<Food> getFoodPage(String keyword, Integer page, Integer limit);

}
