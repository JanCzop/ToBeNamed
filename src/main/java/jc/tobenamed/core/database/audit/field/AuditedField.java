package jc.tobenamed.core.database.audit.field;

import jakarta.persistence.Embedded;
import jakarta.persistence.MappedSuperclass;
import jc.tobenamed.core.database.audit.AuditTime;
import lombok.*;

@MappedSuperclass
@NoArgsConstructor
@Getter @Setter
public abstract class AuditedField<T> {
    private T value;
    @Embedded
    private AuditTime auditTime = new AuditTime();

    protected AuditedField(T value) {
        this.value = value;
    }
}
