package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.mapper.OutwardMapper;
import com.neuedu.yyzx.pojo.Outward;
import com.neuedu.yyzx.service.OutwardService;
import com.neuedu.yyzx.vo.OutwardVo;
import org.springframework.stereotype.Service;

/**
 * 外出登记服务实现
 *
 * @author neuedu
 */
@Service
public class OutwardServiceImpl extends ServiceImpl<OutwardMapper, Outward> implements OutwardService {

    @Override
    public Page<OutwardVo> getOutwardPage(Integer customerId, Integer auditStatus, Integer page, Integer limit) {
        Page<OutwardVo> p = new Page<>(page, limit);
        // JOIN 自定义 SQL（XML）：客户姓名；条件与排序均在 XML 中处理。
        return (Page<OutwardVo>) baseMapper.selectOutwardVoPage(p, customerId, auditStatus);
    }

}
