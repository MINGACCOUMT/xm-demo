package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.mapper.CustomernurseitemMapper;
import com.neuedu.yyzx.pojo.Customernurseitem;
import com.neuedu.yyzx.service.CustomernurseitemService;
import com.neuedu.yyzx.vo.CustNurseItemVo;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * 顾客护理条目服务实现
 *
 * @author neuedu
 */
@Service
public class CustomernurseitemServiceImpl extends ServiceImpl<CustomernurseitemMapper, Customernurseitem> implements CustomernurseitemService {

    @Override
    public Page<CustNurseItemVo> getCustNurseItemPage(Integer customerId, Integer page, Integer limit) {
        Page<CustNurseItemVo> p = new Page<>(page, limit);
        return (Page<CustNurseItemVo>) baseMapper.selectCustNurseItemVoPage(p, customerId);
    }

    @Override
    public boolean existsItem(Integer customerId, Integer nurseContentId) {
        QueryWrapper<Customernurseitem> wrapper = new QueryWrapper<>();
        wrapper.eq("customer_id", customerId);
        wrapper.eq("nurse_content_id", nurseContentId);
        return baseMapper.selectCount(wrapper) > 0;
    }

    @Override
    public boolean renewItem(Integer id, Date expireTime) {
        Customernurseitem item = new Customernurseitem();
        item.setId(id);
        item.setExpireTime(expireTime);
        return baseMapper.updateById(item) > 0;
    }

    @Override
    public int removeByLevel(Integer customerId, Integer levelId) {
        QueryWrapper<Customernurseitem> wrapper = new QueryWrapper<>();
        wrapper.eq("customer_id", customerId);
        if (levelId != null) {
            wrapper.eq("level_id", levelId);
        }
        return baseMapper.delete(wrapper);
    }

}
