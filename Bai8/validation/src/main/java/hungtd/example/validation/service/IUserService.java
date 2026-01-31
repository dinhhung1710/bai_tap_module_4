package hungtd.example.validation.service;

import hungtd.example.validation.dto.UserDTO;
import hungtd.example.validation.entity.User;

import java.util.List;

public interface IUserService {
    List<User> findAll();
    boolean save(UserDTO userDTO);
}
