package net.M7M.dataaccess.repository.user;

import net.M7M.dataaccess.entity.user.Role;
import net.M7M.dataaccess.entity.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface RoleRepository extends JpaRepository<Role,Long> {

}
