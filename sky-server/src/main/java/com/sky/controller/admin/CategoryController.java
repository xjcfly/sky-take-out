package com.sky.controller.admin;
import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/category")
@Slf4j
@Api(tags = "分类管理相关接口")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    /**
     * 增加分类
     * @param categoryDTO
     */
    @ApiOperation("增加分类")
    @PostMapping
    public Result save(@RequestBody CategoryDTO categoryDTO) {
        log.info("新增分类：{}", categoryDTO);
        categoryService.save(categoryDTO);
        return Result.success();
    }
    /**
     * 分页查询
     * @param categoryPageQueryDTO
     */
    @ApiOperation("分页查询")
    @GetMapping("/page")
    public Result page(CategoryPageQueryDTO categoryPageQueryDTO) {
        log.info("分页查询分类，第{}页，每页{}条",
                categoryPageQueryDTO.getPage(),
                categoryPageQueryDTO.getPageSize());
        PageResult pageResult = categoryService.pageQuery(categoryPageQueryDTO);
        return Result.success(pageResult);
    }
    /**
     * 修改分类
     * @param categoryDTO
     */
    @ApiOperation("修改分类")
    @PutMapping
    public Result update(@RequestBody CategoryDTO categoryDTO) {
        log.info("修改分类：{}", categoryDTO);
        categoryService.update(categoryDTO);
        return Result.success();
    }
    /**
     * 删除分类
     * @param id
     */
    @ApiOperation("删除分类")
    @DeleteMapping
    public Result delete(@RequestParam Long id) {
        log.info("删除分类：{}", id);
        categoryService.delete(id);
        return Result.success();
    }
    /**
     * 修改分类状态
     * @param id
     * @param status
     */
    @ApiOperation("修改分类状态")
    @PostMapping("/status/{status}")
    public Result updateStatus(Long id, @PathVariable Integer status) {
        log.info("修改分类状态：{}", id);
        categoryService.updateStatus(id, status);
        return Result.success();
    }
    /**
     * 根据类型查询分类
     * @param type
     */
    @ApiOperation("根据类型查询分类")
    @GetMapping("/list")
    public Result queryByType(Integer type) {
        log.info("根据类型查询分类：{}", type);
        return Result.success(categoryService.queryByType(type));
    }
}
