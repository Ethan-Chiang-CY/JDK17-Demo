package com.example.demo.service;

import com.example.demo.dto.UserDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    //private final UserRepository userRepository;

    public UserDto getUser(Long id) {
        log.info("Fetching user #{}", id);
        return new UserDto(id, "John");
    }
}
