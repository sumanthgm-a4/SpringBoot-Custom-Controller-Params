package com.sum.custom_controller_params.configuration;

import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

import com.sum.custom_controller_params.annotation.UserParam;
import com.sum.custom_controller_params.model.User;

@Component
public class UserArgumentResolver implements HandlerMethodArgumentResolver {

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.getParameterType().equals(User.class) || 
            parameter.hasParameterAnnotation(UserParam.class);
    }

    @Override
    public Object resolveArgument(
            MethodParameter parameter,
            ModelAndViewContainer mavContainer,
            NativeWebRequest webRequest,
            WebDataBinderFactory binderFactory) {

        String username = webRequest.getHeader("X-USER");
        String role = webRequest.getHeader("X-ROLE");

        User user = new User();
        user.setUsername(username);
        user.setRole(role);

        return user;
    }

}
