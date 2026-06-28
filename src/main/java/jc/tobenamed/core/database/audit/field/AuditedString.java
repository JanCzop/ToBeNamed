package jc.tobenamed.core.database.audit.field;

import jakarta.persistence.Embeddable;
import lombok.NoArgsConstructor;

@Embeddable
@NoArgsConstructor
public class AuditedString extends AuditedField<String> {
    public AuditedString(String value) {
        super(value);
    }
}
