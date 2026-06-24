package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.mapper.BedMapper;
import com.neuedu.yyzx.mapper.CustomerMapper;
import com.neuedu.yyzx.mapper.BeddetailsMapper;
import com.neuedu.yyzx.pojo.Bed;
import com.neuedu.yyzx.pojo.Customer;
import com.neuedu.yyzx.pojo.Beddetails;
import com.neuedu.yyzx.service.BeddetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * 床位详情服务实现：含入住/退住/调换的床位状态联动（事务）。
 *
 * @author neuedu
 */
@Service
public class BeddetailsServiceImpl extends ServiceImpl<BeddetailsMapper, Beddetails> implements BeddetailsService {

    @Autowired
    private BedMapper bedMapper;

    @Autowired
    private CustomerMapper customerMapper;

    @Override
    public Page<Beddetails> getBeddetailsPage(Integer page, Integer limit) {
        Page<Beddetails> p = new Page<>(page, limit);
        QueryWrapper<Beddetails> wrapper = new QueryWrapper<>();
        wrapper.orderByDesc("id");
        return baseMapper.selectPage(p, wrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void ensureOccupying(Integer customerId, Integer bedId) {
        if (customerId == null) {
            return;
        }
        Beddetails open = getOne(new QueryWrapper<Beddetails>()
                .eq("customer_id", customerId).isNull("end_time").last("LIMIT 1"));
        if (bedId == null) {
            // 未指定床位：释放既有占用
            if (open != null) {
                releaseInternal(open);
            }
            return;
        }
        if (open == null) {
            occupyInternal(customerId, bedId);
            setCustomerBed(customerId, bedId);
        } else if (bedId.equals(open.getBedId())) {
            setBedStatus(bedId, 1);
            setCustomerBed(customerId, bedId);
        } else {
            // 换床：结束旧 + 占用新
            releaseInternal(open);
            occupyInternal(customerId, bedId);
            setCustomerBed(customerId, bedId);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void releaseBedByCustomer(Integer customerId) {
        if (customerId == null) {
            return;
        }
        List<Beddetails> opens = list(new QueryWrapper<Beddetails>()
                .eq("customer_id", customerId).isNull("end_time"));
        for (Beddetails d : opens) {
            releaseInternal(d);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void exchangeBed(Integer customerId, Integer newBedId) {
        releaseBedByCustomer(customerId);
        if (newBedId != null) {
            occupyInternal(customerId, newBedId);
            setCustomerBed(customerId, newBedId);
        }
    }

    // ===================== 内部方法 =====================

    private void occupyInternal(Integer customerId, Integer bedId) {
        Beddetails d = new Beddetails();
        d.setBedId(bedId);
        d.setCustomerId(customerId);
        d.setStartTime(new Date());
        save(d);
        setBedStatus(bedId, 1);
    }

    private void releaseInternal(Beddetails d) {
        d.setEndTime(new Date());
        updateById(d);
        if (d.getBedId() != null) {
            setBedStatus(d.getBedId(), 0);
        }
    }

    private void setBedStatus(Integer bedId, int status) {
        Bed b = new Bed();
        b.setId(bedId);
        b.setBedStatus(status);
        bedMapper.updateById(b);
    }

    private void setCustomerBed(Integer customerId, Integer bedId) {
        Customer c = new Customer();
        c.setId(customerId);
        c.setBedId(bedId);
        customerMapper.updateById(c);
    }

}
