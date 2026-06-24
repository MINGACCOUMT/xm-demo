package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Bed;

/**
 * 床位服务
 *
 * @author neuedu
 */
public interface BedService extends IService<Bed> {

    /**
     * 分页查询床位（可按床位号模糊、房间精确）。
     */
    Page<Bed> getBedPage(String bedNo, Integer roomId, Integer page, Integer limit);

}
