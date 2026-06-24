package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Nursecontent;

/**
 * 护理内容服务
 *
 * @author neuedu
 */
public interface NursecontentService extends IService<Nursecontent> {

    /**
     * 分页查询护理内容（可按项目名称模糊）。
     */
    Page<Nursecontent> getNurseContentPage(String keyword, Integer page, Integer limit);

}
