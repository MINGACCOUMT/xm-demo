package com.neuedu.yyzx.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.neuedu.yyzx.pojo.Outward;
import com.neuedu.yyzx.vo.OutwardVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 外出登记 Mapper
 *
 * @author neuedu
 */
@Mapper
public interface OutwardMapper extends BaseMapper<Outward> {

    /**
     * 分页查询外出登记（JOIN customer，返回客户姓名）。
     * 分页插件会自动追加 LIMIT，XML 中只写 SELECT。
     */
    IPage<OutwardVo> selectOutwardVoPage(IPage<OutwardVo> page,
                                         @Param("customerId") Integer customerId,
                                         @Param("auditStatus") Integer auditStatus);
}
