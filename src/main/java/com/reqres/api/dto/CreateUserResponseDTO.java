package com.reqres.api.dto;

import lombok.*;

/**
 * DTO for the response body of POST /api/users.
 *
 * Lombok handles template code.
 * Jackson ignores any unexpected fields in the response.
 */

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder

public class CreateUserResponseDTO {

    private String name;
    private String job;
    private String id;
    private String createdAt;
}
