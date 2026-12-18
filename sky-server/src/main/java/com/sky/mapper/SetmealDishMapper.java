package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.entity.SetmealDish;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

import static com.sky.enumeration.OperationType.INSERT;

@Mapper
public interface SetmealDishMapper {
    /**
     * 根据菜品id查询套餐菜品id
     * @param dishIds
     * @return
     */
    List<Long> getSetmealDishIds(List<Long> dishIds);
    /**
     * 批量保存套餐菜品
     * @param setmealDishes
     */
    void insertBatch(List<SetmealDish> setmealDishes);

    /**
     * 根据套餐id删除套餐菜品
     * @param ids
     */
    void deleteBySetmealId(List<Long> ids);

    /**
     * 根据套餐id查询套餐菜品
     * @param id
     * @return
     */
    List<SetmealDish> getBySetmealId(Long id);

}
