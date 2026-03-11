package org.sangam.quora.controller;


import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.sangam.quora.dto.ApiResponse;
import org.sangam.quora.dto.AuthRequest;
import org.sangam.quora.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user/auth")
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(new ApiResponse("Users fetched Successfully", "success", userService.findAll(), null));
    }

    @PostMapping
    public ResponseEntity<?> registerUser(@RequestBody @Valid AuthRequest authRequest) {

        return ResponseEntity.ok(new ApiResponse("User Registered Successfully", "success", userService.register(authRequest), null));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getUserByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(new ApiResponse("Successfully fetch user by id", "success", userService.findByUserId(userId), null));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<?> updateUser(@PathVariable Long userId, @RequestBody  AuthRequest authRequest) {
        boolean b = userService.updateUser(userId, authRequest);
        if (b) {
            return ResponseEntity.ok(new ApiResponse("updation successfull", "success", null, null));

        }else{
            return ResponseEntity.ok(new ApiResponse("Error updating","failed",null,null));

        }


    }

}
