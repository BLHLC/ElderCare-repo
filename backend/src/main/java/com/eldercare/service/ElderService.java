package com.eldercare.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eldercare.entity.Elder;
import com.eldercare.mapper.ElderMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class ElderService extends ServiceImpl<ElderMapper, Elder> {

    public List<Elder> listAll(String keyword) {
        LambdaQueryWrapper<Elder> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            qw.like(Elder::getName, keyword)
                    .or()
                    .like(Elder::getPhone, keyword);
        }
        qw.orderByDesc(Elder::getId);
        return this.list(qw);
    }
}