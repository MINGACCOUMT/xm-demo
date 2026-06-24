package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.mapper.NurserecordMapper;
import com.neuedu.yyzx.pojo.Nurserecord;
import com.neuedu.yyzx.service.NurserecordService;
import com.neuedu.yyzx.vo.NurseRecordVo;
import org.springframework.stereotype.Service;

/**
 * 护理记录服务实现
 *
 * @author neuedu
 */
@Service
public class NurserecordServiceImpl extends ServiceImpl<NurserecordMapper, Nurserecord> implements NurserecordService {

    @Override
    public Page<NurseRecordVo> getNurseRecordPage(Integer customerId, Integer page, Integer limit) {
        Page<NurseRecordVo> p = new Page<>(page, limit);
        return (Page<NurseRecordVo>) baseMapper.selectNurseRecordVoPage(p, customerId);
    }

}
