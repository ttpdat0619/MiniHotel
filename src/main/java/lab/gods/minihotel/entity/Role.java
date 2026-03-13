package lab.gods.minihotel.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Role {
    @Id
    @Column(name = "RoleID", length = 200)
    private String roleID;

    @Column(name = "RoleName", length = 50)
    private String roleName;

    @Column(name = "Description", length = 200)
    private String description;
}
