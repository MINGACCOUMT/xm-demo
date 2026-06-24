package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Customerpreference;

import java.util.List;

/**
 * 客户喜好服务
 *
 * @author neuedu
 */
public interface CustomerpreferenceService extends IService<Customerpreference> {

    /**
     * 查询指定客户的喜好列表。
     */
    List<Customerpreference> listByCustomer(Integer customerId);

}
