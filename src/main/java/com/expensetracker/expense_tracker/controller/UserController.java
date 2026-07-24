package com.expensetracker.expense_tracker.controller;


import com.expensetracker.expense_tracker.dto.LoginRequestDto;
import com.expensetracker.expense_tracker.dto.LoginResponseDto;
import com.expensetracker.expense_tracker.dto.UserRequestDto;
import com.expensetracker.expense_tracker.dto.UserResponseDto;
import com.expensetracker.expense_tracker.entity.User;
import com.expensetracker.expense_tracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> adduser(@RequestBody UserRequestDto user){
        UserResponseDto addusers=userService.adduser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(addusers);
    }

    @PostMapping ("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequest){
        LoginResponseDto response=userService.login(loginRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping ("/user")
    public ResponseEntity<UserResponseDto> getuser(@RequestParam Long id){
        UserResponseDto getusers=userService.getuser(id);
        return ResponseEntity.status(HttpStatus.OK).body(getusers);
    }

    @PutMapping ("/user/{id}")
    public ResponseEntity<UserResponseDto> updateuser(@PathVariable Long id,@RequestBody UserRequestDto user){
        UserResponseDto update=userService.updateuser(id,user);
        return ResponseEntity.status(HttpStatus.OK).body(update);
    }

    @DeleteMapping ("/user/{id}")
    public ResponseEntity<?> deleteuser(@PathVariable Long id){
        userService.deleteuser(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT ).build();
    }

}
