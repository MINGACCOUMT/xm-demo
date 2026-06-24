package com.neuedu.yyzx.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.neuedu.yyzx.pojo.Customernurseitem;
import com.neuedu.yyzx.vo.CustNurseItemVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 顾客护理条目 Mapper
 *
 * @author neuedu
 */
@Mapper
public interface CustomernurseitemMapper extends BaseMapper<Customernurseitem> {

    /**
     * 分页查询客户的护理条目（JOIN 客户/护理项目，返回中文名）。
     */
    IPage<CustNurseItemVo> selectCustNurseItemVoPage(IPage<CustNurseItemVo> page, @Param("customerId") Integer customerId);

}
