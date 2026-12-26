package com.eldercare.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("elder")
public class Elder {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private Integer gender;          // 1男 2女
    private LocalDate birthDate;
    private String idCard;
    private String phone;
    private String address;
    private String community;
    private String grid;
    private String healthNote;
    private String emergencyContact;
    private Integer status;          // 1正常 0停用
    private LocalDateTime createdAt;
}