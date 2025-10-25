package com.nhatnguyen.identity_service.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.Set;

@Data
@NoArgsConstructor // sinh ra constructor no tham so
@AllArgsConstructor // full tham so
@Builder // tạo object và get, set nhanh hon
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponse {
    private String id;
    private  String username;
    private  String firstName;
    private  String lastName;
    private LocalDate dob;
    Set<String> roles;
}
