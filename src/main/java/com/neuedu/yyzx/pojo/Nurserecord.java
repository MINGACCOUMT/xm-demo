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
 * 护理记录实体
 *
 * @author neuedu
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("nurserecord")
@ApiModel(value = "Nurserecord对象", description = "护理记录")
public class Nurserecord implements Serializable {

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

    @ApiModelProperty(value = "护理项目id")
    private Integer nurseContentId;

    @ApiModelProperty(value = "执行人(健康管家)id")
    private Integer userId;

    @ApiModelProperty(value = "护理时间")
    private Date nurseTime;

    @ApiModelProperty(value = "护理记录备注")
    private String nurseRemark;

}
