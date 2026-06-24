package com.neuedu.yyzx.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.neuedu.yyzx.pojo.Customer;
import com.neuedu.yyzx.vo.CustomerVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 客户 Mapper
 *
 * @author neuedu
 */
@Mapper
public interface CustomerMapper extends BaseMapper<Customer> {

    /**
     * 分页查询客户（JOIN 床位/护理级别/管家，返回中文名）。
     * 分页插件会自动追加 LIMIT，XML 中只写 SELECT。
     */
    IPage<CustomerVo> selectCustomerVoPage(IPage<CustomerVo> page,
                                           @Param("customerName") String customerName,
                                           @Param("manType") Integer manType,
                                           @Param("userId") Integer userId);
}
