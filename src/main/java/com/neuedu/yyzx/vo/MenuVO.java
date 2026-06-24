package com.neuedu.yyzx.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 菜单视图对象（含子菜单，用于侧边栏树渲染）。
 *
 * @author neuedu
 */
@Data
@ApiModel(value = "MenuVO", description = "菜单")
public class MenuVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "菜单id")
    private Integer id;

    @ApiModelProperty(value = "菜单名称")
    private String title;

    @ApiModelProperty(value = "访问路径")
    private String path;

    @ApiModelProperty(value = "图标")
    private String icon;

    @ApiModelProperty(value = "排序")
    private Integer sortOrder;

    @ApiModelProperty(value = "子菜单")
    private List<MenuVO> children;

}
