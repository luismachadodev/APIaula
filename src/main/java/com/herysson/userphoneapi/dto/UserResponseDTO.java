package com.herysson.userphoneapi.dto;

import java.util.List;

public record UserResponseDTO(
        Long id,
        String name,
        String email,
        List<PhoneResponseDTO> phones
) {}
