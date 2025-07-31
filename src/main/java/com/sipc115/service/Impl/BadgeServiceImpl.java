package com.sipc115.service.Impl;

import com.sipc115.context.AuthContextHolder;
import com.sipc115.mapper.BadgeMapper;
import com.sipc115.pojo.vo.Result;
import com.sipc115.service.BadgeService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class BadgeServiceImpl implements BadgeService {
    private static final String SIGN_KEY = "YinnnH";
    @Autowired
    private BadgeMapper badgeMapper;

    @Override
    public Result updateBadgeState(String field) {
        //从ThreadLocal获取令牌
        String authorization = AuthContextHolder.getAuthorization();
        if (authorization == null || authorization.isEmpty()) {
            return authorizationErr();
        }

        String studentId = getStudentId(authorization);

        if (studentId == null || studentId.isEmpty()) {
            return studentIdErr();
        }
        if (field == null || field.isEmpty()) {
            System.err.println("方向为空");
            return Result.error("方向为空");
        }

        //校验field，防止SQL注入
        List<String> fields = Arrays.asList(
                "frontend", "backend", "product", "security", "algorithm", "iot", "game"
        );
        if (!fields.contains(field)) {
            System.err.println(field + "无效，请输入合法字段：" + fields);
            return Result.error(field + "无效，请输入合法字段：" + fields);
        }

        badgeMapper.updateBadgeState(studentId, field);
        return Result.success("更新成功，徽章状态值已经更改为1");
    }


    @Override
    public Result getAllBadgeState() {
        //从ThreadLocal获取令牌
        String authorization = AuthContextHolder.getAuthorization();
        if (authorization == null || authorization.isEmpty()) {
           return authorizationErr();
        }

        String studentId = getStudentId(authorization);

        if (studentId == null || studentId.isEmpty()) {
            return studentIdErr();
        }
        return Result.success(badgeMapper.getAllBadgeState(studentId));
    }

    private Result studentIdErr(){
        System.err.println("token错误");
        return Result.error("token错误");
    }
    private Result authorizationErr() {
        System.err.println("Authorization头不存在");
        return Result.error("Authorization头不存在");
    }

    //从令牌中解析学号
    private String getStudentId(String authorization) {
        //提取Bearer令牌
        String token = "";
        if (authorization.startsWith("Bearer ")) {
            token = authorization.substring("Bearer ".length()).trim();
        } else {
            System.err.println("Authorization格式非Bearer token");
            return null;
        }

        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(SIGN_KEY)//使用密钥验证
                    .parseClaimsJws(token)//解析
                    .getBody();

            return (String) claims.get("StudentId");
        } catch (SignatureException e) {
            //令牌的签名无效
            System.err.println("JWT签名验证失败:" + e.getMessage());
        } catch (Exception e) {
            //令牌过期、格式错误等
            System.err.println("JWT解析失败:" + e.getMessage());
        }
        return null;
    }

}