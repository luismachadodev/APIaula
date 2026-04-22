package com.herysson.userphoneapi.mapper;

import com.herysson.userphoneapi.dto.CreateUserRequestDTO;
import com.herysson.userphoneapi.dto.PhoneResponseDTO;
import com.herysson.userphoneapi.dto.UserResponseDTO;
import com.herysson.userphoneapi.model.User;

import java.util.ArrayList;
import java.util.List;

public class UserMapper {

    public static UserResponseDTO toDTO(User user) {

        List<PhoneResponseDTO> phones = new ArrayList<>();

        if (user.getPhones() != null) {
            for (var phone : user.getPhones()) {
                phones.add(PhoneMapper.toDTO(phone));
            }
        }

        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                phones
        );
    }

    public static User toEntity(CreateUserRequestDTO dto) {
        User user = new User();
        user.setName(dto.name());
        user.setEmail(dto.email());
        return user;
    }
}