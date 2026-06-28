package jc.tobenamed.core.users.repository;

import jc.tobenamed.core.users.pre.registration.EntityPreRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PreRegistrationRepository extends JpaRepository<EntityPreRegistration, UUID> {
}
