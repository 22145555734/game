package com.sipc115.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Time;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Integer id;

    private String name;

    private String studentId;

    private LocalDateTime updateTime;
    private Integer forntend;
    private Integer backend;
    private Integer product;
    private Integer security;
    private Integer algorithm;
    private Integer iot;
    private Integer game;

    public Integer totalBadges;//这个是表没有的字段， 用于统计徽章总数


}
