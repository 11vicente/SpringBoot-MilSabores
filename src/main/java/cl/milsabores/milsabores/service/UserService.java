package cl.milsabores.milsabores.service;

import cl.milsabores.milsabores.dto.UserDTO;
import cl.milsabores.milsabores.model.User;
import cl.milsabores.milsabores.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private UserDTO toDTO(User u) {
        return UserDTO.builder()
                .id(u.getId())
                .nombre(u.getNombre())
                .email(u.getEmail())
                .isAdmin(u.getIsAdmin())
                .build();
    }

    public List<UserDTO> getAll() {
        return userRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public UserDTO getById(Long id) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return toDTO(u);
    }

    public UserDTO update(Long id, UserDTO dto) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (dto.getNombre() != null) u.setNombre(dto.getNombre());
        if (dto.getEmail() != null) u.setEmail(dto.getEmail());

        userRepository.save(u);
        return toDTO(u);
    }

    public void delete(Long id) {
        if (!userRepository.existsById(id))
            throw new RuntimeException("Usuario no encontrado");

        userRepository.deleteById(id);
    }

    public UserDTO toggleAdmin(Long id) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        u.setIsAdmin(!u.getIsAdmin());
        userRepository.save(u);

        return toDTO(u);
    }
}
