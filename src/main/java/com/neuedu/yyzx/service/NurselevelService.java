package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Nursecontent;
import com.neuedu.yyzx.pojo.Nurselevel;

import java.util.List;

/**
 * 护理等级服务
 *
 * @author neuedu
 */
public interface NurselevelService extends IService<Nurselevel> {

    /**
     * 分页查询护理等级（可按等级名称模糊）。
     */
    Page<Nurselevel> getNurseLevelPage(String keyword, Integer page, Integer limit);

    /**
     * 为指定等级配置护理项目（先按 levelId 删除旧关联，再批量插入新关联）。
     */
    void saveLevelItems(Integer levelId, List<Integer> contentIds);

    /**
     * 查询指定等级已配置的护理项目列表。
     */
    List<Nursecontent> listContentsByLevel(Integer levelId);

}
