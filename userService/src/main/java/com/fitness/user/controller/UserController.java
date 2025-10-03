package com.fitness.user.controller;


import com.fitness.user.dto.RegisterRequest;
import com.fitness.user.dto.UserResponse;
import com.fitness.user.serivces.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@AllArgsConstructor
public class UserController {

    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity <UserResponse> register(@Valid  @RequestBody RegisterRequest request){
        return ResponseEntity.ok( userService.register( request)) ;
    }

    @GetMapping("/{userId}")
    public ResponseEntity <UserResponse > getUserProfile ( @PathVariable String userId) {
        return ResponseEntity.ok(userService.getUserProfile(userId));
    }

    @GetMapping("/{userId}/validate")
    public ResponseEntity <Boolean > validateUser ( @PathVariable String userId ) {
        return ResponseEntity.ok(userService.existById(userId));
    }



}
