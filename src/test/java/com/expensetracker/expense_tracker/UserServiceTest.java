package com.expensetracker.expense_tracker;


import com.expensetracker.expense_tracker.dto.LoginRequestDto;
import com.expensetracker.expense_tracker.dto.LoginResponseDto;
import com.expensetracker.expense_tracker.dto.UserRequestDto;
import com.expensetracker.expense_tracker.dto.UserResponseDto;
import com.expensetracker.expense_tracker.entity.User;
import com.expensetracker.expense_tracker.repository.UserRepository;
import com.expensetracker.expense_tracker.security.JwtUtil;
import com.expensetracker.expense_tracker.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepo;
    @InjectMocks
    private UserService userService;
    @Mock
    private ModelMapper modelMapper;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private AuthenticationManager authenticationManager;
    @Mock
    private JwtUtil jwtUtil;

    @Test
    void shouldGetUser(){
        Long id=1L;
        User user=new User();
        user.setId(id);

        UserResponseDto responseDto =new UserResponseDto();

        when(userRepo.findById(id)).thenReturn(Optional.of(user));
        when(modelMapper.map(user, UserResponseDto.class)).thenReturn(responseDto);

        responseDto.setId(id);

        UserResponseDto result=userService.getuser(id);

        verify(userRepo).findById(id);
        assertEquals(1L,result.getId());
    }

    @Test
    void shouldDeleteUser(){
        Long id=1L;
        User user=new User();
        user.setId(id);

        when(userRepo.findById(id)).thenReturn(Optional.of(user));
        userService.deleteuser(id);

        verify(userRepo).findById(id);
        verify(userRepo).delete(user);
    }

    @Test
    void shouldUpdateUser(){
        Long id=1L;
        UserRequestDto requestDto = new UserRequestDto();
        requestDto.setUsername("Sushma");
        requestDto.setEmail("sushma01@gmail.com");
        requestDto.setPassword("Sushma123");

        User user=new User();
        user.setId(id);

        when(userRepo.findById(id)).thenReturn(Optional.of(user));
        when(userRepo.save(user)).thenReturn(user);

        UserResponseDto userResponseDto =new UserResponseDto();
        when(modelMapper.map(user,UserResponseDto.class)).thenReturn(userResponseDto);

        userResponseDto.setId(id);
        UserResponseDto result=userService.updateuser(id,requestDto);

        verify(userRepo).findById(id);
        verify(userRepo).save(user);

        assertEquals(1L,result.getId());
        assertEquals("Sushma",user.getUsername());
    }

    @Test
    void shouldAddUser(){
        UserRequestDto requestDto =new UserRequestDto();
        requestDto.setUsername("Sushma");
        requestDto.setEmail("sushma01@gmail.com");
        requestDto.setPassword("Sushma123");

        User user=new User();

        when(modelMapper.map(requestDto,User.class)).thenReturn(user);

        user.setUsername("Sushma");
        user.setEmail("sushma01@gmail.com");
        user.setPassword("Sushma123");

        when(passwordEncoder.encode("Sushma123")).thenReturn("EncodedPassword");

        user.setId(1L);
        when(userRepo.save(user)).thenReturn(user);

        UserResponseDto responseDto = new UserResponseDto();
        when(modelMapper.map(user, UserResponseDto.class )).thenReturn(responseDto);

        responseDto.setId(1L);
        UserResponseDto result=userService.adduser(requestDto);

        verify(userRepo).save(user);
        verify(passwordEncoder).encode("Sushma123");

        assertEquals(1L,result.getId());
        assertEquals("USER",user.getRole());
    }

    @Test
    void shouldLogin(){
        LoginRequestDto loginRequestDto = new LoginRequestDto();
        loginRequestDto.setUsername("Sushma");
        loginRequestDto.setPassword("Sushma123");

        Authentication authentication =mock(Authentication.class);

        when(authenticationManager.authenticate(any())).thenReturn(authentication);
        when(jwtUtil.generateToken("Sushma")).thenReturn("My_Token");

        LoginResponseDto loginResponseDto = userService.login(loginRequestDto);

        verify(authenticationManager).authenticate(any());
        verify(jwtUtil).generateToken("Sushma");

        assertEquals("My_Token",loginResponseDto.getToken());
    }




}
