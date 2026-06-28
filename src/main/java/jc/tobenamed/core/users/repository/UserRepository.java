package jc.tobenamed.core.users.repository;

import jc.tobenamed.core.users.user.EntityUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<EntityUser, UUID> {
}
