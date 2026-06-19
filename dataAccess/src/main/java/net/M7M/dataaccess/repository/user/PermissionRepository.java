package net.M7M.dataaccess.repository.user;

import net.M7M.dataaccess.entity.user.Permission;
import net.M7M.dataaccess.entity.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface PermissionRepository extends JpaRepository<Permission,Long> {

}
