package com.kaushal.blogapplication.controller;

import com.kaushal.blogapplication.DTO.CustomResponse;
import com.kaushal.blogapplication.DTO.UserDTO;
import com.kaushal.blogapplication.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/create")
    public ResponseEntity<UserDTO> createUser(@Valid @RequestBody UserDTO userDTO) {
        UserDTO user = userService.createUser(userDTO);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @PutMapping("/update/{userId}")
    public ResponseEntity<UserDTO> updateUser(@Valid @RequestBody UserDTO userDTO, @PathVariable Long userId) {
        UserDTO updatedUser = userService.updateUser(userDTO, userId);
        return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }

    @GetMapping("/getAllUsers")
    public ResponseEntity<List<UserDTO>> getAllUsers(){
         List<UserDTO> userList = userService.getAllUser();
         if (userList.isEmpty())
             return new ResponseEntity<>(userList, HttpStatus.NOT_FOUND);
         return ResponseEntity.ok(userList);
    }

    @GetMapping("/getById/{userId}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long userId) {
        UserDTO userDTO = userService.getUserById(userId);
        return ResponseEntity.ok(userDTO);
    }

    @DeleteMapping("/deleteUser/{userId}")
    public ResponseEntity<CustomResponse> deleteUser(@PathVariable Long userId) {
        userService.deleteUser(userId);
        return new ResponseEntity<CustomResponse>(new CustomResponse(HttpStatus.NOT_FOUND,"User Deleted successfully.", true), HttpStatus.OK);
    }

}
