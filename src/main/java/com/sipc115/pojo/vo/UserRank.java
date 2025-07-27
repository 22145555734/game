package com.sipc115.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRank {

    private String name;

    private LocalDateTime updateTime;

    public Integer totalBadges;//这个是表没有的字段， 用于统计徽章总数
}
