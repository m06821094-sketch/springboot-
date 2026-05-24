package org.example.shiyan_springboot.model; // 注意包名要和你实际的一致

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "student")
public class Student {
    private String stdId;
    private String stdName;
    private String[] hobby;

    // 必须提供 Getter 和 Setter 方法，否则 Spring Boot 无法把配置文件的值注入进来
    public String getStdId() { return stdId; }
    public void setStdId(String stdId) { this.stdId = stdId; }
    public String getStdName() { return stdName; }
    public void setStdName(String stdName) { this.stdName = stdName; }
    public String[] getHobby() { return hobby; }
    public void setHobby(String[] hobby) { this.hobby = hobby; }

    @Override
    public String toString() {
        return "Student{" +
                "stdId='" + stdId + '\'' +
                ", stdName='" + stdName + '\'' +
                ", hobby=" + String.join(",", hobby) +
                '}';
    }
}