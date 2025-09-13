package com.usertask.user_task_bff.controller;


import com.usertask.user_task_bff.dto.CreateUserDto;
import com.usertask.user_task_bff.dto.CreateUserResponseDto;
import com.usertask.user_task_bff.dto.UserDto;
import com.usertask.user_task_bff.service.UserService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@Slf4j
@RestController
@RequestMapping("/v1/users")
public class UserController {
    private UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UserDto> getUserbyId(@PathVariable("id") String id){
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PostMapping
    public ResponseEntity<CreateUserResponseDto> createUser(@RequestBody CreateUserDto createUserDto){
        CreateUserResponseDto createUserResponseDto = userService.createUser(createUserDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createUserResponseDto);
    }

}
