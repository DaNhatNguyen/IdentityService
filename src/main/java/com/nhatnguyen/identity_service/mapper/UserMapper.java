package com.nhatnguyen.identity_service.mapper;

import com.nhatnguyen.identity_service.dto.request.UserCreationRequest;
import com.nhatnguyen.identity_service.dto.request.UserUpdationRequest;
import com.nhatnguyen.identity_service.dto.response.UserResponse;
import com.nhatnguyen.identity_service.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring") // báo ms biết gen để sử dụng trong spring theo DI
@Component // đánh dấu class là bean
public interface UserMapper {
    User toUser(UserCreationRequest request);

    // map user về userResponse
    // @Mapping(source = "firstName", target = "lastName") // dùng khi map cac object khác field
    UserResponse toUserResponse(User user);

    void updateUser(@MappingTarget User user, UserUpdationRequest request);
}
