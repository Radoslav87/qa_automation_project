package com.reqres.api.factory;

import com.reqres.api.dto.CreateUserRequestDTO;

/**
 * Factory class for building request DTOs.
 * Keeps object creation logic in one place for cleaner tests.
 */

public class CreateUserFactory {
    public CreateUserRequestDTO createUserRequest(String name, String job) {
        return CreateUserRequestDTO.builder()
                .name(name)
                .job(job)
                .build();
    }
}
