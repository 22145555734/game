package com.sipc115.controller;

import com.sipc115.pojo.Result;
import com.sipc115.service.BadgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
public class BadgeController {
    @Autowired
    private BadgeService badgeService;

    //徽章状态
    @GetMapping("/user/allBadgeStates")
    public Result allBadgeStates(@RequestParam String studentId) {
        if (studentId == null || studentId.isEmpty()) {
            return Result.error("学号为空");
        }

        Map<String, Integer> badgeMap;
        try {
            badgeMap = badgeService.getAllBadgeState(studentId);
        } catch (Exception e) {
            //捕获SQL执行异常
            return Result.error("查询失败：" + e.getMessage());
        }
        if(badgeMap == null || badgeMap.isEmpty()) {
            return Result.error("未查询到该学生的徽章状态");
        }
        return Result.success(badgeMap);
    }

    //方向完成情况
    @GetMapping("/user/updateBadgeState")
    public Result updateBadgeState(@RequestParam String studentId,
                             @RequestParam String field) {
        if (studentId == null || studentId.isEmpty()) {
            return Result.error("学号为空");
        }
        if (field == null || field.isEmpty()) {
            return Result.error("方向为空");
        }

        //校验field，防止SQL注入
        List<String> fields = Arrays.asList(
                "frontend", "backend", "product", "security", "algorithm", "iot", "game"
        );
        if (!fields.contains(field)) {
            return Result.error( field + "无效，请输入合法字段：" + fields);
        }

        Integer num;
        try {
            num = badgeService.updateBadgeState(studentId, field);
        } catch (Exception e) {
            return Result.error("更新失败：" + e.getMessage());
        }

        // 4. 根据受影响行数判断结果
        if (num == 0) {
            return Result.error("更新失败：没有此学生");
        }


        return Result.success("更新成功，徽章状态值已经更改为1");
    }
}
