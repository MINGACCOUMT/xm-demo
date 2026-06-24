package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.mapper.BedMapper;
import com.neuedu.yyzx.pojo.Bed;
import com.neuedu.yyzx.service.BedService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 床位服务实现
 *
 * @author neuedu
 */
@Service
public class BedServiceImpl extends ServiceImpl<BedMapper, Bed> implements BedService {

    @Override
    public Page<Bed> getBedPage(String bedNo, Integer roomId, Integer page, Integer limit) {
        Page<Bed> p = new Page<>(page, limit);
        QueryWrapper<Bed> wrapper = new QueryWrapper<>();
        if (StringUtils.hasText(bedNo)) {
            wrapper.like("bed_no", bedNo);
        }
        if (roomId != null) {
            wrapper.eq("room_id", roomId);
        }
        wrapper.orderByDesc("id");
        return baseMapper.selectPage(p, wrapper);
    }

}
