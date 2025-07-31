package com.sipc115.service;

import com.sipc115.pojo.vo.Result;


public interface BadgeService {
    Result updateBadgeState(String field);
    Result getAllBadgeState();
}

