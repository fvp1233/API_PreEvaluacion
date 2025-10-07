package DiagnosticoCRUD.FernandoVelasquez.Entitie;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.apache.catalina.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

@Entity
@Table(name = "TBROLE")
@Getter @Setter @ToString @EqualsAndHashCode
public class RolEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_rol")
    @SequenceGenerator(name = "seq_rol" , sequenceName = "seq_rol", allocationSize = 1)
    @Column(name = "ROLEID")
    private Long roleId;

    @Column(name = "ROLENAME")
    private String roleName;

    @OneToMany(mappedBy = "role", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UserEntity> users = new ArrayList<>();

}
