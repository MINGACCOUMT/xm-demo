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
 * 客户实体
 *
 * @author neuedu
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("customer")
@ApiModel(value = "Customer对象", description = "客户")
public class Customer implements Serializable {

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

    @ApiModelProperty(value = "客户姓名")
    private String customerName;

    @ApiModelProperty(value = "性别(0:男 1:女)")
    private Integer customerSex;

    @ApiModelProperty(value = "年龄")
    private Integer customerAge;

    @ApiModelProperty(value = "出生日期")
    private String birthday;

    @ApiModelProperty(value = "身份证号")
    private String idcard;

    @ApiModelProperty(value = "血型")
    private String bloodType;

    @ApiModelProperty(value = "身高")
    private String height;

    @ApiModelProperty(value = "床号(床位id)")
    private Integer bedId;

    @ApiModelProperty(value = "护理等级id")
    private Integer levelId;

    @ApiModelProperty(value = "房间号")
    private String roomNo;

    @ApiModelProperty(value = "所属楼房")
    private String buildingNo;

    @ApiModelProperty(value = "入住时间")
    private String checkinDate;

    @ApiModelProperty(value = "合同到期时间")
    private String expirationDate;

    @ApiModelProperty(value = "联系电话")
    private String contactTel;

    @ApiModelProperty(value = "家属")
    private String familyMember;

    @ApiModelProperty(value = "注意事项")
    private String attention;

    @ApiModelProperty(value = "身心状况")
    private String psychosomaticState;

    @ApiModelProperty(value = "头像路径")
    private String filepath;

    @ApiModelProperty(value = "老人类型(1:自理 2:护理 3:无管家)")
    private Integer manType;

    @ApiModelProperty(value = "关联健康管家id")
    private Integer userId;

}
