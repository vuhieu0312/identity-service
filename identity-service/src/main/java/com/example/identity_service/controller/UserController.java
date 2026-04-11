package com.example.identity_service.controller;

import com.example.identity_service.dto.request.UserRequestDTO;
import com.example.identity_service.dto.response.ResponseData;
import com.example.identity_service.dto.response.ResponseError;
import com.example.identity_service.dto.response.ResponseSuccess;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@Validated
public class UserController {

    @Operation(summary = "tao moi 1 user", description = "tao moi 1 user")
    @PostMapping(value = "/")
    public ResponseData<Integer> addUser(@Valid @RequestBody UserRequestDTO userDTO) {
        System.out.println("Request add user "+userDTO.getFirstName());
        //return new ResponseError(HttpStatus.BAD_REQUEST.value(), "Can not create user");
        return new ResponseData<>(HttpStatus.CREATED.value(), "User added successfully!", 1);
    }

    @PutMapping("/{userId}")
    public ResponseSuccess updateUser(@PathVariable @Min(1) int userId ,@Valid @RequestBody UserRequestDTO userDTO) {
        System.out.println("Request update userId ="+userId);
        return new ResponseSuccess(HttpStatus.OK, "User updated successfully!");
    }

    @PatchMapping("/{userId}")
    public ResponseSuccess changeStatus(@PathVariable int userId,@RequestParam boolean status){
        System.out.println("Request change status userId ="+userId+" status = "+status);
        return new ResponseSuccess(HttpStatus.ACCEPTED, "User status changed successfully!");
    }

    @DeleteMapping("/{userId}")
    public ResponseData<Integer> deleteUser(@Min(value = 1, message = "userId must be greater than 1") @PathVariable int userId){
        System.out.println("Deleted userId ="+userId);
        return new ResponseData<>(HttpStatus.NO_CONTENT.value(), "UserID = " + userId+ " deleted successfully!");
    }

    @GetMapping("/{userId}")
    public ResponseSuccess getUser(@PathVariable @Min(value = 1, message = "userId must be greater than 1") int userId) {
        System.out.println("Request get userId ="+userId);
        return new ResponseSuccess(HttpStatus.OK, "User retrieved successfully!", new UserRequestDTO("mail1","first1","phone1","mail1"));
    }

    @GetMapping("/list")
    @ResponseStatus(HttpStatus.OK)
    public ResponseSuccess getAllUsers(
            @RequestParam(required = false) String email, //bat buoi phai nhap email
            @RequestParam(defaultValue = "0") int pageNo,
            @RequestParam(defaultValue = "10") int pageSize) {
        System.out.println("Request get all user");
        return new ResponseSuccess(HttpStatus.OK, "user", List.of(
                new UserRequestDTO("mail1","first1","phone1","mail1"),
                new UserRequestDTO("mail2","2","phone2","mail2"),
                new UserRequestDTO("mail3","last3","phone3","mail3"))
        );
    }
}
