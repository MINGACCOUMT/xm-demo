package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.mapper.BackdownMapper;
import com.neuedu.yyzx.pojo.Backdown;
import com.neuedu.yyzx.service.BackdownService;
import com.neuedu.yyzx.vo.BackdownVo;
import org.springframework.stereotype.Service;

/**
 * 退住登记服务实现
 *
 * @author neuedu
 */
@Service
public class BackdownServiceImpl extends ServiceImpl<BackdownMapper, Backdown> implements BackdownService {

    @Override
    public Page<BackdownVo> getBackdownPage(Integer customerId, Integer auditStatus, Integer page, Integer limit) {
        Page<BackdownVo> p = new Page<>(page, limit);
        // JOIN 自定义 SQL（XML）：客户姓名；条件与排序均在 XML 中处理。
        return (Page<BackdownVo>) baseMapper.selectBackdownVoPage(p, customerId, auditStatus);
    }

}
