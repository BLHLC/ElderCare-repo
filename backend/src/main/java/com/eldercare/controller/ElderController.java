package com.eldercare.controller;

import com.eldercare.common.Result;
import com.eldercare.entity.Elder;
import com.eldercare.service.ElderService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/elder")
public class ElderController {

    @Resource
    private ElderService elderService;

    /** 列表（不分页，支持按姓名/电话模糊搜索） */
    @GetMapping("/list")
    public Result<List<Elder>> list(@RequestParam(required = false) String keyword) {
        return Result.ok(elderService.listAll(keyword));
    }

    /** 详情 */
    @GetMapping("/{id}")
    public Result<Elder> detail(@PathVariable Long id) {
        return Result.ok(elderService.getById(id));
    }

    /** 新增 */
    @PostMapping
    public Result<Elder> add(@RequestBody Elder elder) {
        if (elder.getName() == null || elder.getName().isBlank()) {
            return Result.fail("老人姓名不能为空");
        }
        elder.setId(null);
        if (elder.getStatus() == null) elder.setStatus(1);
        elder.setCreatedAt(LocalDateTime.now());
        elderService.save(elder);
        return Result.ok(elder);
    }

    /** 修改 */
    @PutMapping("/{id}")
    public Result<Elder> update(@PathVariable Long id, @RequestBody Elder elder) {
        Elder old = elderService.getById(id);
        if (old == null) {
            return Result.fail("老人档案不存在");
        }
        elder.setId(id);
        elder.setCreatedAt(old.getCreatedAt()); // 保留创建时间
        elderService.updateById(elder);
        return Result.ok(elder);
    }

    /** 删除 */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        elderService.removeById(id);
        return Result.ok();
    }
}