package lab.gods.minihotel.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ActivityLogs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ActivityLog {
    @Id
    @Column(name = "LogID", length = 200)
    private String logID;

    @ManyToOne
    @JoinColumn(name = "UserID")
    private User user;

    @Column(name = "Action", length = 500)
    private String action;

    @Column(name = "TargetTable", length = 255)
    private String targetTable;

    @Column(name = "TargetID", length = 200)
    private String targetID;

    @Column(name = "TargetName", length = 200)
    private String targetName;

    @Column(name = "TimeStamp")
    private LocalDateTime timeStamp = LocalDateTime.now();
}
