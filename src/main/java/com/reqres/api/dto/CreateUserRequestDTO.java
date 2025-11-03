package com.reqres.api.dto;

import lombok.*;

/**
 * DTO for the request body of POST /api/users.
 *
 * Lombok generates constructors, getters, setters, and builder.
 * Jackson ignores unknown JSON fields during deserialization.
 */

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder

public class CreateUserRequestDTO {
    private String name;
    private String job;
}
