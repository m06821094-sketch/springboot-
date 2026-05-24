package org.example.shiyan_springboot;

import org.example.shiyan_springboot.controller.StudentController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ShiyanSpringbootApplicationTests {

    // 注入我们之前写好的 Controller
    @Autowired
    private StudentController studentController;

    @Test
    void testGetStudent() {
        // 调用 Controller 的方法获取学生信息
        System.out.println("正在测试获取学生信息...");
        System.out.println(studentController.getStudent());
    }
}
