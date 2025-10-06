package DiagnosticoCRUD.FernandoVelasquez.Models.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

@Getter @Setter @EqualsAndHashCode @ToString
public class PersonDTO {

    private Long id;

    @NotBlank
    private String personFirstName;

    @NotBlank
    private String personLastname;

    @NotBlank
    private Date personBirth;

    @NotBlank
    private String personDNI;

    @NotBlank
    private String personAddress;

    @NotBlank
    private String personEmail;

    @NotBlank
    private String personPhone;

    @NotBlank
    private String userName;
}
