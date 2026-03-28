package org.example.j2eeemaven.pojo;

import lombok.Data;
import java.util.Date;

// @Data 自动帮你生成 get/set/toString，不用自己写！
@Data
public class User {
    // 下面这些字段要和你数据库里的 user 表完全对应
    private Long id;
    private String username;
    private String password;
    private Integer age;
    private String email;
    // 数据库里是 create_time，这里用驼峰 createTime（MyBatis 会自动转）
    private Date createTime;
}