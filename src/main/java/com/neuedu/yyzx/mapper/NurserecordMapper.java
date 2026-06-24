package com.neuedu.yyzx.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.neuedu.yyzx.pojo.Nurserecord;
import com.neuedu.yyzx.vo.NurseRecordVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 护理记录 Mapper
 *
 * @author neuedu
 */
@Mapper
public interface NurserecordMapper extends BaseMapper<Nurserecord> {

    /**
     * 分页查询护理记录（JOIN 客户/护理项目/执行人，返回中文名）。
     */
    IPage<NurseRecordVo> selectNurseRecordVoPage(IPage<NurseRecordVo> page, @Param("customerId") Integer customerId);

}
