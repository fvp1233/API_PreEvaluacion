package DiagnosticoCRUD.FernandoVelasquez.Entitie;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

@Entity
@Table(name = "TBPERSON")
@Getter @Setter
@EqualsAndHashCode @ToString
public class PersonEntitie {

    @Id
    @Column(name = "PERSONID")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_person")
    @SequenceGenerator(name = "seq_person", sequenceName = "seq_person", allocationSize = 1)
    private Long personId;

    @Column(name = "PERSONFIRSTNAME")
    private String personFirstName;

    @Column(name = "PERSONLASTNAME")
    private String personLastname;

    @Column(name = "PERSONBIRTH")
    private Date personBirth;

    @Column(name = "PERSONDNI")
    private String personDNI;

    @Column(name = "PERSONADDRESS")
    private String personAddress;

    @Column(name = "PERSONEMAIL")
    private String personEmail;

    @Column(name = "PERSONPHONE")
    private String personPhone;

    @Column(name = "USERNAME")
    private String userName;

    //HACER RELACION DE USUARIO



}
