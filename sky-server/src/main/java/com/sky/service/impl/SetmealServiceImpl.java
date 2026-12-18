package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.entity.DishFlavor;
import com.sky.entity.Setmeal;
import com.sky.entity.SetmealDish;
import com.sky.mapper.SetmealDishMapper;
import com.sky.mapper.SetmealMapper;
import com.sky.result.PageResult;
import com.sky.service.SetmealService;
import com.sky.vo.DishVO;
import com.sky.vo.SetmealVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
public class SetmealServiceImpl implements SetmealService {
    @Autowired
    private SetmealMapper setmealMapper;
    @Autowired
    private SetmealDishMapper setmealDishMapper;

    /**
     * 分页查询套餐信息
     * @param setmealPageQueryDTO
     * @return
     */
    @Override
    public PageResult page(SetmealPageQueryDTO setmealPageQueryDTO) {
        //开始分页查询
        PageHelper.startPage(setmealPageQueryDTO.getPage(),
                setmealPageQueryDTO.getPageSize());
        //执行分页查询
        Page<SetmealVO> page = setmealMapper.selectPage(setmealPageQueryDTO);
        //返回结果
        return new PageResult(page.getTotal(), page.getResult());
    }

    /**
     * 新增套餐
     * @param setmealDTO
     */
    @Override
    @Transactional
    public void save(SetmealDTO setmealDTO) {
        //将SetmealDTO转换成Setmeal
        Setmeal setmeal = new Setmeal();
        //复制属性
        BeanUtils.copyProperties(setmealDTO, setmeal);
        //保存套餐基本信息
        setmealMapper.insert(setmeal);
        //获取套餐id
        Long setmealId = setmeal.getId();
        //保存套餐和菜品的关联关系
        List<SetmealDish> setmealDishes = setmealDTO.getSetmealDishes();
        //判断关联关系列表是否为空
        if (setmealDishes != null && setmealDishes.size() > 0) {
            for (SetmealDish setmealDish : setmealDishes) {
                //设置套餐id
                setmealDish.setSetmealId(setmealId);
            }
            //保存套餐和菜品的关联关系
            setmealDishMapper.insertBatch(setmealDishes);
            }
        }
    /**
     * 修改套餐和菜品的关联关系
     * @param setmealDTO
     */
    @Override
    @Transactional
    public void updateWithDish(SetmealDTO setmealDTO) {
        //将SetmealDTO转换成Setmeal
        Setmeal setmeal = new Setmeal();
        //复制属性
        BeanUtils.copyProperties(setmealDTO, setmeal);
        //更新套餐基本信息
        setmealMapper.update(setmeal);
        //获取套餐id
        List<Long> ids = Collections.singletonList(setmealDTO.getId());
        //删除套餐和菜品的关联关系
        setmealDishMapper.deleteBySetmealId(ids);
        //更新套餐和菜品的关联关系
        List<SetmealDish> setmealDishes = setmealDTO.getSetmealDishes();
        //判断关联关系列表是否为空
        if(setmealDishes != null && setmealDishes.size() > 0){
            for (SetmealDish setmealDish : setmealDishes) {
                setmealDish.setSetmealId(setmealDTO.getId());
            }
            //保存套餐和菜品的关联关系
            setmealDishMapper.insertBatch(setmealDishes);
        }

    }

    /**
     * 根据id查询套餐信息
     * @param id
     * @return
     */
    @Override
    public SetmealVO getById(Long id) {
        // 根据id查询套餐
        Setmeal setmeal = setmealMapper.getById(id);
        // 根据id查询菜品
        List<SetmealDish> setmealDishes = setmealDishMapper.getBySetmealId(id);
        // 创建SetmealVO对象
        SetmealVO setmealVO = new SetmealVO();
        // 复制属性，将setmeal中的属性复制到setmealVO中
        BeanUtils.copyProperties(setmeal, setmealVO);
        // 设置属性，将setmealDishes中的属性复制到setmealVO中
        setmealVO.setSetmealDishes(setmealDishes);
        return setmealVO;
    }
    /**
     * 修改套餐状态
     * @param status
     * @param id
     */
    @Override
    public void updateStatus(Integer status, Long id) {
        Setmeal setmeal = Setmeal.builder()
                .id(id)
                .status(status)
                .build();
        setmealMapper.update(setmeal);
    }
}