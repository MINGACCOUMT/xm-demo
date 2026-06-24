package com.neuedu.yyzx.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * 退住登记实体
 *
 * @author neuedu
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("backdown")
@ApiModel(value = "Backdown对象", description = "退住登记")
public class Backdown implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键")
    @TableId(value = "id", type = IdType.AUTO)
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
    @TableLogic
    private Integer isDeleted;

    @ApiModelProperty(value = "客户id")
    private Integer customerId;

    @ApiModelProperty(value = "退住时间")
    private Date backdownTime;

    @ApiModelProperty(value = "退住原因")
    private String reason;

    @ApiModelProperty(value = "审批状态(0:待审 1:通过 2:驳回 3:撤回)")
    private Integer auditStatus;

    @ApiModelProperty(value = "审批备注")
    private String auditRemark;

}
