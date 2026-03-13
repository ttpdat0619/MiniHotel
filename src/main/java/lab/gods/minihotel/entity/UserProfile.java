package lab.gods.minihotel.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "UsersProfiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class UserProfile {
    @Id
    @Column(name = "ProfileID", length = 200)
    private String profileID;

    @OneToOne
    @JoinColumn(name = "UserID")
    private User user;

    @Column(name = "PersonalID", length = 100)
    private String personalID;

    @Column(name = "FirstName", length = 50)
    private String firstName;

    @Column(name = "LastName", length = 50)
    private String lastName;

    @Column(name = "Email", length = 200)
    private String email;

    @Column(name = "Address", length = 555)
    private String address;
}
