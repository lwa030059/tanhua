package com.tanhua.dubbo.api;

import com.tanhua.model.mongo.RecommendUser;
import com.tanhua.model.vo.PageResult;

import java.util.List;

public interface RecommendUserApi {
    //查询今日佳人数据
    RecommendUser queryWithMaxScore(Long toUserId);

    //分页查询 - 查询推荐用户列表
    PageResult queryRecommendUserList(Integer page, Integer pagesize, Long toUserId);

    /**
     * 查询用户之间的推荐信息
     */
    RecommendUser queryByUserId(Long userId, Long toUserId);
}