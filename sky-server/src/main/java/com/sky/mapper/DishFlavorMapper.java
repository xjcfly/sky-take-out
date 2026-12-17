package com.sky.mapper;

import com.sky.dto.DishDTO;
import com.sky.entity.DishFlavor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DishFlavorMapper {
    /**
     * 批量插入口味数据
     * @param flavors
     */
    void insertBatch(@Param("flavors") List<DishFlavor> flavors);

    /**
     * 根据菜品id删除口味数据
     * @param dishIds
     */
    void deleteByDishIdBatch(List<Long> dishIds);
    /**
     * 根据菜品id查询口味数据
     * @param id
     * @return
     */

    List<DishFlavor> getByDishId(Long id);
}
