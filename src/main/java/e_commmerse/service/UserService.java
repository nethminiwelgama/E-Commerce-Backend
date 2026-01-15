package e_commmerse.service;

import e_commmerse.dto.UserDTO;
import java.util.List;

/**
 * Service interface for User operations
 */
public interface UserService {
    
    UserDTO registerUser(UserDTO userDTO);
    
    UserDTO getUserById(Long id);
    
    UserDTO getUserByEmail(String email);
    
    List<UserDTO> getAllUsers();
    
    UserDTO updateUser(Long id, UserDTO userDTO);
    
    void deleteUser(Long id);
}
