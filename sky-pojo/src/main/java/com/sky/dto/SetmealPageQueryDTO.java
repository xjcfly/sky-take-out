package com.sky.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
@ApiModel("套餐分页查询DTO")
public class SetmealPageQueryDTO implements Serializable {
    @ApiModelProperty("当前页码")
    private int page;
    @ApiModelProperty("每页显示的记录数")
    private int pageSize;
    @ApiModelProperty("套餐名称")
    private String name;
    @ApiModelProperty("分类id")
    private Integer categoryId;
    @ApiModelProperty("状态 0表示禁用 1表示启用")
    private Integer status;

}
