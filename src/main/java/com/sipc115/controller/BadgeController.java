package com.sipc115.controller;

import com.sipc115.pojo.vo.Result;
import com.sipc115.service.BadgeService;
import com.sipc115.service.Impl.BadgeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
public class BadgeController {
    @Autowired
    private BadgeService badgeService;
    @Autowired
    private BadgeServiceImpl badgeServiceIml;

    //更新徽章状态
    @GetMapping("/user/updateBadgeState")
    public Result updateBadgeState(@RequestParam String field) {
        return badgeService.updateBadgeState(field);
    }

    //查询所有徽章状态
    @GetMapping("/user/allBadgeStates")
    public Result allBadgeStates() {
        return badgeService.getAllBadgeState();
    }
}
