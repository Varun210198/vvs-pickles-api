package com.vvspickles.vvspickles.FeignClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;

@FeignClient(name = "userservice")
public interface UserServiceClient {
    @PostMapping("/users/validate")
    Boolean validate(@RequestHeader("Authorization") String token);
}
