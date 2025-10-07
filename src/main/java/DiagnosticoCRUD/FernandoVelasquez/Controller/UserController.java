package DiagnosticoCRUD.FernandoVelasquez.Controller;

import DiagnosticoCRUD.FernandoVelasquez.Exceptions.ExceptionUsuarioDuplicado;
import DiagnosticoCRUD.FernandoVelasquez.Exceptions.ExceptionUsuarioNoEncotrado;
import DiagnosticoCRUD.FernandoVelasquez.Models.DTO.UserDTO;
import DiagnosticoCRUD.FernandoVelasquez.Service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/apiUsers")
public class UserController {

    @Autowired
    UserService service;

    @GetMapping("/getUsers")
    public List<UserDTO> getAllUsers(){
        return service.getUsers();
    }

    @PostMapping("/newUser")
    public ResponseEntity<?> newUser(@Valid @RequestBody UserDTO json, HttpServletRequest request){
        try {
            UserDTO respuesta = service.insertUser(json);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "insercion fallida",
                        "errorType", "Validation_Error",
                        "message", "Los datos no pudieron ser registrados"
                ));
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "status", "success",
                    "data", respuesta
            ));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al registrar un usuario",
                    "detail", e.getMessage()
            ));

        }
    }

    @PutMapping("/updateUser/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @Valid @RequestBody UserDTO json, BindingResult bindingResult){
        if (bindingResult.hasErrors()){
            Map<String, String> errores = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error -> errores.put(error.getField(), error.getDefaultMessage()));
        }
        try {
            UserDTO dto = service.updateUser(id, json);
            return ResponseEntity.ok(dto);
        }catch (ExceptionUsuarioNoEncotrado e){
            return ResponseEntity.notFound().build();
        }catch (ExceptionUsuarioDuplicado e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of(
                    "Error", "Datos duplicados",
                    "Campo", e.getCampoDuplicado
            ));
        }
    }

    @DeleteMapping("/deleteUser/{id}")
    public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable Long id){
        try {
            service.deleteUser(id);
            return ResponseEntity.noContent().build();
        }catch (ExceptionUsuarioNoEncotrado e){
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/SearchUser/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id){
        try {
            UserDTO usuario = service.getUserById(id);
            return ResponseEntity.ok(usuario);
        }catch (ExceptionUsuarioNoEncotrado e){
            return ResponseEntity.notFound().build();
        }
    }
}
