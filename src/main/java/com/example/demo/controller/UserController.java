package com.example.demo.controller;

import com.example.demo.component.PaymentProcessor;
import com.example.demo.data.AppProperties;
import com.example.demo.dto.UserDto;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    // this is because lombok:RequiredArgsConstructor, with final keyword
    // spring know need to inject UserService
    private final UserService userService;
    private final AppProperties appProperties;

    // this must explicitly @Autowired
    @Autowired
    PaymentProcessor paymentProcessor;

    @GetMapping("/{id}")
    public UserDto getUser(@PathVariable Long id) {
        UserDto userDto = new UserDto();
        log.debug("appProperties name:{}",appProperties.getName());
        log.debug("appProperties bool:{}",appProperties.isSomeBooleanValue());
        log.debug("appProperties string:{}",appProperties.getSomeStringVal());
        paymentProcessor.process();
        return userService.getUser(id);
    }
}
