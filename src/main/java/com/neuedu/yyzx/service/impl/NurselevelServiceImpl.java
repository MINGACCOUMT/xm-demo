package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.mapper.NurselevelMapper;
import com.neuedu.yyzx.mapper.NurselevelitemMapper;
import com.neuedu.yyzx.mapper.NursecontentMapper;
import com.neuedu.yyzx.pojo.Nursecontent;
import com.neuedu.yyzx.pojo.Nurselevel;
import com.neuedu.yyzx.pojo.Nurselevelitem;
import com.neuedu.yyzx.service.NurselevelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 护理等级服务实现
 *
 * @author neuedu
 */
@Service
public class NurselevelServiceImpl extends ServiceImpl<NurselevelMapper, Nurselevel> implements NurselevelService {

    @Autowired
    private NurselevelitemMapper nurselevelitemMapper;

    @Autowired
    private NursecontentMapper nursecontentMapper;

    @Override
    public Page<Nurselevel> getNurseLevelPage(String keyword, Integer page, Integer limit) {
        Page<Nurselevel> p = new Page<>(page, limit);
        QueryWrapper<Nurselevel> wrapper = new QueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like("level_name", keyword);
        }
        wrapper.orderByDesc("id");
        return baseMapper.selectPage(p, wrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveLevelItems(Integer levelId, List<Integer> contentIds) {
        // 先删除该等级下所有旧关联
        QueryWrapper<Nurselevelitem> wrapper = new QueryWrapper<>();
        wrapper.eq("level_id", levelId);
        nurselevelitemMapper.delete(wrapper);

        // 再批量插入新关联
        if (contentIds != null && !contentIds.isEmpty()) {
            List<Nurselevelitem> list = new ArrayList<>();
            for (Integer contentId : contentIds) {
                Nurselevelitem item = new Nurselevelitem();
                item.setLevelId(levelId);
                item.setNurseContentId(contentId);
                list.add(item);
            }
            for (Nurselevelitem item : list) {
                nurselevelitemMapper.insert(item);
            }
        }
    }

    @Override
    public List<Nursecontent> listContentsByLevel(Integer levelId) {
        QueryWrapper<Nurselevelitem> wrapper = new QueryWrapper<>();
        wrapper.eq("level_id", levelId);
        List<Nurselevelitem> items = nurselevelitemMapper.selectList(wrapper);
        if (items.isEmpty()) {
            return Collections.emptyList();
        }
        List<Integer> contentIds = new ArrayList<>();
        for (Nurselevelitem item : items) {
            contentIds.add(item.getNurseContentId());
        }
        QueryWrapper<Nursecontent> cWrapper = new QueryWrapper<>();
        cWrapper.in("id", contentIds);
        return nursecontentMapper.selectList(cWrapper);
    }

}
