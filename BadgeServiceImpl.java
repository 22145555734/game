package com.sipc115.service.Impl;

import com.sipc115.mapper.BadgeMapper;
import com.sipc115.service.BadgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class BadgeServiceImpl implements BadgeService {
    @Autowired
    private BadgeMapper badgeMapper;

    @Override
    public Integer updateBadgeState(String studentId, String field) {
        return badgeMapper.updateBadgeState(studentId,field);
    }

    @Override
    public Map<String, Integer> getAllBadgeState(String studentId) {

        return badgeMapper.getAllBadgeState(studentId);
    }
}
