package com.herysson.userphoneapi.service;

import com.herysson.userphoneapi.dto.CreateUserRequestDTO;
import com.herysson.userphoneapi.dto.UpdatePhoneRequestDTO;
import com.herysson.userphoneapi.dto.UserResponseDTO;
import com.herysson.userphoneapi.mapper.PhoneMapper;
import com.herysson.userphoneapi.mapper.UserMapper;
import com.herysson.userphoneapi.model.Phone;
import com.herysson.userphoneapi.model.User;
import com.herysson.userphoneapi.repository.PhoneRepository;
import com.herysson.userphoneapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PhoneRepository phoneRepository;

    public UserService(UserRepository userRepository, PhoneRepository phoneRepository) {
        this.userRepository = userRepository;
        this.phoneRepository = phoneRepository;
    }

    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toDTO)
                .toList();
    }

    public Optional<UserResponseDTO> getUserById(Long id) {
        return userRepository.findById(id)
                .map(UserMapper::toDTO);
    }

    public UserResponseDTO createUser(CreateUserRequestDTO dto) {
        User user = UserMapper.toEntity(dto);
        user.setPhones(new ArrayList<>());

        if (dto.phones() != null) {
            for (var phoneDTO : dto.phones()) {
                Phone phone = PhoneMapper.toEntity(phoneDTO);
                phone.setUser(user);
                user.getPhones().add(phone);
            }
        }

        return UserMapper.toDTO(userRepository.save(user));
    }

    public boolean deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            return false;
        }
        userRepository.deleteById(id);
        return true;
    }

    public Optional<UserResponseDTO> updatePhone(Long userId, Long phoneId, UpdatePhoneRequestDTO dto) {

        Optional<Phone> phoneOpt = phoneRepository.findById(phoneId);

        if (phoneOpt.isEmpty()) return Optional.empty();

        Phone phone = phoneOpt.get();

        // valida se pertence ao usuário
        if (!phone.getUser().getId().equals(userId)) {
            return Optional.empty();
        }

        PhoneMapper.update(phone, dto);
        phoneRepository.save(phone);

        return userRepository.findById(userId)
                .map(UserMapper::toDTO);
    }
}