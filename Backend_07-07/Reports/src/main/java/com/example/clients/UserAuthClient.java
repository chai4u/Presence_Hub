package com.example.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.dto.UserDataDto;


@FeignClient(name = "EMPALMS-1")
public interface UserAuthClient {

    
    @GetMapping("/api/v1/auth/user/{id}") 
    UserDataDto getUserById(@PathVariable("id") Long id); 
}