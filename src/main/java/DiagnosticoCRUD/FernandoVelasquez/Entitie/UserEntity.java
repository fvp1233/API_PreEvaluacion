package DiagnosticoCRUD.FernandoVelasquez.Entitie;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "TBUSER")
@Getter @Setter @ToString @EqualsAndHashCode
public class UserEntity {

    @Id
    @Column(name = "USERID")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sq_usuario")
    @SequenceGenerator(name = "sq_usuario" , sequenceName = "sq_usuario", allocationSize = 1)
    private Long id;

    @Column(name = "USERNAME")
    private String username;

    @Column(name = "PASSWORD")
    private String password;

    @Column(name = "USERSTATUS")
    private Integer userStatus;

    @Column(name = "USERATTEMPTS")
    private Integer userAttemps;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ROLEID")
    private RolEntity role;
}
