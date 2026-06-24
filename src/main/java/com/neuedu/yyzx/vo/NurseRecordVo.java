package com.neuedu.yyzx.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * 护理记录视图对象（含客户名/护理项目名/执行人姓名，用于列表直接显示中文名）。
 *
 * @author neuedu
 */
@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "NurseRecordVo", description = "护理记录（含关联名称）")
public class NurseRecordVo implements Serializable {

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

    @ApiModelProperty(value = "护理项目id")
    private Integer nurseContentId;

    @ApiModelProperty(value = "执行人(健康管家)id")
    private Integer userId;

    @ApiModelProperty(value = "护理时间")
    private Date nurseTime;

    @ApiModelProperty(value = "护理记录备注")
    private String nurseRemark;

    // ============ JOIN 出来的显示字段 ============

    @ApiModelProperty(value = "客户名(customer.customer_name)")
    private String customerName;

    @ApiModelProperty(value = "护理项目名(nursecontent.nurse_content)")
    private String nurseContentName;

    @ApiModelProperty(value = "执行人姓名(user.nickname)")
    private String staffName;

}
