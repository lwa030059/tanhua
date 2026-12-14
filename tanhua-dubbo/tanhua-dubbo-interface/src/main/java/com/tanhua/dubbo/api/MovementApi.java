package com.tanhua.dubbo.api;

import com.tanhua.model.mongo.Movement;
import com.tanhua.model.vo.PageResult;

public interface MovementApi {

    //发布动态
    void publish(Movement movement);

}
