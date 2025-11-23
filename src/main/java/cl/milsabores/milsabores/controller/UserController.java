package cl.milsabores.milsabores.controller;

import cl.milsabores.milsabores.dto.UserDTO;
import cl.milsabores.milsabores.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // GET ALL
    @GetMapping
    public List<UserDTO> listAll() {
        return userService.getAll();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public UserDTO get(@PathVariable Long id) {
        return userService.getById(id);
    }

    // UPDATE USER
    @PutMapping("/{id}")
    public UserDTO update(@PathVariable Long id, @RequestBody UserDTO dto) {
        return userService.update(id, dto);
    }

    // DELETE USER
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }

    // TOGGLE ADMIN
    @PutMapping("/{id}/toggle-admin")
    public UserDTO toggleAdmin(@PathVariable Long id) {
        return userService.toggleAdmin(id);
    }
}
