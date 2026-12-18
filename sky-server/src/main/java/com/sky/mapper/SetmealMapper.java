package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.entity.SetmealDish;
import com.sky.vo.SetmealVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

import static com.sky.enumeration.OperationType.INSERT;
import static com.sky.enumeration.OperationType.UPDATE;

@Mapper
public interface SetmealMapper {

    /**
     * 根据分类id查询套餐的数量
     * @param id
     * @return
     */
    Integer countByCategoryId(Long id);
    /**
     * 分页查询套餐
     * @param setmealPageQueryDTO
     * @return
     */
    Page<SetmealVO> selectPage(SetmealPageQueryDTO setmealPageQueryDTO);
    /**
     * 新增套餐
     * @param setmeal
     */
    @AutoFill(value = INSERT)
    void insert(Setmeal setmeal);
    /**
     * 更新套餐
     * @param setmeal
     */
    @AutoFill(value = UPDATE)
    void update(Setmeal setmeal);
    /**
     * 根据id查询套餐
     * @param id
     * @return
     */
    Setmeal getById(Long id);
    /**
     * 根据id删除套餐
     * @param ids
     */

    void deleteBatch(List<Long> ids);
}
