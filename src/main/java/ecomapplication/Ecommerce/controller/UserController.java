package ecomapplication.Ecommerce.controller;

import ecomapplication.Ecommerce.dto.UserRequestDTO;
import ecomapplication.Ecommerce.dto.UserResponseDTO;
import ecomapplication.Ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUser(){
        return new ResponseEntity<>(userService.fetchAllUsers(), HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUser(@PathVariable Long id){
        return userService.fetchUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody UserRequestDTO userRequestDTO){
        userService.addUser(userRequestDTO);
        return ResponseEntity.ok("User Added Successfully!!");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id, @RequestBody UserRequestDTO updateUserRequestDTO){
        boolean updated = userService.updateUser(id, updateUserRequestDTO);
        if(updated)
            return ResponseEntity.ok("User Updated Successfully!!");
        return ResponseEntity.notFound().build();

    }



}


