package com.usertask.user_task_bff.service;


import com.usertask.user_task_bff.config.WebClientConfig;
import com.usertask.user_task_bff.dto.CreateUserDto;
import com.usertask.user_task_bff.dto.CreateUserResponseDto;
import com.usertask.user_task_bff.dto.UserDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class UserService {
    private WebClient webClient;
    public UserService(WebClient webClient) {
        this.webClient = webClient;
    }
    public UserDto getUserById(String id){
        return webClient.get()
                .uri("/user/{id}", id)
                .retrieve()
                .bodyToMono(UserDto.class)
                .block();
    }

    public CreateUserResponseDto createUser(CreateUserDto createUserDto){
        return webClient.post()
                .uri("/user")
                .bodyValue(createUserDto)
                .retrieve()
                .bodyToMono(CreateUserResponseDto.class)
                .block();

    }
}
