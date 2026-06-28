package jc.tobenamed.core.users.pre.registration;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Embeddable
@NoArgsConstructor
@Getter @Setter
public class ActivationToken {
    @Column(name = "activation_token", nullable = false, unique = true)
    private UUID value;

    public static ActivationToken generate(){
        ActivationToken activationToken = new ActivationToken();
        activationToken.value = UUID.randomUUID();
        return activationToken;
    }
}
