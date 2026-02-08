package com.example.demo.data;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.stereotype.Component;

@EnableConfigurationProperties(AppProperties.class)
@ConfigurationProperties(prefix = "app")
@Getter
@Setter
@Component
public class AppProperties {
    private String name;
    private int timeout;
    private String someStringVal;
    private boolean someBooleanValue;
}
