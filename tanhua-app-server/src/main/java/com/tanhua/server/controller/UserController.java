package com.tanhua.server.controller;

import com.tanhua.model.domain.UserInfo;
import com.tanhua.model.vo.UserInfoVo;
import com.tanhua.server.interceptor.UserHolder;
import com.tanhua.server.service.UserInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserInfoService userInfoService;

    /**
     * 保存用户信息
     *   UserInfo
     *   请求头中携带token
     */
    @PostMapping("/loginReginfo")
    public ResponseEntity loginReginfo(@RequestBody UserInfo userInfo,
                                       @RequestHeader("Authorization") String token) {
//        //1、判断token是否合法
//        boolean verifyToken = JwtUtils.verifyToken(token);
//        if(!verifyToken) {
//            return ResponseEntity.status(401).body(null);
//        }
        //2、向userinfo中设置用户id
//        Claims claims = JwtUtils.getClaims(token);
//        Integer id = (Integer) claims.get("id");
//        userInfo.setId(Long.valueOf(id));
        userInfo.setId(UserHolder.getUserId()); //通过ThreadLocal获取用户ID
        //3、调用service
        userInfoService.save(userInfo);
        return ResponseEntity.ok(null);
    }

    /**
     *上传用户头像
     */
    @PostMapping("/loginReginfo/head")
    public ResponseEntity head(MultipartFile headPhoto, @RequestHeader("Authorization") String token) throws IOException {
//        //1、判断token是否合法
//        boolean verifyToken = JwtUtils.verifyToken(token);
//        if(!verifyToken) {
//            return ResponseEntity.status(401).body(null);
//        }
        //2、向userinfo中设置用户id
//        Claims claims = JwtUtils.getClaims(token);
//        Integer id = (Integer) claims.get("id");
        //3、调用service
        userInfoService.updateHead(headPhoto,UserHolder.getUserId()); //通过ThreadLocal获取用户ID
        return ResponseEntity.ok(null);
    }

    /**
     * 查询用户基础信息
     *
     * @param userID
     * @param token
     * @return
     */
    public ResponseEntity userInfo(Long userID, @RequestHeader("Authorization") String token) {
//        //1. 校验token
//        boolean verifyToken = JwtUtils.verifyToken(token);
//        if(!verifyToken) {
//            return ResponseEntity.status(401).body(null);
//        }
//        //2. 获取token中的用户信息
//        Claims claims = JwtUtils.getClaims(token);
//        String id = claims.get("id").toString();

        if (userID == null) {
//            userID = Long.valueOf(id);
            userID = UserHolder.getUserId(); //通过ThreadLocal获取用户ID
        }

        UserInfoVo userInfo = userInfoService.findById(userID);

        return ResponseEntity.ok(userInfo);
    }

    /**
     * 更新用户资料
     */
    @PutMapping
    public ResponseEntity updateUserInfo(@RequestBody UserInfo userInfo,@RequestHeader("Authorization") String token) {
//        //1、判断token是否合法
//        boolean verifyToken = JwtUtils.verifyToken(token);
//        if(!verifyToken) {
//            return ResponseEntity.status(401).body(null);
//        }
//        //2、获取id
////        Claims claims = JwtUtils.getClaims(token);
////        Integer id = (Integer) claims.get("id");

        //设置id
//        userInfo.setId(Long.valueOf(id));
        userInfo.setId(UserHolder.getUserId()); //通过ThreadLocal获取用户ID
        userInfoService.update(userInfo);
        return ResponseEntity.ok(null);
    }
}