package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CategoryMapper {
    /**
     * 新增分类
     */
    void insert(Category category);

    /**
     * 分页查询分类
     */
    Page<Category> selectPage(CategoryPageQueryDTO categoryPageQueryDTO);

    /**
     * 根据id修改分类
     */
    void update(Category category);

    /**
     * 根据id删除分类
     */
    void delete(Long id);
    /**
     * 根据类型查询分类
     */

    List<Category> list(Integer type);
}
