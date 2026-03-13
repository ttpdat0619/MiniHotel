package lab.gods.minihotel.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class User {
    @Id
    @Column(name = "UserID", length = 200)
    private String userID;

    @ManyToOne
    @JoinColumn(name = "RoleID")
    private Role role;

    @Column(name = "UserName", length = 50)
    private String username;

    @Column(name = "PasswordHash", length = 355)
    private String passwordHash;

    @Column(name = "PhoneNumber", length = 35)
    private String phoneNumber;

    @Column(name = "IsActive")
    private boolean isActive = true;

    @Column(name = "CreateAt")
    private LocalDateTime createAt = LocalDateTime.now();
}
