package jc.tobenamed.core.users.pre.registration;

import jakarta.persistence.*;
import jc.tobenamed.core.database.audit.AuditTime;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@Entity
@Table(name = "pre_registrations")
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Builder
public class EntityPreRegistration {
    @Id
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Embedded
    private ActivationToken activationToken = ActivationToken.generate();

    @Column(name = "expires_at", nullable = false)
    private Instant expiresAt;

    @Embedded
    private AuditTime auditTime = new AuditTime();

    public boolean isExpired() {
        return Instant.now().isAfter(expiresAt);
    }

}
