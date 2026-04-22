package com.herysson.userphoneapi.mapper;

import com.herysson.userphoneapi.dto.CreatePhoneRequestDTO;
import com.herysson.userphoneapi.dto.PhoneResponseDTO;
import com.herysson.userphoneapi.dto.UpdatePhoneRequestDTO;
import com.herysson.userphoneapi.model.Phone;

public class PhoneMapper {

    public static PhoneResponseDTO toDTO(Phone phone) {
        return new PhoneResponseDTO(
                phone.getId(),
                phone.getNumber(),
                phone.getType()
        );
    }

    public static Phone toEntity(CreatePhoneRequestDTO dto) {
        Phone phone = new Phone();
        phone.setNumber(dto.number());
        phone.setType(dto.type());
        return phone;
    }

    public static void update(Phone phone, UpdatePhoneRequestDTO dto) {
        phone.setNumber(dto.number());
        phone.setType(dto.type());
    }
}