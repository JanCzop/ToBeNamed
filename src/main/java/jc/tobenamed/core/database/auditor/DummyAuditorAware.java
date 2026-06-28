package jc.tobenamed.core.database.auditor;

import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Profile("dev")
public class DummyAuditorAware implements AuditorAware<String> {
    private final static String SYSTEM_USER = "LOCAL_DEV_USER";

    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of(SYSTEM_USER);
    }
}
