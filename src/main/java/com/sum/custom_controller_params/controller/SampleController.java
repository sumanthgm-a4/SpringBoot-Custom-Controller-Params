package com.sum.custom_controller_params.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sum.custom_controller_params.annotation.UserParam;
import com.sum.custom_controller_params.model.User;

@RestController
public class SampleController {

    // 1. Using HandlerMethodArgumentResolver
    @GetMapping("/profile1")
    public User profile1(User user) {
        return user;
    }

    // 2. Use a custom annotation plus a resolver
    @GetMapping("/profile2")
    public User profile2(@UserParam User user) {
        return user;
    }

    // 3. Extend OncePerRequestFilter
    // TODO: Controller method

    // 4. Implement HandlerInterceptor
    // TODO: Controller method
}
