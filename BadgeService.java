package com.sipc115.service;

import java.util.Map;

public interface BadgeService {
    Integer updateBadgeState(String studentId, String field);
    Map<String, Integer> getAllBadgeState(String studentId);
}
