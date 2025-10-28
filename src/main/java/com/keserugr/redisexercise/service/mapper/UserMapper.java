package com.keserugr.redisexercise.service.mapper;

import com.keserugr.redisexercise.domain.User;
import com.keserugr.redisexercise.service.dto.UserDTO;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.springframework.stereotype.Component;

@Component
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    public UserDTO toDTO(User user);

    public User toEntity(UserDTO userDTO);
}
