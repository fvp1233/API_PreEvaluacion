package DiagnosticoCRUD.FernandoVelasquez.Models.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @EqualsAndHashCode @ToString
public class RoleDTO {

    private Long id;

    @NotBlank
    private String roleName;
}
