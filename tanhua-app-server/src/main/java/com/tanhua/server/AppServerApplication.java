package com.tanhua.server;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.data.mongo.MongoDataAutoConfiguration;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;

//启动类

/**
 * 实体类模块中引入了MongoDB的依赖，
 * 根据自动装配的原理 `tanhua-dubbo-db`和`tanhua-app-server`中会自动查找默认MongoDB的地址（localhost:27017）,
 * 而本地有没有开启Mongo所以连接失败。
 */
@SpringBootApplication(exclude = {
        MongoAutoConfiguration.class,
        MongoDataAutoConfiguration.class
})@MapperScan("com.tanhua.dubbo.mappers")public class AppServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(AppServerApplication.class,args);
    }
}
