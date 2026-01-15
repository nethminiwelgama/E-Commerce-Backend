package e_commmerse.controller;

import e_commmerse.dto.UserDTO;
import e_commmerse.dto.ResponseDTO;
import e_commmerse.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST Controller for User endpoints
 */
@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*", maxAge = 3600)
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/register")
    public ResponseEntity<ResponseDTO<UserDTO>> registerUser(@RequestBody UserDTO userDTO) {
        UserDTO registeredUser = userService.registerUser(userDTO);
        ResponseDTO<UserDTO> response = new ResponseDTO<UserDTO>(true, "User registered successfully", registeredUser);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ResponseDTO<UserDTO>> getUserById(@PathVariable Long id) {
        UserDTO user = userService.getUserById(id);
        ResponseDTO<UserDTO> response = new ResponseDTO<UserDTO>(true, "User retrieved successfully", user);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @GetMapping("/email/{email}")
    public ResponseEntity<ResponseDTO<UserDTO>> getUserByEmail(@PathVariable String email) {
        UserDTO user = userService.getUserByEmail(email);
        ResponseDTO<UserDTO> response = new ResponseDTO<UserDTO>(true, "User retrieved successfully", user);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @GetMapping
    public ResponseEntity<ResponseDTO<List<UserDTO>>> getAllUsers() {
        List<UserDTO> users = userService.getAllUsers();
        ResponseDTO<List<UserDTO>> response = new ResponseDTO<List<UserDTO>>(true, "Users retrieved successfully", users);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ResponseDTO<UserDTO>> updateUser(
            @PathVariable Long id,
            @RequestBody UserDTO userDTO) {
        UserDTO updatedUser = userService.updateUser(id, userDTO);
        ResponseDTO<UserDTO> response = new ResponseDTO<UserDTO>(true, "User updated successfully", updatedUser);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDTO<Void>> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        ResponseDTO<Void> response = new ResponseDTO<Void>(true, "User deleted successfully", null);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
