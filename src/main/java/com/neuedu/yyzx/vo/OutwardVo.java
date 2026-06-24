package com.neuedu.yyzx.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * 外出登记视图对象（含客户姓名，用于列表直接显示中文名）。
 *
 * @author neuedu
 */
@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "OutwardVo", description = "外出登记（含客户姓名）")
public class OutwardVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键")
    private Integer id;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "创建者")
    private Integer createBy;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "更新者")
    private Integer updateBy;

    @ApiModelProperty(value = "逻辑删除(0:显示 1:隐藏)")
    private Integer isDeleted;

    @ApiModelProperty(value = "客户id")
    private Integer customerId;

    @ApiModelProperty(value = "外出时间")
    private Date outwardTime;

    @ApiModelProperty(value = "预计返回时间")
    private Date expectReturn;

    @ApiModelProperty(value = "实际返回时间")
    private Date realReturn;

    @ApiModelProperty(value = "外出事由")
    private String reason;

    @ApiModelProperty(value = "审批状态(0:待审 1:通过 2:驳回 3:撤回)")
    private Integer auditStatus;

    @ApiModelProperty(value = "审批备注")
    private String auditRemark;

    // ============ JOIN 出来的显示字段 ============

    @ApiModelProperty(value = "客户姓名(customer.customer_name)")
    private String customerName;

}
