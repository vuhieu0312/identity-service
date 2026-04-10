package com.example.identity_service.controller;

import com.example.identity_service.dto.request.UserRequestDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @PostMapping(value = "/")
    public String addUser(@Valid @RequestBody UserRequestDTO userDTO) {
        return "User added successfully!";
    }

    @PutMapping("/{userId}")
    public String updateUser(@PathVariable int userId ,@Valid @RequestBody UserRequestDTO userDTO) {
        System.out.println("Request update userId ="+userId);
        return "User updated successfully!";
    }

    @PatchMapping("/{userId}")
    public String changeStatus(@PathVariable int userId,@Min(1) @RequestParam int status){
        System.out.println("Request change status userId ="+userId+" status = "+status);
        return "User status changed";
    }

    @DeleteMapping("/{userId}")
    public String deleteUser(@Min(1) @PathVariable int userId){
        System.out.println("Deleted userId ="+userId);
        return "User deleted successfully!";
    }

    @GetMapping("/{userId}")
    public UserRequestDTO getUser(@PathVariable int userId) {
        System.out.println("Request get userId ="+userId);
        return new UserRequestDTO("first","last","phone","mail");
    }

    @GetMapping("/list")
    public List<UserRequestDTO> getAllUsers(
            @RequestParam(required = false) String email, //bat buoi phai nhap email
            @RequestParam(defaultValue = "0") int pageNo,
            @RequestParam(defaultValue = "10") int pageSize) {
        System.out.println("Request get all user");
        return List.of(
                new UserRequestDTO("mail1","first1","phone1","mail1"),
                new UserRequestDTO("mail2","2","phone2","mail2"),
                new UserRequestDTO("mail3","last3","phone3","mail3")
        );
    }
}
