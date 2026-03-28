//package org.example.j2eeemaven.mapper;
//
//import org.example.j2eeemaven.J2eeeMavenApplication;
//import org.example.j2eeemaven.pojo.User;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.test.context.junit4.SpringRunner;
//
//import java.util.List;
//
//@SpringBootTest(classes = J2eeeMavenApplication.class)
//@RunWith(SpringRunner.class)
//public class UserMapperTest {
//
//    @Autowired
//    private UserMapper userMapper;
//
//    @Test
//    public void testSelectAllUser() {
//        List<User> userList = userMapper.selectAllUser();
//        userList.forEach(System.out::println);
//    }
//}