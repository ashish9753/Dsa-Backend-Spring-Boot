package com.ashishdev.userservice.service;


import com.ashishdev.userservice.dto.UserRequestDTO;
import com.ashishdev.userservice.dto.UserResponseDTO;
import com.ashishdev.userservice.entity.UserEntiry;
import com.ashishdev.userservice.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public ResponseEntity<UserResponseDTO> registerUser(UserRequestDTO userRequestDTO){
        UserEntiry user = new UserEntiry();

        user.setId(userRequestDTO.getId());
        user.setEmail(userRequestDTO.getEmail());
        user.setName(userRequestDTO.getName());
        user.setPassword(passwordEncoder.encode(userRequestDTO.getPassword()));
        user.setRole(userRequestDTO.getRole());
        user.setProfileImage(userRequestDTO.getProfileImage());

        userRepository.save(user);

        UserResponseDTO response = new UserResponseDTO();

        response.setProfileImage(user.getProfileImage());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setId(user.getId());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);

    }

    public ResponseEntity<List<UserResponseDTO>> getAllUsers(){

        List<UserEntiry> users = userRepository.findAll();

        List<UserResponseDTO> response = new ArrayList<>();

        for(UserEntiry u: users){
            UserResponseDTO dto = new UserResponseDTO();

            dto.setEmail(u.getEmail());
            dto.setId(u.getId());
            dto.setName(u.getName());
            dto.setProfileImage(u.getProfileImage());

            response.add(dto);
        }

        return ResponseEntity.status(HttpStatus.OK)
                .body(response);
    }

    public ResponseEntity<UserResponseDTO> getUser(Long id){
        Optional<UserEntiry> user = userRepository.findById(id);

        if(user.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .build();
        }

        UserResponseDTO response = new UserResponseDTO();

        response.setId(user.get().getId());
        response.setEmail(user.get().getEmail());
        response.setName(user.get().getName());
        response.setProfileImage(user.get().getProfileImage());

        return ResponseEntity.status(HttpStatus.OK)
                .body(response);
    }

    public ResponseEntity<UserResponseDTO> updateUser(UserRequestDTO userRequestDTO, Long id){
        Optional<UserEntiry> user = userRepository.findById(id);

        if(user.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .build();
        }

        UserEntiry existingUser = user.get();

        existingUser.setName(userRequestDTO.getName());
        existingUser.setEmail(userRequestDTO.getEmail());
        existingUser.setProfileImage(userRequestDTO.getProfileImage());
        existingUser.setRole(userRequestDTO.getRole());
        existingUser.setPassword(passwordEncoder.encode(userRequestDTO.getPassword()));


        userRepository.save(user.get());

        UserResponseDTO response = new UserResponseDTO();
        response.setId(existingUser.getId());
        response.setName(existingUser.getName());
        response.setEmail(existingUser.getEmail());
        response.setProfileImage(existingUser.getProfileImage());

        return ResponseEntity.status(HttpStatus.OK)
                .body(response);
    }

    public ResponseEntity<String> deleteUser(Long id){
        Optional<UserEntiry> user = userRepository.findById(id);

        if(user.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Sorry User not Found!!");
        }

        UserEntiry existUser = user.get();

        userRepository.delete(existUser);

        return ResponseEntity.status(HttpStatus.OK).body("User Deleted " + id);



    }

    public ResponseEntity<String> login(UserRequestDTO userRequestDTO){

        if (userRequestDTO.getEmail() == null ||
                userRequestDTO.getEmail().isBlank() ||
                userRequestDTO.getPassword() == null ||
                userRequestDTO.getPassword().isBlank()) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Email and password should not be blank");
        }


        Optional<UserEntiry> existUser = userRepository.findByEmail(userRequestDTO.getEmail());

        if(existUser.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email Not Found");
        }

        if(!passwordEncoder.matches(userRequestDTO.getPassword(), existUser.get().getPassword())){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Email Password Wrong");
        }

        return ResponseEntity.status(HttpStatus.OK).body("Token: <------>");
    }
}
