package com.tanhua.dubbo.api;

import com.tanhua.model.domain.User;

import java.util.List;

public interface UserApi {

    //根据手机号码查询用户
    User findByMobile(String mobile);

    //保存用户，返回用户id
    Long save(User user);

    //查询所有用户信息
    List<User> findAll();

    //通过用户ID更新
    void update(User user);

    //根据id查询
    User findById(Long userId);

    //根据环信id查询用户信息
    User findByHuanxin(String huanxinId);

}
