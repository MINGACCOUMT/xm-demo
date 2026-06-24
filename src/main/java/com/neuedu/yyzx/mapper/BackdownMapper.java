package com.neuedu.yyzx.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.neuedu.yyzx.pojo.Backdown;
import com.neuedu.yyzx.vo.BackdownVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 退住登记 Mapper
 *
 * @author neuedu
 */
@Mapper
public interface BackdownMapper extends BaseMapper<Backdown> {

    /**
     * 分页查询退住登记（JOIN customer，返回客户姓名）。
     * 分页插件会自动追加 LIMIT，XML 中只写 SELECT。
     */
    IPage<BackdownVo> selectBackdownVoPage(IPage<BackdownVo> page,
                                           @Param("customerId") Integer customerId,
                                           @Param("auditStatus") Integer auditStatus);
}
