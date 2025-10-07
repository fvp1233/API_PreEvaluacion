package DiagnosticoCRUD.FernandoVelasquez.Models.DTO;

import jakarta.validation.constraints.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @ToString @EqualsAndHashCode
public class UserDTO {

    private Long id;

    @NotBlank
    private String username;

    @NotBlank
    private String password;

    @NotNull
    @Min(value = 0, message = "UserStatus debe ser 0 o 1")
    @Max(value = 1)
    private Integer userStatus;

    @NotNull
    @Positive(message = "El numero de intentos debe de ser positivo")
    private Integer userAttemps;

    @Positive(message = "El id del rol debe de ser positivo")
    @NotNull
    private Long roleId;
}
