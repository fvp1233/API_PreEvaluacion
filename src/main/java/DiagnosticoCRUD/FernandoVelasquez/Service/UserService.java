package DiagnosticoCRUD.FernandoVelasquez.Service;

import DiagnosticoCRUD.FernandoVelasquez.Entitie.RolEntity;
import DiagnosticoCRUD.FernandoVelasquez.Entitie.UserEntity;
import DiagnosticoCRUD.FernandoVelasquez.Exceptions.ExceptionUsuarioNoEncotrado;
import DiagnosticoCRUD.FernandoVelasquez.Exceptions.ExceptionUsuarioNoRegistrado;
import DiagnosticoCRUD.FernandoVelasquez.Models.DTO.UserDTO;
import DiagnosticoCRUD.FernandoVelasquez.Repositories.RolRepository;
import DiagnosticoCRUD.FernandoVelasquez.Repositories.UserRepository;
import jakarta.validation.Valid;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class UserService {

    @Autowired
    UserRepository repo;

    @Autowired
    RolRepository roleRepo;

    public List<UserDTO> getUsers() {
        List<UserEntity> lista = repo.findAll();
        return lista.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public UserDTO insertUser(@Valid UserDTO json) {
        if (json == null || json.getPassword()==null || json.getPassword().isEmpty()){
            throw  new IllegalArgumentException("Usuario o contrasena nulos");
        }
        try {
            UserEntity entity = convertToEntity(json);
            UserEntity respuesta = repo.save(entity);
            return convertToDTO(respuesta);
        }catch (Exception e){
            log.error("Error al registar usuario: " + e.getMessage());
            throw  new ExceptionUsuarioNoRegistrado("Error al registrar");

        }
    }



    private UserDTO convertToDTO(UserEntity entity){
        UserDTO dto = new UserDTO();
        dto.setId(entity.getId());
        dto.setUsername(entity.getUsername());
        dto.setPassword(entity.getPassword());
        dto.setUserStatus(entity.getUserStatus());
        dto.setUserAttemps(entity.getUserAttemps());

        if (entity.getRole() != null){
            dto.setRoleId(entity.getRole().getRoleId());
        }
        return dto;
    }

    private UserEntity convertToEntity(@Valid UserDTO json){
        UserEntity entity = new UserEntity();
        entity.setId(json.getId());
        entity.setUsername(json.getUsername());
        entity.setPassword(json.getPassword());
        entity.setUserStatus(json.getUserStatus());
        entity.setUserAttemps(json.getUserAttemps());
        if (json.getRoleId() != null) {
            RolEntity role = roleRepo.findById(json.getRoleId())
                    .orElseThrow(()-> new IllegalArgumentException("Rol no encontrado con id " + json.getRoleId()));
            entity.setRole(role);
        }
        return entity;
    }

    public UserDTO updateUser(Long id, @Valid UserDTO json) {
        UserEntity usuarioExiste = repo.findById(id).orElseThrow(()-> new ExceptionUsuarioNoEncotrado("Usuario no encontrado"));
        usuarioExiste.setUsername(json.getUsername());
        usuarioExiste.setPassword(json.getPassword());
        usuarioExiste.setUserStatus(json.getUserStatus());
        usuarioExiste.setUserAttemps(json.getUserAttemps());
        if (json.getRoleId()!= null){
            RolEntity role = roleRepo.findById(json.getRoleId())
                    .orElseThrow(()-> new IllegalArgumentException("Rol no encontrado con id " + json.getRoleId()));
            usuarioExiste.setRole(role);
        }
        UserEntity usuarioActualizado = repo.save(usuarioExiste);
        return convertToDTO(usuarioActualizado);
    }

    public void deleteUser(Long id){
        if (!repo.existsById(id)){
            log.warn("Usuario que intenta borrar inexistente");
            throw new ExceptionUsuarioNoEncotrado("Usuario con el id " + id + " no encontrado");
        }
        repo.deleteById(id);
        log.info("Usuario eliminado exitosamente");
    }

    public UserDTO getUserById(Long id) {
        UserEntity usuarioEncontrado = repo.findById(id).orElseThrow(()-> new ExceptionUsuarioNoEncotrado("Usuario con el id " + id + " no encontrado"));
        return convertToDTO(usuarioEncontrado);
    }
}
