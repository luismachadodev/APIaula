package com.herysson.userphoneapi.dto;

import java.util.List;

public record CreateUserRequestDTO(
        String name,
        String email,
        List<CreatePhoneRequestDTO> phones
) {}
