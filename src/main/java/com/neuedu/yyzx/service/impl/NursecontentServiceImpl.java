package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.mapper.NursecontentMapper;
import com.neuedu.yyzx.pojo.Nursecontent;
import com.neuedu.yyzx.service.NursecontentService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 护理内容服务实现
 *
 * @author neuedu
 */
@Service
public class NursecontentServiceImpl extends ServiceImpl<NursecontentMapper, Nursecontent> implements NursecontentService {

    @Override
    public Page<Nursecontent> getNurseContentPage(String keyword, Integer page, Integer limit) {
        Page<Nursecontent> p = new Page<>(page, limit);
        QueryWrapper<Nursecontent> wrapper = new QueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like("nurse_content", keyword);
        }
        wrapper.orderByDesc("id");
        return baseMapper.selectPage(p, wrapper);
    }

}
