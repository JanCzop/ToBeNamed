package jc.tobenamed.core.users.user;


import jakarta.persistence.*;
import jc.tobenamed.core.database.audit.AuditTime;
import jc.tobenamed.core.database.audit.AuditUser;
import jc.tobenamed.core.database.base.BaseEntityUUIDv7;
import lombok.*;

@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Builder
public class EntityUser extends BaseEntityUUIDv7 {
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    @Builder.Default
    private UserRole role = UserRole.USER;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    @Builder.Default
    private UserStatus status = UserStatus.INACTIVE;

    @Embedded
    @Builder.Default
    private AuditTime auditTime = new AuditTime();

    @Embedded
    @Builder.Default
    private AuditUser auditUser  = new AuditUser();
}
