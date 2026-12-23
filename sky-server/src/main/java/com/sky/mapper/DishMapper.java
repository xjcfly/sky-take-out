package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.vo.DishVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

import static com.sky.enumeration.OperationType.INSERT;
import static com.sky.enumeration.OperationType.UPDATE;

@Mapper
public interface DishMapper {
    /**
     * 根据分类id查询菜品数量
     * @param categoryId
     * @return
     */
    Integer countByCategoryId(Long categoryId);
    /**
     * 新增菜品
     * @param dish
     */
    @AutoFill(value = INSERT)
    void insert(Dish dish);
    /**
     * 根据条件查询菜品分页列表
     * @param dishPageQueryDTO
     * @return
     */
    Page<DishVO> selectPage(DishPageQueryDTO dishPageQueryDTO);
    /**
     * 根据id查询菜品
     * @param id
     * @return
     */
    Dish getById(Long id);
    /**
     * 根据id删除菜品
     * @param ids
     */
    void deleteBatch(List<Long> ids);
    /**
     * 根据id修改菜品
     * @param dish
     */
    @AutoFill(value = UPDATE)
    void update(Dish dish);

    /**
     * 根据分类id查询菜品列表
     * @param categoryId
     * @return
     */
    List<Dish> selectlist(Long categoryId);
    /**
     * 根据分类id查询菜品列表
     * @param id
     * @return
     */

    List<Dish> getBySetmealId(Long id);
    /**
     * 根据条件查询菜品列表
     * @param dish
     * @return
     */
    List<Dish> list(Dish dish);
}
