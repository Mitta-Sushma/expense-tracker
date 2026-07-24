package com.expensetracker.expense_tracker.service;

import com.expensetracker.expense_tracker.dto.LoginRequestDto;
import com.expensetracker.expense_tracker.dto.LoginResponseDto;
import com.expensetracker.expense_tracker.dto.UserRequestDto;
import com.expensetracker.expense_tracker.dto.UserResponseDto;
import com.expensetracker.expense_tracker.entity.User;
import com.expensetracker.expense_tracker.exception.GlobalExceptionHandler;
import com.expensetracker.expense_tracker.repository.UserRepository;
import com.expensetracker.expense_tracker.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RequiredArgsConstructor
@Service
public class UserService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final GlobalExceptionHandler globalExceptionHandler;

    private final static Logger logger=LoggerFactory.getLogger(UserService.class);

    public UserResponseDto adduser(UserRequestDto user) {
        User saves=modelMapper.map(user, User.class);
        saves.setPassword(passwordEncoder.encode(saves.getPassword()));
        saves.setRole("USER");
        User saved=userRepository.save(saves);
        logger.info("The user registered successfully");
        return modelMapper.map(saved,UserResponseDto.class);
    }

    public UserResponseDto getuser(Long id) {
        User gett=userRepository.findById(id).orElseThrow();
        logger.info("The user {} fetched successfully with id",id);
        return modelMapper.map(gett,UserResponseDto.class);
    }

    public UserResponseDto updateuser(Long id,UserRequestDto user) {
        User existing_user=userRepository.findById(id).orElseThrow();
        existing_user.setUsername(user.getUsername());
        existing_user.setEmail(user.getEmail());
        existing_user.setPassword(passwordEncoder.encode(user.getPassword()));
        User updated=userRepository.save(existing_user);
        logger.info("The user {} updated successfully",updated.getUsername());
        return modelMapper.map(updated,UserResponseDto.class);
    }

    public void deleteuser(Long id) {
        User user=userRepository.findById(id).orElseThrow();
        userRepository.delete(user);
        logger.info("The user {} deleted successfully",id);
    }

    public LoginResponseDto login(LoginRequestDto loginRequest) {
        logger.info("Login attempt by user {}", loginRequest.getUsername());
        Authentication authentication= authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()));
        String token=jwtUtil.generateToken(loginRequest.getUsername());
        logger.info("User {} logged in successfully", loginRequest.getUsername());
        return new LoginResponseDto(token);
    }
}
