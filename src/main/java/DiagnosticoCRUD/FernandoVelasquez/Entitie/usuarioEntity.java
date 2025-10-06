package DiagnosticoCRUD.FernandoVelasquez.Entitie;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @EqualsAndHashCode @ToString
public class usuarioEntity {

    @Id
    @Column(name = "USERID")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sq_usuario")
    @SequenceGenerator(name = "sq_usuario", sequenceName = "sq_usuario", allocationSize = 1)
    private Long userId;

    @Column(name = "USERNAME")
    private String userName;

    @Column(name = "PASSWORD")
    private String password;

    @Column(name = "USERSTATUS")
    private Long userStatus;

    @Column(name = "USERATTEMPS")
    private Long attemps;

    //HACER RELACION DE ROL



}
